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
.field private static final ACCENT_KEY:Ljava/lang/String; = "accent_mode"

.field private static final ACCENT_MATERIAL:I = 0x1

.field private static final ACCENT_NEXUS:I = 0x0

.field private static final ACCENT_PREFS:Ljava/lang/String; = "nexus_ui"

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

.field public static final TAG_ACCENT_BG:Ljava/lang/String; = "nexus_accent_bg"

.field public static final TAG_ACCENT_BUTTON:Ljava/lang/String; = "nexus_accent_button"

.field public static final TAG_ACCENT_ICON:Ljava/lang/String; = "nexus_accent_icon"

.field public static final TAG_ACCENT_SOLID:Ljava/lang/String; = "nexus_accent_solid"

.field public static final TAG_ACCENT_TEXT:Ljava/lang/String; = "nexus_accent_text"

.field public static final TAG_NO_ACCENT_TINT:Ljava/lang/String; = "nexus_no_accent_tint"

.field private static final UI_DARK:I = 0x2

.field private static final UI_FOLLOW:I = 0x0

.field private static final UI_LIGHT:I = 0x1

.field private static final UI_MODE_KEY:Ljava/lang/String; = "ui_mode"

.field private static activity:Landroid/app/Activity;

.field private static api:Lorg/vekendian/nexus/modules/ModuleApiImpl;

.field private static app:Landroid/content/Context;

.field private static executor:Lorg/vekendian/nexus/api/NexusExecutor;

.field private static failure:Ljava/lang/String;

.field private static volatile fleetCache:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;",
            ">;"
        }
    .end annotation
.end field

.field private static volatile fleetCacheMs:J

.field private static ids:[I

.field private static module:Ljava/lang/Object;

.field private static moduleName:Ljava/lang/String;

.field private static moduleVersion:I

.field private static volatile parallelSearcher:Ljava/lang/Object;

.field private static volatile pending:Landroid/net/Uri;

.field private static volatile prefFileCache:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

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

    const-string v0, "application/octet-stream"

    const-string v1, "application/vnd.android.dex-archive"

    const-string v2, "application/java-archive"

    const-string v3, "text/plain"

    .line 78
    filled-new-array {v0, v1, v2, v3}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lorg/vekendian/nexus/modules/NexusHost;->PICK_MIME:[Ljava/lang/String;

    const-string v0, ""

    .line 102
    sput-object v0, Lorg/vekendian/nexus/modules/NexusHost;->moduleName:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>()V
    .registers 1

    .line 106
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static accentColor(Landroid/content/Context;)I
    .registers 6

    const v0, -0x8600

    .line 2251
    :try_start_3
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->accentContext(Landroid/content/Context;)Landroid/content/Context;

    move-result-object v1

    if-eqz v1, :cond_b

    move-object v2, v1

    goto :goto_c

    :cond_b
    move-object v2, p0

    .line 2252
    :goto_c
    invoke-static {v2}, Lorg/vekendian/nexus/modules/NexusHost;->wrapUiMode(Landroid/content/Context;)Landroid/content/Context;

    move-result-object v2

    if-nez v1, :cond_13

    goto :goto_14

    :cond_13
    move-object p0, v1

    :goto_14
    if-eqz p0, :cond_5e

    .line 2256
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->accentMode(Landroid/content/Context;)I

    move-result v1

    const/4 v3, 0x1

    if-ne v1, v3, :cond_5e

    .line 2257
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x1f

    if-lt v1, v4, :cond_3f

    .line 2258
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p0

    iget p0, p0, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 p0, p0, 0x30

    const/16 v1, 0x20

    if-ne p0, v1, :cond_37

    const p0, 0x106003b

    goto :goto_3a

    :cond_37
    const p0, 0x106003c

    .line 2263
    :goto_3a
    invoke-virtual {v2, p0}, Landroid/content/Context;->getColor(I)I

    move-result p0

    return p0

    .line 2265
    :cond_3f
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x1b

    if-lt v1, v4, :cond_5e

    .line 2267
    invoke-static {p0}, Landroid/app/WallpaperManager;->getInstance(Landroid/content/Context;)Landroid/app/WallpaperManager;

    move-result-object p0

    .line 2268
    invoke-virtual {p0, v3}, Landroid/app/WallpaperManager;->getWallpaperColors(I)Landroid/app/WallpaperColors;

    move-result-object p0

    if-eqz p0, :cond_5e

    .line 2270
    invoke-virtual {p0}, Landroid/app/WallpaperColors;->getPrimaryColor()Landroid/graphics/Color;

    move-result-object v1

    if-eqz v1, :cond_5e

    .line 2271
    invoke-virtual {p0}, Landroid/app/WallpaperColors;->getPrimaryColor()Landroid/graphics/Color;

    move-result-object p0

    invoke-virtual {p0}, Landroid/graphics/Color;->toArgb()I

    move-result p0

    return p0

    :cond_5e
    if-eqz v2, :cond_6e

    const-string p0, "nexus_orange"

    const-string v1, "color"

    .line 2276
    invoke-static {v2, p0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p0

    if-eqz p0, :cond_6e

    .line 2278
    invoke-virtual {v2, p0}, Landroid/content/Context;->getColor(I)I

    move-result v0
    :try_end_6e
    .catchall {:try_start_3 .. :try_end_6e} :catchall_6e

    :catchall_6e
    :cond_6e
    return v0
.end method

.method private static accentContext(Landroid/content/Context;)Landroid/content/Context;
    .registers 2

    .line 2075
    :try_start_0
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object v0
    :try_end_4
    .catchall {:try_start_0 .. :try_end_4} :catchall_7

    if-eqz v0, :cond_7

    return-object v0

    :catchall_7
    :cond_7
    return-object p0
.end method

.method static accentMode(Landroid/content/Context;)I
    .registers 3

    const-string v0, "accent_mode"

    const/4 v1, 0x0

    .line 2085
    invoke-static {p0, v0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->readPrefInt(Landroid/content/Context;Ljava/lang/String;I)I

    move-result p0

    return p0
.end method

.method private static accentWithAlpha(Landroid/content/Context;I)I
    .registers 3

    .line 2307
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->accentColor(Landroid/content/Context;)I

    move-result p0

    shl-int/lit8 p1, p1, 0x18

    const v0, 0xffffff

    and-int/2addr p0, v0

    or-int/2addr p0, p1

    return p0
.end method

.method static synthetic access$000(Landroid/content/Context;[Ljava/lang/String;[Landroid/widget/Button;[Landroid/widget/Button;)V
    .registers 4

    .line 60
    invoke-static {p0, p1, p2, p3}, Lorg/vekendian/nexus/modules/NexusHost;->syncPermissionButtons(Landroid/content/Context;[Ljava/lang/String;[Landroid/widget/Button;[Landroid/widget/Button;)V

    return-void
.end method

.method static synthetic access$100(Landroid/app/Dialog;)V
    .registers 1

    .line 60
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->applyDialogAccent(Landroid/app/Dialog;)V

    return-void
.end method

.method static synthetic access$1000()Lorg/vekendian/nexus/api/NexusExecutor;
    .registers 1

    .line 60
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    return-object v0
.end method

.method static synthetic access$1100(Ljava/lang/String;)Lorg/vekendian/nexus/api/ModuleInfo;
    .registers 1

    .line 60
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->freshInfo(Ljava/lang/String;)Lorg/vekendian/nexus/api/ModuleInfo;

    move-result-object p0

    return-object p0
.end method

.method static synthetic access$1200(Lorg/vekendian/nexus/api/ModuleInfo;)V
    .registers 1

    .line 60
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->showModuleDetail(Lorg/vekendian/nexus/api/ModuleInfo;)V

    return-void
.end method

.method static synthetic access$1300(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .registers 3

    .line 60
    invoke-static {p0, p1, p2}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method static synthetic access$1400(Landroid/content/Context;Lorg/vekendian/nexus/api/ModuleInfo;)V
    .registers 2

    .line 60
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->showModuleSource(Landroid/content/Context;Lorg/vekendian/nexus/api/ModuleInfo;)V

    return-void
.end method

.method static synthetic access$1500(Landroid/net/Uri;Lorg/vekendian/nexus/api/ModuleInfo;)V
    .registers 2

    .line 60
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->importNow(Landroid/net/Uri;Lorg/vekendian/nexus/api/ModuleInfo;)V

    return-void
.end method

.method static synthetic access$1600(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
    .registers 4

    .line 60
    invoke-static {p0, p1, p2, p3}, Lorg/vekendian/nexus/modules/NexusHost;->formatted(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method static synthetic access$1700(Landroid/content/Context;Landroid/app/AlertDialog;)V
    .registers 2

    .line 60
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->showDialog(Landroid/content/Context;Landroid/app/AlertDialog;)V

    return-void
.end method

.method static synthetic access$1800(Landroid/net/Uri;Lorg/vekendian/nexus/api/ModuleInfo;)V
    .registers 2

    .line 60
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->importReplaceNow(Landroid/net/Uri;Lorg/vekendian/nexus/api/ModuleInfo;)V

    return-void
.end method

.method static synthetic access$1900(Landroid/widget/TextView;I)V
    .registers 2

    .line 60
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->tintHandles(Landroid/widget/TextView;I)V

    return-void
.end method

.method static synthetic access$200(Landroid/net/Uri;)V
    .registers 1

    .line 60
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->importUriNow(Landroid/net/Uri;)V

    return-void
.end method

.method static synthetic access$2000(Landroid/content/Context;)Landroid/content/Context;
    .registers 1

    .line 60
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->accentContext(Landroid/content/Context;)Landroid/content/Context;

    move-result-object p0

    return-object p0
.end method

.method static synthetic access$2100(Landroid/content/Context;Ljava/lang/String;I)V
    .registers 3

    .line 60
    invoke-static {p0, p1, p2}, Lorg/vekendian/nexus/modules/NexusHost;->writePrefInt(Landroid/content/Context;Ljava/lang/String;I)V

    return-void
.end method

.method static synthetic access$2200()V
    .registers 0

    .line 60
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->retintFloatFrameNow()V

    return-void
.end method

.method static synthetic access$2302(Z)Z
    .registers 1

    .line 60
    sput-boolean p0, Lorg/vekendian/nexus/modules/NexusHost;->searchParallelOn:Z

    return p0
.end method

.method static synthetic access$2400()V
    .registers 0

    .line 60
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->updateModeButtons()V

    return-void
.end method

.method static synthetic access$2500()Landroid/widget/TextView;
    .registers 1

    .line 60
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->searchWorkersView:Landroid/widget/TextView;

    return-object v0
.end method

.method static synthetic access$2600()Landroid/widget/TextView;
    .registers 1

    .line 60
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->searchProgressView:Landroid/widget/TextView;

    return-object v0
.end method

.method static synthetic access$2700()V
    .registers 0

    .line 60
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->refreshWorkersSummary()V

    return-void
.end method

.method static synthetic access$2800(Landroid/content/Context;)Ljava/util/List;
    .registers 1

    .line 60
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->attachedWorkers(Landroid/content/Context;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method static synthetic access$2900(Ljava/util/List;)V
    .registers 1

    .line 60
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->cacheFleet(Ljava/util/List;)V

    return-void
.end method

.method static synthetic access$300()Landroid/content/Context;
    .registers 1

    .line 60
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->app:Landroid/content/Context;

    return-object v0
.end method

.method static synthetic access$3000(Ljava/lang/Object;)V
    .registers 1

    .line 60
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->runParallelSearch(Ljava/lang/Object;)V

    return-void
.end method

.method static synthetic access$3100(Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;Ljava/util/List;Ljava/lang/String;IZIJJ)Ljava/util/TreeSet;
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

.method static synthetic access$402(Ljava/lang/String;)Ljava/lang/String;
    .registers 1

    .line 60
    sput-object p0, Lorg/vekendian/nexus/modules/NexusHost;->failure:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic access$500()V
    .registers 0

    .line 60
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->ensureExecutor()V

    return-void
.end method

.method static synthetic access$600()Landroid/app/Activity;
    .registers 1

    .line 60
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->activity:Landroid/app/Activity;

    return-object v0
.end method

.method static synthetic access$602(Landroid/app/Activity;)Landroid/app/Activity;
    .registers 1

    .line 60
    sput-object p0, Lorg/vekendian/nexus/modules/NexusHost;->activity:Landroid/app/Activity;

    return-object p0
.end method

.method static synthetic access$700()[I
    .registers 1

    .line 60
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->ids:[I

    return-object v0
.end method

.method static synthetic access$800(Landroid/app/Activity;[I)V
    .registers 2

    .line 60
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->draw(Landroid/app/Activity;[I)V

    return-void
.end method

.method static synthetic access$900(Lorg/vekendian/nexus/api/ModuleInfo;)V
    .registers 1

    .line 60
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->removeModule(Lorg/vekendian/nexus/api/ModuleInfo;)V

    return-void
.end method

.method private static actionRow(Landroid/content/Context;Landroid/widget/LinearLayout;)Landroid/widget/LinearLayout;
    .registers 5

    .line 1641
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v1, 0x0

    .line 1642
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v2, 0x8

    .line 1643
    invoke-static {p0, v2}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result p0

    invoke-virtual {v0, v1, p0, v1, v1}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 1644
    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    return-object v0
.end method

.method static activity()Landroid/app/Activity;
    .registers 1

    .line 352
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->activity:Landroid/app/Activity;

    return-object v0
.end method

.method static app()Landroid/content/Context;
    .registers 1

    .line 348
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->app:Landroid/content/Context;

    return-object v0
.end method

.method private static applyAccentNode(Landroid/view/View;I)V
    .registers 4

    if-nez p0, :cond_3

    return-void

    .line 2335
    :cond_3
    instance-of v0, p0, Landroid/widget/ProgressBar;

    if-eqz v0, :cond_14

    .line 2339
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v0

    .line 2340
    move-object v1, p0

    check-cast v1, Landroid/widget/ProgressBar;

    invoke-virtual {v1, v0}, Landroid/widget/ProgressBar;->setProgressTintList(Landroid/content/res/ColorStateList;)V

    .line 2341
    invoke-virtual {v1, v0}, Landroid/widget/ProgressBar;->setIndeterminateTintList(Landroid/content/res/ColorStateList;)V

    .line 2343
    :cond_14
    instance-of v0, p0, Landroid/widget/EditText;

    if-eqz v0, :cond_1e

    .line 2344
    move-object v0, p0

    check-cast v0, Landroid/widget/EditText;

    invoke-static {v0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->applySelectionLook(Landroid/widget/TextView;I)V

    .line 2346
    :cond_1e
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->isScrollableContainer(Landroid/view/View;)Z

    move-result v0

    if-eqz v0, :cond_27

    .line 2347
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->applyScrollChrome(Landroid/view/View;I)V

    .line 2349
    :cond_27
    invoke-virtual {p0}, Landroid/view/View;->getTag()Ljava/lang/Object;

    move-result-object v0

    const-string v1, "nexus_accent_icon"

    .line 2350
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_42

    instance-of v1, p0, Landroid/widget/ImageView;

    if-eqz v1, :cond_42

    .line 2351
    move-object v0, p0

    check-cast v0, Landroid/widget/ImageView;

    .line 2352
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v1

    .line 2351
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    goto :goto_a0

    :cond_42
    const-string v1, "nexus_accent_text"

    .line 2353
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_55

    instance-of v1, p0, Landroid/widget/TextView;

    if-eqz v1, :cond_55

    .line 2354
    move-object v0, p0

    check-cast v0, Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    goto :goto_a0

    :cond_55
    const-string v1, "nexus_accent_bg"

    .line 2355
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_76

    .line 2356
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    .line 2357
    instance-of v0, v0, Landroid/graphics/drawable/ColorDrawable;

    if-eqz v0, :cond_6e

    .line 2361
    new-instance v0, Landroid/graphics/drawable/ColorDrawable;

    invoke-direct {v0, p1}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {p0, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    goto :goto_a0

    .line 2364
    :cond_6e
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v0

    .line 2363
    invoke-virtual {p0, v0}, Landroid/view/View;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V

    goto :goto_a0

    :cond_76
    const-string v1, "nexus_accent_solid"

    .line 2366
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_95

    .line 2367
    new-instance v0, Landroid/graphics/drawable/ColorDrawable;

    invoke-direct {v0, p1}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {p0, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 2368
    instance-of v0, p0, Landroid/widget/TextView;

    if-eqz v0, :cond_a0

    .line 2371
    move-object v0, p0

    check-cast v0, Landroid/widget/TextView;

    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->onAccentInk(I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    goto :goto_a0

    :cond_95
    const-string v1, "nexus_accent_button"

    .line 2373
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a0

    .line 2374
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->tintButtonBackground(Landroid/view/View;I)V

    .line 2376
    :cond_a0
    :goto_a0
    instance-of v0, p0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_b7

    .line 2377
    check-cast p0, Landroid/view/ViewGroup;

    const/4 v0, 0x0

    .line 2378
    :goto_a7
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v1

    if-ge v0, v1, :cond_b7

    .line 2379
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    invoke-static {v1, p1}, Lorg/vekendian/nexus/modules/NexusHost;->applyAccentNode(Landroid/view/View;I)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_a7

    :cond_b7
    return-void
.end method

.method public static applyAccentToTree(Landroid/view/View;)V
    .registers 3

    if-nez p0, :cond_3

    return-void

    .line 2325
    :cond_3
    :try_start_3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->accentColor(Landroid/content/Context;)I

    move-result v0

    invoke-static {p0, v0}, Lorg/vekendian/nexus/modules/NexusHost;->applyAccentNode(Landroid/view/View;I)V
    :try_end_e
    .catchall {:try_start_3 .. :try_end_e} :catchall_f

    goto :goto_28

    :catchall_f
    move-exception p0

    .line 2327
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "applyAccentToTree failed: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :goto_28
    return-void
.end method

.method private static applyCheckboxLook(Landroid/widget/CompoundButton;)V
    .registers 11

    .line 2731
    :try_start_0
    instance-of v0, p0, Landroid/widget/ToggleButton;

    if-eqz v0, :cond_5

    return-void

    .line 2734
    :cond_5
    invoke-virtual {p0}, Landroid/widget/CompoundButton;->getContext()Landroid/content/Context;

    move-result-object v0

    .line 2735
    instance-of v1, p0, Landroid/widget/RadioButton;

    if-eqz v1, :cond_10

    const-string v1, "nexus_ic_radio"

    goto :goto_12

    :cond_10
    const-string v1, "nexus_ic_checkbox"

    :goto_12
    const-string v2, "drawable"

    .line 2737
    invoke-static {v0, v1, v2}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    if-nez v1, :cond_1b

    return-void

    .line 2742
    :cond_1b
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    .line 2743
    invoke-virtual {v2, v1}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v1

    .line 2744
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->wrapUiMode(Landroid/content/Context;)Landroid/content/Context;

    move-result-object v2

    const-string v3, "nexus_text2"

    const v4, -0x575750

    .line 2745
    invoke-static {v2, v3, v4}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v2

    .line 2746
    new-instance v3, Landroid/content/res/ColorStateList;

    const/4 v4, 0x2

    new-array v5, v4, [[I

    const/4 v6, 0x1

    new-array v7, v6, [I

    const v8, 0x10100a0

    const/4 v9, 0x0

    aput v8, v7, v9

    aput-object v7, v5, v9

    new-array v7, v9, [I

    aput-object v7, v5, v6

    new-array v4, v4, [I

    .line 2751
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->accentColor(Landroid/content/Context;)I

    move-result v0

    aput v0, v4, v9

    aput v2, v4, v6

    invoke-direct {v3, v5, v4}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 2746
    invoke-virtual {v1, v3}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 2752
    invoke-virtual {p0, v1}, Landroid/widget/CompoundButton;->setButtonDrawable(Landroid/graphics/drawable/Drawable;)V
    :try_end_5b
    .catchall {:try_start_0 .. :try_end_5b} :catchall_5c

    goto :goto_75

    :catchall_5c
    move-exception p0

    .line 2754
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "applyCheckboxLook failed: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :goto_75
    return-void
.end method

.method private static applyDialogAccent(Landroid/app/Dialog;)V
    .registers 8

    .line 3178
    :try_start_0
    instance-of v0, p0, Landroid/app/AlertDialog;

    if-nez v0, :cond_5

    return-void

    .line 3181
    :cond_5
    check-cast p0, Landroid/app/AlertDialog;

    .line 3182
    invoke-virtual {p0}, Landroid/app/AlertDialog;->getContext()Landroid/content/Context;

    move-result-object v0

    .line 3183
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->accentColor(Landroid/content/Context;)I

    move-result v1

    const/4 v2, 0x3

    new-array v3, v2, [Landroid/widget/Button;

    const/4 v4, -0x1

    .line 3185
    invoke-virtual {p0, v4}, Landroid/app/AlertDialog;->getButton(I)Landroid/widget/Button;

    move-result-object v4

    const/4 v5, 0x0

    aput-object v4, v3, v5

    const/4 v4, -0x2

    .line 3186
    invoke-virtual {p0, v4}, Landroid/app/AlertDialog;->getButton(I)Landroid/widget/Button;

    move-result-object v4

    const/4 v6, 0x1

    aput-object v4, v3, v6

    const/4 v4, 0x2

    const/4 v6, -0x3

    .line 3187
    invoke-virtual {p0, v6}, Landroid/app/AlertDialog;->getButton(I)Landroid/widget/Button;

    move-result-object v6

    aput-object v6, v3, v4

    :goto_2a
    if-ge v5, v2, :cond_3a

    .line 3188
    aget-object v4, v3, v5

    if-eqz v4, :cond_37

    .line 3191
    invoke-static {v1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v6

    .line 3190
    invoke-virtual {v4, v6}, Landroid/widget/Button;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V

    :cond_37
    add-int/lit8 v5, v5, 0x1

    goto :goto_2a

    .line 3194
    :cond_3a
    invoke-virtual {p0}, Landroid/app/AlertDialog;->getWindow()Landroid/view/Window;

    move-result-object v2

    if-nez v2, :cond_42

    const/4 p0, 0x0

    goto :goto_4a

    .line 3195
    :cond_42
    invoke-virtual {p0}, Landroid/app/AlertDialog;->getWindow()Landroid/view/Window;

    move-result-object p0

    invoke-virtual {p0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p0

    .line 3203
    :goto_4a
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->applyAccentToTree(Landroid/view/View;)V

    .line 3204
    invoke-static {p0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->tintAllDialogButtons(Landroid/view/View;I)V

    .line 3205
    invoke-static {p0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->tintDialogFields(Landroid/view/View;I)V

    .line 3206
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->wrapUiMode(Landroid/content/Context;)Landroid/content/Context;

    move-result-object v0

    invoke-static {p0, v0}, Lorg/vekendian/nexus/modules/NexusHost;->tintDialogText(Landroid/view/View;Landroid/content/Context;)V
    :try_end_5a
    .catchall {:try_start_0 .. :try_end_5a} :catchall_5b

    goto :goto_7b

    :catchall_5b
    move-exception p0

    .line 3208
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "applyDialogAccent failed: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    const-string v0, "NexusMod"

    const-string v1, "applyDialogAccent stack"

    .line 3209
    invoke-static {v0, v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_7b
    return-void
.end method

.method private static applyFrameLayer(Landroid/view/View;Landroid/graphics/drawable/Drawable;)V
    .registers 4

    if-nez p1, :cond_3

    return-void

    .line 3855
    :cond_3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x17

    if-lt v0, v1, :cond_11

    const/4 v0, 0x0

    .line 3860
    invoke-virtual {p0, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 3861
    invoke-virtual {p0, p1}, Landroid/view/View;->setForeground(Landroid/graphics/drawable/Drawable;)V

    goto :goto_14

    .line 3863
    :cond_11
    invoke-virtual {p0, p1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    :goto_14
    return-void
.end method

.method public static applyPowerCardAccent(Landroid/view/View;Z)V
    .registers 10

    if-nez p0, :cond_3

    return-void

    .line 3724
    :cond_3
    :try_start_3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0
    :try_end_7
    .catchall {:try_start_3 .. :try_end_7} :catchall_f4

    const-string v1, "color"

    const-string v2, "nexus_on_container"

    const-string v3, "drawable"

    const-string v4, "nexus_power_sub"

    if-nez p1, :cond_4b

    :try_start_11
    const-string p1, "nexus_bg_ring_off"

    .line 3726
    invoke-static {v0, p1, v3}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-eqz p1, :cond_1c

    .line 3728
    invoke-virtual {p0, p1}, Landroid/view/View;->setBackgroundResource(I)V

    .line 3730
    :cond_1c
    invoke-static {p0, v4}, Lorg/vekendian/nexus/modules/NexusHost;->findByName(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object p0

    .line 3731
    instance-of p1, p0, Landroid/widget/TextView;

    if-eqz p1, :cond_4a

    .line 3732
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->materialAccent(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_3b

    .line 3733
    check-cast p0, Landroid/widget/TextView;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->accentColor(Landroid/content/Context;)I

    move-result p1

    const v0, 0x3f2e147b    # 0.68f

    invoke-static {p1, v0}, Lorg/vekendian/nexus/modules/NexusHost;->shade(IF)I

    move-result p1

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    goto :goto_4a

    .line 3735
    :cond_3b
    invoke-static {v0, v2, v1}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-eqz p1, :cond_4a

    .line 3737
    check-cast p0, Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/content/Context;->getColor(I)I

    move-result p1

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    :cond_4a
    :goto_4a
    return-void

    .line 3743
    :cond_4b
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->materialAccent(Landroid/content/Context;)Z

    move-result p1
    :try_end_4f
    .catchall {:try_start_11 .. :try_end_4f} :catchall_f4

    const-string v5, "nexus_power_icon"

    if-nez p1, :cond_87

    :try_start_53
    const-string p1, "nexus_bg_ring_on"

    .line 3744
    invoke-static {v0, p1, v3}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-eqz p1, :cond_5e

    .line 3746
    invoke-virtual {p0, p1}, Landroid/view/View;->setBackgroundResource(I)V

    .line 3748
    :cond_5e
    invoke-static {p0, v5}, Lorg/vekendian/nexus/modules/NexusHost;->findByName(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object p1

    .line 3749
    instance-of v3, p1, Landroid/widget/ImageView;

    if-eqz v3, :cond_6f

    .line 3750
    check-cast p1, Landroid/widget/ImageView;

    const/16 v3, -0x1c34

    sget-object v5, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    invoke-virtual {p1, v3, v5}, Landroid/widget/ImageView;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    .line 3753
    :cond_6f
    invoke-static {p0, v4}, Lorg/vekendian/nexus/modules/NexusHost;->findByName(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object p0

    .line 3754
    invoke-static {v0, v2, v1}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    .line 3755
    instance-of v1, p0, Landroid/widget/TextView;

    if-eqz v1, :cond_86

    if-eqz p1, :cond_86

    .line 3756
    check-cast p0, Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/content/Context;->getColor(I)I

    move-result p1

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    :cond_86
    return-void

    .line 3760
    :cond_87
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->accentColor(Landroid/content/Context;)I

    move-result p1

    .line 3761
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 3762
    new-instance v1, Landroid/graphics/drawable/GradientDrawable;

    sget-object v2, Landroid/graphics/drawable/GradientDrawable$Orientation;->LEFT_RIGHT:Landroid/graphics/drawable/GradientDrawable$Orientation;

    const/4 v3, 0x2

    new-array v3, v3, [I

    const/4 v6, 0x0

    aput p1, v3, v6

    const/4 v6, 0x1

    const v7, 0x3f3851ec    # 0.72f

    .line 3765
    invoke-static {p1, v7}, Lorg/vekendian/nexus/modules/NexusHost;->shade(IF)I

    move-result v7

    aput v7, v3, v6

    invoke-direct {v1, v2, v3}, Landroid/graphics/drawable/GradientDrawable;-><init>(Landroid/graphics/drawable/GradientDrawable$Orientation;[I)V

    const/high16 v2, 0x41e00000    # 28.0f

    mul-float v2, v2, v0

    .line 3766
    invoke-virtual {v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 3767
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    const v2, 0x3f59999a    # 0.85f

    .line 3768
    invoke-static {p1, v2}, Lorg/vekendian/nexus/modules/NexusHost;->shade(IF)I

    move-result v2

    .line 3767
    invoke-virtual {v1, v0, v2}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 3769
    invoke-virtual {p0, v1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 3773
    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->onAccentInk(I)I

    move-result p1

    .line 3774
    invoke-static {p0, v5}, Lorg/vekendian/nexus/modules/NexusHost;->findByName(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object v0

    .line 3775
    instance-of v1, v0, Landroid/widget/ImageView;

    if-eqz v1, :cond_d7

    .line 3776
    check-cast v0, Landroid/widget/ImageView;

    sget-object v1, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    invoke-virtual {v0, p1, v1}, Landroid/widget/ImageView;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    .line 3779
    :cond_d7
    invoke-static {p0, v4}, Lorg/vekendian/nexus/modules/NexusHost;->findByName(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object v0

    .line 3780
    instance-of v1, v0, Landroid/widget/TextView;

    if-eqz v1, :cond_e4

    .line 3781
    check-cast v0, Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    :cond_e4
    const-string v0, "nexus_power_title"

    .line 3783
    invoke-static {p0, v0}, Lorg/vekendian/nexus/modules/NexusHost;->findByName(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object p0

    .line 3784
    instance-of v0, p0, Landroid/widget/TextView;

    if-eqz v0, :cond_10d

    .line 3785
    check-cast p0, Landroid/widget/TextView;

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setTextColor(I)V
    :try_end_f3
    .catchall {:try_start_53 .. :try_end_f3} :catchall_f4

    goto :goto_10d

    :catchall_f4
    move-exception p0

    .line 3788
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "applyPowerCardAccent failed: "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_10d
    :goto_10d
    return-void
.end method

.method private static applyScrollChrome(Landroid/view/View;I)V
    .registers 12

    const-string v0, "setColor"

    const/4 v1, 0x2

    .line 2408
    :try_start_3
    invoke-virtual {p0, v1}, Landroid/view/View;->setOverScrollMode(I)V
    :try_end_6
    .catchall {:try_start_3 .. :try_end_6} :catchall_6

    :catchall_6
    const/4 v1, 0x0

    const/4 v2, 0x1

    .line 2413
    :try_start_8
    const-class v3, Landroid/view/View;

    const-string v4, "getEdgeEffectFactory"

    .line 2414
    invoke-static {v3, v4}, Lorg/vekendian/nexus/modules/NexusHost;->findMethodInHierarchy(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Method;

    move-result-object v3

    if-eqz v3, :cond_36

    .line 2416
    invoke-virtual {v3, v2}, Ljava/lang/reflect/Method;->setAccessible(Z)V

    new-array v4, v1, [Ljava/lang/Object;

    .line 2417
    invoke-virtual {v3, p0, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    .line 2418
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v4

    new-array v5, v2, [Ljava/lang/Class;

    sget-object v6, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v6, v5, v1

    invoke-virtual {v4, v0, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    new-array v5, v2, [Ljava/lang/Object;

    .line 2419
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    aput-object v6, v5, v1

    invoke-virtual {v4, v3, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_34
    .catchall {:try_start_8 .. :try_end_34} :catchall_36

    const/4 v3, 0x1

    goto :goto_37

    :catchall_36
    :cond_36
    const/4 v3, 0x0

    :goto_37
    if-nez v3, :cond_66

    .line 2426
    :try_start_39
    const-class v4, Landroid/view/View;

    const-string v5, "mEdgeEffectFactory"

    .line 2427
    invoke-virtual {v4, v5}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v4

    .line 2428
    invoke-virtual {v4, v2}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    .line 2429
    invoke-virtual {v4, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-eqz v4, :cond_66

    .line 2431
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5

    new-array v6, v2, [Ljava/lang/Class;

    sget-object v7, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v7, v6, v1

    invoke-virtual {v5, v0, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    new-array v5, v2, [Ljava/lang/Object;

    .line 2432
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    aput-object v6, v5, v1

    invoke-virtual {v0, v4, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_63
    .catchall {:try_start_39 .. :try_end_63} :catchall_65

    const/4 v3, 0x1

    goto :goto_66

    :catchall_65
    nop

    :cond_66
    :goto_66
    if-nez v3, :cond_93

    const/4 v0, 0x4

    const-string v3, "mEdgeGlowTop"

    const-string v4, "mEdgeGlowBottom"

    const-string v5, "mEdgeGlowLeft"

    const-string v6, "mEdgeGlowRight"

    .line 2439
    filled-new-array {v3, v4, v5, v6}, [Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    :goto_76
    if-ge v4, v0, :cond_93

    aget-object v5, v3, v4

    .line 2442
    :try_start_7a
    const-class v6, Landroid/view/View;

    .line 2443
    invoke-virtual {v6, v5}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v5

    .line 2444
    invoke-virtual {v5, v2}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    .line 2445
    invoke-virtual {v5, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    .line 2446
    instance-of v6, v5, Landroid/widget/EdgeEffect;

    if-eqz v6, :cond_90

    .line 2447
    check-cast v5, Landroid/widget/EdgeEffect;

    .line 2448
    invoke-virtual {v5, p1}, Landroid/widget/EdgeEffect;->setColor(I)V
    :try_end_90
    .catchall {:try_start_7a .. :try_end_90} :catchall_90

    :catchall_90
    :cond_90
    add-int/lit8 v4, v4, 0x1

    goto :goto_76

    :cond_93
    const/high16 v0, -0x67000000

    const v3, 0xffffff

    .line 2455
    :try_start_98
    const-class v4, Landroid/view/View;

    const-string v5, "mScrollBarDrawable"

    .line 2456
    invoke-virtual {v4, v5}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v4

    .line 2457
    invoke-virtual {v4, v2}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    .line 2458
    invoke-virtual {v4, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-eqz v4, :cond_e5

    .line 2461
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    move-result-object v5

    array-length v6, v5

    :goto_b2
    if-ge v1, v6, :cond_e5

    aget-object v7, v5, v1

    .line 2462
    invoke-virtual {v7}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v8

    const-string v9, "thumb"

    invoke-virtual {v8, v9}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v8
    :try_end_c4
    .catchall {:try_start_98 .. :try_end_c4} :catchall_e5

    if-nez v8, :cond_c7

    goto :goto_e2

    .line 2466
    :cond_c7
    :try_start_c7
    invoke-virtual {v7, v2}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    .line 2467
    invoke-virtual {v7, v4}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    .line 2468
    instance-of v8, v7, Landroid/graphics/drawable/Drawable;

    if-eqz v8, :cond_e2

    .line 2469
    check-cast v7, Landroid/graphics/drawable/Drawable;

    invoke-virtual {v7}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v7

    and-int v8, p1, v3

    or-int/2addr v8, v0

    .line 2471
    invoke-static {v8}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v8

    .line 2470
    invoke-virtual {v7, v8}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V
    :try_end_e2
    .catchall {:try_start_c7 .. :try_end_e2} :catchall_e2

    :catchall_e2
    :cond_e2
    :goto_e2
    add-int/lit8 v1, v1, 0x1

    goto :goto_b2

    .line 2480
    :catchall_e5
    :cond_e5
    :try_start_e5
    const-class v1, Landroid/view/View;

    const-string v4, "mScrollBarThumb"

    .line 2481
    invoke-virtual {v1, v4}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v1

    .line 2482
    invoke-virtual {v1, v2}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    .line 2483
    invoke-virtual {v1, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    .line 2484
    instance-of v1, p0, Landroid/graphics/drawable/Drawable;

    if-eqz v1, :cond_107

    .line 2485
    check-cast p0, Landroid/graphics/drawable/Drawable;

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object p0

    and-int/2addr p1, v3

    or-int/2addr p1, v0

    .line 2487
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p1

    .line 2486
    invoke-virtual {p0, p1}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V
    :try_end_107
    .catchall {:try_start_e5 .. :try_end_107} :catchall_107

    :catchall_107
    :cond_107
    return-void
.end method

.method private static applySelectionLook(Landroid/widget/TextView;I)V
    .registers 8

    const v0, 0xffffff

    and-int/2addr v0, p1

    const/high16 v1, 0x4d000000    # 1.34217728E8f

    or-int/2addr v0, v1

    .line 2517
    :try_start_7
    invoke-virtual {p0, v0}, Landroid/widget/TextView;->setHighlightColor(I)V
    :try_end_a
    .catchall {:try_start_7 .. :try_end_a} :catchall_a

    .line 2520
    :catchall_a
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->tintHandles(Landroid/widget/TextView;I)V

    :try_start_d
    const-string v0, "android.widget.TextView$OnSelectionChangedListener"

    .line 2528
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 2531
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v1

    const/4 v2, 0x1

    new-array v3, v2, [Ljava/lang/Class;

    const/4 v4, 0x0

    aput-object v0, v3, v4

    new-instance v5, Lorg/vekendian/nexus/modules/NexusHost$22;

    invoke-direct {v5, p0, p1}, Lorg/vekendian/nexus/modules/NexusHost$22;-><init>(Landroid/widget/TextView;I)V

    .line 2530
    invoke-static {v1, v3, v5}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    move-result-object p1

    .line 2545
    const-class v1, Landroid/widget/TextView;

    const-string v3, "setOnSelectionChangedListener"

    new-array v5, v2, [Ljava/lang/Class;

    aput-object v0, v5, v4

    invoke-virtual {v1, v3, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    new-array v1, v2, [Ljava/lang/Object;

    aput-object p1, v1, v4

    .line 2546
    invoke-virtual {v0, p0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3d
    .catchall {:try_start_d .. :try_end_3d} :catchall_3d

    :catchall_3d
    return-void
.end method

.method private static applySystemBars(Landroid/app/Activity;)V
    .registers 5

    .line 324
    :try_start_0
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    if-nez v0, :cond_7

    return-void

    .line 328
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

    :goto_1a
    const-string v2, "nexus_bg"

    if-eqz v1, :cond_22

    const v3, -0xebebea

    goto :goto_25

    :cond_22
    const v3, -0xa0a09

    .line 331
    :goto_25
    invoke-static {p0, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v2

    invoke-virtual {v0, v2}, Landroid/view/Window;->setStatusBarColor(I)V

    const-string v2, "nexus_surface"

    if-eqz v1, :cond_34

    const v3, -0xe0e0de

    goto :goto_35

    :cond_34
    const/4 v3, -0x1

    .line 333
    :goto_35
    invoke-static {p0, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result p0

    invoke-virtual {v0, p0}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 335
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p0

    .line 338
    invoke-virtual {p0}, Landroid/view/View;->getSystemUiVisibility()I

    move-result v0

    if-eqz v1, :cond_49

    and-int/lit16 v0, v0, -0x2011

    goto :goto_4b

    :cond_49
    or-int/lit16 v0, v0, 0x2010

    .line 339
    :goto_4b
    invoke-virtual {p0, v0}, Landroid/view/View;->setSystemUiVisibility(I)V
    :try_end_4e
    .catchall {:try_start_0 .. :try_end_4e} :catchall_4f

    goto :goto_68

    :catchall_4f
    move-exception p0

    .line 341
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "system bars failed: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :goto_68
    return-void
.end method

.method private static applyUiModeBits(Landroid/content/res/Configuration;I)V
    .registers 3

    if-nez p0, :cond_3

    return-void

    :cond_3
    const/4 v0, 0x2

    if-ne p1, v0, :cond_f

    .line 3534
    iget p1, p0, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 p1, p1, -0x31

    or-int/lit8 p1, p1, 0x20

    iput p1, p0, Landroid/content/res/Configuration;->uiMode:I

    goto :goto_2e

    :cond_f
    const/4 v0, 0x1

    if-ne p1, v0, :cond_1b

    .line 3536
    iget p1, p0, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 p1, p1, -0x31

    or-int/lit8 p1, p1, 0x10

    iput p1, p0, Landroid/content/res/Configuration;->uiMode:I

    goto :goto_2e

    .line 3538
    :cond_1b
    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    move-result-object p1

    .line 3539
    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p1

    iget p1, p1, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 p1, p1, 0x30

    .line 3540
    iget v0, p0, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v0, v0, -0x31

    or-int/2addr p1, v0

    iput p1, p0, Landroid/content/res/Configuration;->uiMode:I

    :goto_2e
    return-void
.end method

.method public static applyUiModeToConfig(Landroid/content/res/Configuration;)V
    .registers 2

    if-nez p0, :cond_3

    return-void

    :cond_3
    const/4 v0, 0x0

    .line 3525
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->uiModePref(Landroid/content/Context;)I

    move-result v0

    invoke-static {p0, v0}, Lorg/vekendian/nexus/modules/NexusHost;->applyUiModeBits(Landroid/content/res/Configuration;I)V

    return-void
.end method

.method private static askReplace(Landroid/net/Uri;Lorg/vekendian/nexus/api/ModuleInfo;)V
    .registers 5

    .line 1752
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->activity:Landroid/app/Activity;

    .line 1753
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->dialogContext()Landroid/content/Context;

    move-result-object v1

    if-eqz v0, :cond_14

    if-nez v1, :cond_b

    goto :goto_14

    .line 1758
    :cond_b
    new-instance v2, Lorg/vekendian/nexus/modules/NexusHost$20;

    invoke-direct {v2, v1, p1, p0}, Lorg/vekendian/nexus/modules/NexusHost$20;-><init>(Landroid/content/Context;Lorg/vekendian/nexus/api/ModuleInfo;Landroid/net/Uri;)V

    invoke-virtual {v0, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void

    :cond_14
    :goto_14
    const/4 p1, 0x0

    .line 1755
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

    .line 4223
    :try_start_0
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->targetPackage()Ljava/lang/String;

    move-result-object v0
    :try_end_4
    .catchall {:try_start_0 .. :try_end_4} :catchall_5

    goto :goto_6

    :catchall_5
    const/4 v0, 0x0

    .line 4226
    :goto_6
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 4227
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

    .line 4228
    iget-boolean v3, v2, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;->linkOn:Z

    if-eqz v3, :cond_13

    iget-object v3, v2, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;->url:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_2c

    goto :goto_13

    :cond_2c
    if-eqz v0, :cond_3d

    .line 4231
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v3

    if-lez v3, :cond_3d

    iget-object v3, v2, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;->target:Ljava/lang/String;

    .line 4232
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3d

    goto :goto_13

    .line 4235
    :cond_3d
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_13

    :cond_41
    return-object v1
.end method

.method private static baseLaBConfig()Landroid/content/res/Configuration;
    .registers 2

    .line 3546
    :try_start_0
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_14

    .line 3548
    new-instance v1, Landroid/content/res/Configuration;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    invoke-direct {v1, v0}, Landroid/content/res/Configuration;-><init>(Landroid/content/res/Configuration;)V
    :try_end_13
    .catchall {:try_start_0 .. :try_end_13} :catchall_14

    return-object v1

    .line 3552
    :catchall_14
    :cond_14
    new-instance v0, Landroid/content/res/Configuration;

    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    move-result-object v1

    .line 3553
    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/content/res/Configuration;-><init>(Landroid/content/res/Configuration;)V

    return-object v0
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
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p1

    const/4 v0, 0x0

    if-nez p1, :cond_24

    move-object p0, v0

    goto :goto_2c

    .line 182
    :cond_24
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p0

    invoke-virtual {p0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p0

    .line 181
    :goto_2c
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->applyAccentToTree(Landroid/view/View;)V

    .line 183
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->ensureExecutor()V

    .line 185
    sget-object p0, Lorg/vekendian/nexus/modules/NexusHost;->pending:Landroid/net/Uri;

    if-eqz p0, :cond_3b

    .line 189
    sput-object v0, Lorg/vekendian/nexus/modules/NexusHost;->pending:Landroid/net/Uri;

    .line 190
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->importUri(Landroid/net/Uri;)V

    .line 192
    :cond_3b
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->powerOn()V

    return-void
.end method

.method private static cacheFleet(Ljava/util/List;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;",
            ">;)V"
        }
    .end annotation

    .line 4017
    sput-object p0, Lorg/vekendian/nexus/modules/NexusHost;->fleetCache:Ljava/util/List;

    .line 4018
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    sput-wide v0, Lorg/vekendian/nexus/modules/NexusHost;->fleetCacheMs:J

    return-void
.end method

.method private static checkBoxChecked(Landroid/view/View;Ljava/lang/String;)Z
    .registers 2

    .line 4602
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->findByName(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object p0

    .line 4603
    instance-of p1, p0, Landroid/widget/CompoundButton;

    if-eqz p1, :cond_12

    check-cast p0, Landroid/widget/CompoundButton;

    .line 4604
    invoke-virtual {p0}, Landroid/widget/CompoundButton;->isChecked()Z

    move-result p0

    if-eqz p0, :cond_12

    const/4 p0, 0x1

    goto :goto_13

    :cond_12
    const/4 p0, 0x0

    :goto_13
    return p0
.end method

.method private static choicePill(IIF)Landroid/graphics/drawable/GradientDrawable;
    .registers 5

    .line 891
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    const/4 v1, 0x0

    .line 893
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setShape(I)V

    .line 894
    invoke-virtual {v0, p0}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    const/high16 p0, 0x41800000    # 16.0f

    mul-float p0, p0, p2

    .line 895
    invoke-virtual {v0, p0}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 896
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    move-result p0

    const/4 p2, 0x1

    invoke-static {p2, p0}, Ljava/lang/Math;->max(II)I

    move-result p0

    invoke-virtual {v0, p0, p1}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    return-object v0
.end method

.method public static clampDialogHeight(Landroid/app/Dialog;)V
    .registers 4

    if-eqz p0, :cond_33

    .line 600
    :try_start_2
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    if-nez v0, :cond_9

    goto :goto_33

    .line 603
    :cond_9
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    .line 604
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v1

    .line 605
    new-instance v2, Lorg/vekendian/nexus/modules/NexusHost$7;

    invoke-direct {v2, p0, v1, v0}, Lorg/vekendian/nexus/modules/NexusHost$7;-><init>(Landroid/app/Dialog;Landroid/view/View;Landroid/view/Window;)V

    invoke-virtual {v1, v2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z
    :try_end_19
    .catchall {:try_start_2 .. :try_end_19} :catchall_1a

    goto :goto_33

    :catchall_1a
    move-exception p0

    .line 658
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "clampDialogHeight failed: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_33
    :goto_33
    return-void
.end method

.method private static clipFloatIcon(Landroid/view/View;Landroid/content/Context;)V
    .registers 4

    .line 3870
    :try_start_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x15

    if-lt v0, v1, :cond_3a

    const/high16 v0, 0x41000000    # 8.0f

    .line 3871
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    .line 3872
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    mul-float p1, p1, v0

    const/4 v0, 0x1

    .line 3873
    invoke-virtual {p0, v0}, Landroid/view/View;->setClipToOutline(Z)V

    .line 3874
    new-instance v0, Lorg/vekendian/nexus/modules/NexusHost$24;

    invoke-direct {v0, p1}, Lorg/vekendian/nexus/modules/NexusHost$24;-><init>(F)V

    invoke-virtual {p0, v0}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V
    :try_end_20
    .catchall {:try_start_0 .. :try_end_20} :catchall_21

    goto :goto_3a

    :catchall_21
    move-exception p0

    .line 3885
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "clipFloatIcon failed: "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_3a
    :goto_3a
    return-void
.end method

.method private static color(Landroid/content/Context;Ljava/lang/String;)I
    .registers 3

    const-string v0, "color"

    .line 744
    invoke-static {p0, p1, v0}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p0

    return p0
.end method

.method private static colorValue(Landroid/content/Context;Ljava/lang/String;I)I
    .registers 3

    .line 767
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->color(Landroid/content/Context;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_7

    return p2

    .line 772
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
    return p2
.end method

.method private static detailButton(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/Button;
    .registers 5

    .line 1413
    new-instance v0, Landroid/widget/Button;

    invoke-direct {v0, p0}, Landroid/widget/Button;-><init>(Landroid/content/Context;)V

    const-string v1, "nexus_accent_button"

    .line 1414
    invoke-virtual {v0, v1}, Landroid/widget/Button;->setTag(Ljava/lang/Object;)V

    .line 1415
    invoke-virtual {v0, p1}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    const/4 p1, 0x0

    .line 1416
    invoke-virtual {v0, p1}, Landroid/widget/Button;->setAllCaps(Z)V

    const/16 v1, 0x11

    .line 1417
    invoke-virtual {v0, v1}, Landroid/widget/Button;->setGravity(I)V

    const/16 v1, 0x30

    .line 1418
    invoke-static {p0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setMinimumHeight(I)V

    const/16 v1, 0xc

    .line 1419
    invoke-static {p0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v2

    invoke-static {p0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v1

    invoke-virtual {v0, v2, p1, v1, p1}, Landroid/widget/Button;->setPadding(IIII)V

    const-string p1, "nexus_bg_button"

    const-string v1, "drawable"

    .line 1420
    invoke-static {p0, p1, v1}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-eqz p1, :cond_3d

    .line 1422
    invoke-virtual {v0, p1}, Landroid/widget/Button;->setBackgroundResource(I)V

    const/4 p1, 0x0

    .line 1423
    invoke-virtual {v0, p1}, Landroid/widget/Button;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V

    :cond_3d
    const p1, -0xe5e5e4

    const-string v1, "nexus_on_orange"

    .line 1425
    invoke-static {p0, v1, p1}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result p0

    invoke-virtual {v0, p0}, Landroid/widget/Button;->setTextColor(I)V

    return-object v0
.end method

.method private static detailLine(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;IZZ)Landroid/widget/TextView;
    .registers 8

    .line 1432
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    if-nez p1, :cond_9

    const-string p1, ""

    .line 1433
    :cond_9
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    int-to-float p1, p2

    .line 1434
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 1435
    invoke-static {p0, p3, p4}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result p1

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    if-eqz p5, :cond_1e

    .line 1437
    sget-object p1, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    :cond_1e
    if-eqz p6, :cond_24

    const/4 p1, 0x1

    .line 1440
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextIsSelectable(Z)V

    .line 1442
    :cond_24
    new-instance p1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 p2, -0x1

    const/4 p3, -0x2

    invoke-direct {p1, p2, p3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/4 p2, 0x4

    .line 1445
    invoke-static {p0, p2}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result p0

    iput p0, p1, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 1446
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-object v0
.end method

.method public static dialogBuilder()Landroid/app/AlertDialog$Builder;
    .registers 2

    .line 563
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->dialogContext()Landroid/content/Context;

    move-result-object v0

    if-nez v0, :cond_8

    const/4 v0, 0x0

    goto :goto_e

    .line 564
    :cond_8
    new-instance v1, Landroid/app/AlertDialog$Builder;

    invoke-direct {v1, v0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    move-object v0, v1

    :goto_e
    return-object v0
.end method

.method public static dialogBuilder(Landroid/content/Context;)Landroid/app/AlertDialog$Builder;
    .registers 2

    if-nez p0, :cond_4

    const/4 p0, 0x0

    goto :goto_e

    .line 575
    :cond_4
    new-instance v0, Landroid/app/AlertDialog$Builder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->themedContext(Landroid/content/Context;)Landroid/content/Context;

    move-result-object p0

    invoke-direct {v0, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    move-object p0, v0

    :goto_e
    return-object p0
.end method

.method private static dialogContext()Landroid/content/Context;
    .registers 1

    .line 538
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->app:Landroid/content/Context;

    if-eqz v0, :cond_5

    goto :goto_7

    :cond_5
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->activity:Landroid/app/Activity;

    :goto_7
    if-nez v0, :cond_b

    const/4 v0, 0x0

    goto :goto_f

    .line 539
    :cond_b
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->themedContext(Landroid/content/Context;)Landroid/content/Context;

    move-result-object v0

    :goto_f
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

    const-string v0, ""

    .line 4185
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 4187
    :try_start_7
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    .line 4189
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v3

    const/4 v4, 0x0

    invoke-virtual {v3, v4}, Landroid/content/pm/PackageManager;->getInstalledPackages(I)Ljava/util/List;

    move-result-object v3

    .line 4190
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :catchall_18
    :cond_18
    :goto_18
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_a8

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/content/pm/PackageInfo;

    .line 4191
    iget-object v5, v5, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    if-eqz v5, :cond_18

    const-string v6, "org.vekendian.nexus"

    .line 4192
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_18

    .line 4193
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6
    :try_end_34
    .catchall {:try_start_7 .. :try_end_34} :catchall_8f

    if-eqz v6, :cond_37

    goto :goto_18

    .line 4197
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

    .line 4198
    invoke-static {v7}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v7

    const-string v8, "info"

    const/4 v9, 0x0

    .line 4197
    invoke-virtual {v6, v7, v8, v9, v9}, Landroid/content/ContentResolver;->call(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    move-result-object v6

    if-nez v6, :cond_5f

    goto :goto_18

    .line 4203
    :cond_5f
    new-instance v7, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;

    invoke-direct {v7}, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;-><init>()V

    .line 4204
    iput-object v5, v7, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;->pkg:Ljava/lang/String;

    const-string v5, "url"

    .line 4205
    invoke-virtual {v6, v5, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iput-object v5, v7, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;->url:Ljava/lang/String;

    const-string v5, "token"

    .line 4206
    invoke-virtual {v6, v5, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iput-object v5, v7, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;->token:Ljava/lang/String;

    const-string v5, "target"

    .line 4207
    invoke-virtual {v6, v5, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iput-object v5, v7, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;->target:Ljava/lang/String;

    const-string v5, "linkOn"

    .line 4208
    invoke-virtual {v6, v5, v4}, Landroid/os/Bundle;->getInt(Ljava/lang/String;I)I

    move-result v5

    if-eqz v5, :cond_88

    const/4 v5, 0x1

    goto :goto_89

    :cond_88
    const/4 v5, 0x0

    :goto_89
    iput-boolean v5, v7, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;->linkOn:Z

    .line 4209
    invoke-interface {v1, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_8e
    .catchall {:try_start_37 .. :try_end_8e} :catchall_18

    goto :goto_18

    :catchall_8f
    move-exception p0

    .line 4215
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "discoverFleet failed: "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_a8
    return-object v1
.end method

.method private static dp(Landroid/content/Context;I)I
    .registers 2

    int-to-float p1, p1

    .line 917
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
    .registers 29

    move-object/from16 v1, p0

    move-object/from16 v13, p1

    const/4 v14, 0x0

    .line 1037
    aget v0, v13, v14

    invoke-virtual {v1, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v0

    .line 1038
    instance-of v2, v0, Landroid/view/ViewGroup;

    if-nez v2, :cond_10

    return-void

    .line 1041
    :cond_10
    move-object v15, v0

    check-cast v15, Landroid/view/ViewGroup;

    .line 1045
    invoke-static {v15}, Lorg/vekendian/nexus/modules/NexusHost;->findScroller(Landroid/view/View;)Landroid/widget/ScrollView;

    move-result-object v12

    if-nez v12, :cond_1b

    const/4 v11, 0x0

    goto :goto_20

    .line 1046
    :cond_1b
    invoke-virtual {v12}, Landroid/widget/ScrollView;->getScrollY()I

    move-result v0

    move v11, v0

    .line 1047
    :goto_20
    invoke-virtual {v15}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 1048
    invoke-static/range {p0 .. p0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v16

    const/4 v2, 0x0

    .line 1056
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    if-eqz v0, :cond_4b

    .line 1058
    :try_start_2c
    invoke-interface {v0}, Lorg/vekendian/nexus/api/NexusExecutor;->modules()Ljava/util/List;

    move-result-object v2
    :try_end_30
    .catchall {:try_start_2c .. :try_end_30} :catchall_31

    goto :goto_4b

    :catchall_31
    move-exception v0

    move-object v3, v0

    .line 1060
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "modules() failed: "

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v3}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    .line 1063
    :cond_4b
    :goto_4b
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    if-eqz v2, :cond_6e

    .line 1065
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_56
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_6e

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lorg/vekendian/nexus/api/ModuleInfo;

    .line 1066
    invoke-virtual {v4}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lorg/vekendian/nexus/modules/NexusHost;->idOfPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-interface {v0, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    goto :goto_56

    :cond_6e
    const/4 v10, 0x1

    if-eqz v2, :cond_fe

    .line 1070
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v17

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    :goto_78
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_f8

    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v9, v5

    check-cast v9, Lorg/vekendian/nexus/api/ModuleInfo;

    add-int/lit8 v18, v2, 0x1

    .line 1072
    invoke-virtual {v9}, Lorg/vekendian/nexus/api/ModuleInfo;->state()I

    move-result v2

    if-ne v2, v10, :cond_8f

    add-int/lit8 v3, v3, 0x1

    :cond_8f
    move/from16 v19, v3

    .line 1075
    invoke-virtual {v9}, Lorg/vekendian/nexus/api/ModuleInfo;->state()I

    move-result v2

    const/4 v3, 0x4

    if-ne v2, v3, :cond_9a

    add-int/lit8 v4, v4, 0x1

    :cond_9a
    move/from16 v20, v4

    .line 1078
    invoke-virtual {v9}, Lorg/vekendian/nexus/api/ModuleInfo;->name()Ljava/lang/String;

    move-result-object v5

    .line 1079
    invoke-static {v1, v9, v0}, Lorg/vekendian/nexus/modules/NexusHost;->moduleMeta(Landroid/content/Context;Lorg/vekendian/nexus/api/ModuleInfo;Ljava/util/Set;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v1, v13, v9}, Lorg/vekendian/nexus/modules/NexusHost;->moduleDesc(Landroid/app/Activity;[ILorg/vekendian/nexus/api/ModuleInfo;)Ljava/lang/String;

    move-result-object v7

    .line 1080
    invoke-static {v1, v13, v9}, Lorg/vekendian/nexus/modules/NexusHost;->statusWord(Landroid/content/Context;[ILorg/vekendian/nexus/api/ModuleInfo;)Ljava/lang/String;

    move-result-object v8

    invoke-static {v1, v9}, Lorg/vekendian/nexus/modules/NexusHost;->statusColor(Landroid/content/Context;Lorg/vekendian/nexus/api/ModuleInfo;)I

    move-result v21

    .line 1081
    invoke-virtual {v9}, Lorg/vekendian/nexus/api/ModuleInfo;->version()I

    move-result v2

    if-lez v2, :cond_cc

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "v"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Lorg/vekendian/nexus/api/ModuleInfo;->version()I

    move-result v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    goto :goto_ce

    :cond_cc
    const-string v2, ""

    :goto_ce
    move-object/from16 v22, v2

    .line 1082
    invoke-static {v9}, Lorg/vekendian/nexus/modules/NexusHost;->iconFor(Lorg/vekendian/nexus/api/ModuleInfo;)I

    move-result v23

    move-object/from16 v2, v16

    move-object v3, v15

    move-object/from16 v4, p1

    move-object/from16 v24, v9

    move/from16 v9, v21

    const/4 v14, 0x1

    move-object/from16 v10, v22

    move/from16 v25, v11

    move/from16 v11, v23

    move-object/from16 v26, v12

    move-object/from16 v12, v24

    .line 1078
    invoke-static/range {v2 .. v12}, Lorg/vekendian/nexus/modules/ModuleCards;->bind(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;[ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILorg/vekendian/nexus/api/ModuleInfo;)V

    move/from16 v2, v18

    move/from16 v3, v19

    move/from16 v4, v20

    move/from16 v11, v25

    move-object/from16 v12, v26

    const/4 v10, 0x1

    const/4 v14, 0x0

    goto :goto_78

    :cond_f8
    move/from16 v25, v11

    move-object/from16 v26, v12

    const/4 v14, 0x1

    goto :goto_106

    :cond_fe
    move/from16 v25, v11

    move-object/from16 v26, v12

    const/4 v14, 0x1

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    .line 1088
    :goto_106
    aget v0, v13, v14

    invoke-virtual {v1, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v0

    const/16 v5, 0x8

    if-eqz v0, :cond_15b

    if-nez v2, :cond_118

    .line 1090
    sget-object v6, Lorg/vekendian/nexus/modules/NexusHost;->failure:Ljava/lang/String;

    if-eqz v6, :cond_118

    const/4 v10, 0x1

    goto :goto_119

    :cond_118
    const/4 v10, 0x0

    :goto_119
    if-eqz v10, :cond_134

    .line 1091
    instance-of v6, v0, Landroid/widget/TextView;

    if-eqz v6, :cond_134

    .line 1092
    move-object v6, v0

    check-cast v6, Landroid/widget/TextView;

    sget-object v7, Lorg/vekendian/nexus/modules/NexusHost;->failure:Ljava/lang/String;

    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const v7, -0xa3a4

    const-string v8, "nexus_bad"

    .line 1094
    invoke-static {v1, v8, v7}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v7

    .line 1093
    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setTextColor(I)V

    goto :goto_152

    .line 1095
    :cond_134
    instance-of v6, v0, Landroid/widget/TextView;

    if-eqz v6, :cond_152

    .line 1096
    move-object v6, v0

    check-cast v6, Landroid/widget/TextView;

    const-string v7, "nexus_str_no_extensions"

    const-string v8, "No modules yet \u2014 tap + to add one"

    .line 1097
    invoke-static {v1, v7, v8}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    .line 1096
    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const v7, -0x575750

    const-string v8, "nexus_text2"

    .line 1100
    invoke-static {v1, v8, v7}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v7

    .line 1099
    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setTextColor(I)V

    :cond_152
    :goto_152
    if-nez v2, :cond_156

    const/4 v6, 0x0

    goto :goto_158

    :cond_156
    const/16 v6, 0x8

    .line 1102
    :goto_158
    invoke-virtual {v0, v6}, Landroid/view/View;->setVisibility(I)V

    :cond_15b
    const-string v0, "nexus_extensions_summary"

    const-string v6, "id"

    .line 1106
    invoke-static {v1, v0, v6}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    .line 1105
    invoke-virtual {v1, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v0

    .line 1107
    instance-of v7, v0, Landroid/widget/TextView;

    if-eqz v7, :cond_1bd

    if-lez v2, :cond_1b8

    const/4 v7, 0x2

    new-array v7, v7, [Ljava/lang/Object;

    .line 1110
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    const/4 v9, 0x0

    aput-object v8, v7, v9

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    aput-object v3, v7, v14

    const-string v3, "nexus_str_extensions_summary"

    const-string v8, "%1$d modules \u00b7 %2$d running"

    .line 1109
    invoke-static {v1, v3, v8, v7}, Lorg/vekendian/nexus/modules/NexusHost;->formatted(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    if-lez v4, :cond_1ad

    .line 1112
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " \u00b7 "

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-array v3, v14, [Ljava/lang/Object;

    .line 1113
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/4 v8, 0x0

    aput-object v4, v3, v8

    const-string v4, "nexus_str_extensions_errors"

    const-string v9, "%1$d errors"

    .line 1112
    invoke-static {v1, v4, v9, v3}, Lorg/vekendian/nexus/modules/NexusHost;->formatted(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    goto :goto_1ae

    :cond_1ad
    const/4 v8, 0x0

    .line 1115
    :goto_1ae
    move-object v4, v0

    check-cast v4, Landroid/widget/TextView;

    invoke-virtual {v4, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 1116
    invoke-virtual {v0, v8}, Landroid/view/View;->setVisibility(I)V

    goto :goto_1be

    :cond_1b8
    const/4 v8, 0x0

    .line 1118
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    goto :goto_1be

    :cond_1bd
    const/4 v8, 0x0

    :goto_1be
    const-string v0, "nexus_extensions_retry"

    .line 1122
    invoke-static {v1, v0, v6}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    .line 1121
    invoke-virtual {v1, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_1df

    if-nez v2, :cond_1d2

    .line 1124
    sget-object v1, Lorg/vekendian/nexus/modules/NexusHost;->failure:Ljava/lang/String;

    if-eqz v1, :cond_1d2

    const/4 v14, 0x0

    goto :goto_1d4

    :cond_1d2
    const/16 v14, 0x8

    :goto_1d4
    invoke-virtual {v0, v14}, Landroid/view/View;->setVisibility(I)V

    .line 1126
    new-instance v1, Lorg/vekendian/nexus/modules/NexusHost$10;

    invoke-direct {v1}, Lorg/vekendian/nexus/modules/NexusHost$10;-><init>()V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_1df
    move-object/from16 v1, v26

    if-eqz v1, :cond_1ef

    move/from16 v14, v25

    if-lez v14, :cond_1ef

    .line 1138
    new-instance v0, Lorg/vekendian/nexus/modules/NexusHost$11;

    invoke-direct {v0, v1, v14}, Lorg/vekendian/nexus/modules/NexusHost$11;-><init>(Landroid/widget/ScrollView;I)V

    invoke-virtual {v1, v0}, Landroid/widget/ScrollView;->post(Ljava/lang/Runnable;)Z

    :cond_1ef
    return-void
.end method

.method private static editText(Landroid/view/View;Ljava/lang/String;)Ljava/lang/String;
    .registers 2

    .line 4579
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->findByName(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object p0

    .line 4580
    instance-of p1, p0, Landroid/widget/EditText;

    if-eqz p1, :cond_13

    .line 4581
    check-cast p0, Landroid/widget/EditText;

    .line 4582
    invoke-virtual {p0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p0

    .line 4581
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_13
    const-string p0, ""

    return-object p0
.end method

.method private static ensureExecutor()V
    .registers 6

    .line 1002
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    if-nez v0, :cond_95

    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->failure:Ljava/lang/String;

    if-eqz v0, :cond_a

    goto/16 :goto_95

    .line 1005
    :cond_a
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->app:Landroid/content/Context;

    if-eqz v0, :cond_95

    sget v1, Lorg/vekendian/nexus/modules/NexusHost;->rawId:I

    if-nez v1, :cond_14

    goto/16 :goto_95

    .line 1008
    :cond_14
    invoke-static {v0, v1}, Lorg/vekendian/nexus/modules/ModuleLoader;->extract(Landroid/content/Context;I)Ljava/io/File;

    move-result-object v0

    if-nez v0, :cond_1f

    const-string v0, "executor asset unavailable"

    .line 1010
    sput-object v0, Lorg/vekendian/nexus/modules/NexusHost;->failure:Ljava/lang/String;

    return-void

    .line 1013
    :cond_1f
    new-instance v1, Lorg/vekendian/nexus/modules/ModuleLoader$Meta;

    invoke-direct {v1}, Lorg/vekendian/nexus/modules/ModuleLoader$Meta;-><init>()V

    const/4 v2, 0x1

    new-array v3, v2, [Ljava/lang/String;

    .line 1015
    sget-object v4, Lorg/vekendian/nexus/modules/NexusHost;->app:Landroid/content/Context;

    const-class v5, Lorg/vekendian/nexus/modules/NexusHost;

    invoke-virtual {v5}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v5

    invoke-static {v4, v5, v0, v1, v3}, Lorg/vekendian/nexus/modules/ModuleLoader;->load(Landroid/content/Context;Ljava/lang/ClassLoader;Ljava/io/File;Lorg/vekendian/nexus/modules/ModuleLoader$Meta;[Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const/4 v4, 0x0

    if-nez v0, :cond_3b

    aget-object v0, v3, v4

    .line 1017
    sput-object v0, Lorg/vekendian/nexus/modules/NexusHost;->failure:Ljava/lang/String;

    return-void

    .line 1020
    :cond_3b
    instance-of v5, v0, Lorg/vekendian/nexus/api/NexusExecutor;

    if-nez v5, :cond_44

    const-string v0, "entry class does not implement NexusExecutor"

    .line 1021
    sput-object v0, Lorg/vekendian/nexus/modules/NexusHost;->failure:Ljava/lang/String;

    return-void

    .line 1024
    :cond_44
    sput-object v0, Lorg/vekendian/nexus/modules/NexusHost;->module:Ljava/lang/Object;

    .line 1025
    move-object v5, v0

    check-cast v5, Lorg/vekendian/nexus/api/NexusExecutor;

    sput-object v5, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    .line 1026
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

    .line 1027
    iget v1, v1, Lorg/vekendian/nexus/modules/ModuleLoader$Meta;->version:I

    sput v1, Lorg/vekendian/nexus/modules/NexusHost;->moduleVersion:I

    new-array v1, v2, [Ljava/lang/Class;

    .line 1028
    const-class v5, Lorg/vekendian/nexus/api/ModuleApi;

    aput-object v5, v1, v4

    new-array v2, v2, [Ljava/lang/Object;

    sget-object v5, Lorg/vekendian/nexus/modules/NexusHost;->api:Lorg/vekendian/nexus/modules/ModuleApiImpl;

    aput-object v5, v2, v4

    const-string v5, "onLoad"

    invoke-static {v0, v5, v1, v2, v3}, Lorg/vekendian/nexus/modules/ModuleLoader;->call(Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Class;[Ljava/lang/Object;[Ljava/lang/String;)V

    aget-object v0, v3, v4

    if-eqz v0, :cond_75

    .line 1031
    sput-object v0, Lorg/vekendian/nexus/modules/NexusHost;->failure:Ljava/lang/String;

    .line 1033
    :cond_75
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Module Registry loaded: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v1, Lorg/vekendian/nexus/modules/NexusHost;->moduleName:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " v"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget v1, Lorg/vekendian/nexus/modules/NexusHost;->moduleVersion:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_95
    :goto_95
    return-void
.end method

.method public static ensureLaBConfig()V
    .registers 2

    :try_start_0
    const-string v0, "a.b"

    .line 3564
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const-string v1, "d"

    .line 3565
    invoke-static {v0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->findField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    if-nez v0, :cond_f

    return-void

    :cond_f
    const/4 v1, 0x1

    .line 3569
    invoke-virtual {v0, v1}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    const/4 v1, 0x0

    .line 3570
    invoke-virtual {v0, v1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v0, v0, Landroid/content/res/Configuration;
    :try_end_1a
    .catchall {:try_start_0 .. :try_end_1a} :catchall_24

    if-eqz v0, :cond_1d

    return-void

    .line 3576
    :cond_1d
    invoke-static {v1}, Lorg/vekendian/nexus/modules/NexusHost;->uiModePref(Landroid/content/Context;)I

    move-result v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->syncLaBConfig(I)V

    :catchall_24
    return-void
.end method

.method public static executor()Lorg/vekendian/nexus/api/NexusExecutor;
    .registers 1

    .line 362
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    return-object v0
.end method

.method private static findByModuleId(Ljava/lang/String;)Lorg/vekendian/nexus/api/ModuleInfo;
    .registers 5

    .line 1733
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    const/4 v1, 0x0

    if-eqz v0, :cond_2d

    if-nez p0, :cond_8

    goto :goto_2d

    .line 1737
    :cond_8
    :try_start_8
    invoke-interface {v0}, Lorg/vekendian/nexus/api/NexusExecutor;->modules()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_2d

    .line 1739
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_12
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2d

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lorg/vekendian/nexus/api/ModuleInfo;

    .line 1740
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

    .line 4569
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "id"

    invoke-static {v0, p1, v1}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_e

    const/4 p0, 0x0

    goto :goto_12

    .line 4570
    :cond_e
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    :goto_12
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

    .line 4611
    :try_start_2
    invoke-virtual {p0, p1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object p0
    :try_end_6
    .catch Ljava/lang/NoSuchFieldException; {:try_start_2 .. :try_end_6} :catch_7

    return-object p0

    .line 4609
    :catch_7
    invoke-virtual {p0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    move-result-object p0

    goto :goto_0

    :cond_c
    const/4 p0, 0x0

    return-object p0
.end method

.method private static findFieldInHierarchy(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;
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

    .line 2648
    :try_start_2
    invoke-virtual {p0, p1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object p0
    :try_end_6
    .catch Ljava/lang/NoSuchFieldException; {:try_start_2 .. :try_end_6} :catch_7

    return-object p0

    .line 2646
    :catch_7
    invoke-virtual {p0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    move-result-object p0

    goto :goto_0

    :cond_c
    const/4 p0, 0x0

    return-object p0
.end method

.method private static findMethodInHierarchy(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Method;
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/reflect/Method;"
        }
    .end annotation

    :goto_0
    if-eqz p0, :cond_f

    const/4 v0, 0x0

    :try_start_3
    new-array v0, v0, [Ljava/lang/Class;

    .line 2498
    invoke-virtual {p0, p1, v0}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p0
    :try_end_9
    .catch Ljava/lang/NoSuchMethodException; {:try_start_3 .. :try_end_9} :catch_a

    return-object p0

    .line 2496
    :catch_a
    invoke-virtual {p0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    move-result-object p0

    goto :goto_0

    :cond_f
    const/4 p0, 0x0

    return-object p0
.end method

.method private static findScroller(Landroid/view/View;)Landroid/widget/ScrollView;
    .registers 3

    const/4 v0, 0x0

    if-nez p0, :cond_5

    move-object p0, v0

    goto :goto_9

    .line 1147
    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p0

    .line 1148
    :goto_9
    instance-of v1, p0, Landroid/view/View;

    if-eqz v1, :cond_1b

    .line 1149
    instance-of v1, p0, Landroid/widget/ScrollView;

    if-eqz v1, :cond_14

    .line 1150
    check-cast p0, Landroid/widget/ScrollView;

    return-object p0

    .line 1152
    :cond_14
    check-cast p0, Landroid/view/View;

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p0

    goto :goto_9

    :cond_1b
    return-object v0
.end method

.method private static findTabWidget(Landroid/view/View;)Landroid/widget/TabWidget;
    .registers 3

    .line 3351
    instance-of v0, p0, Landroid/widget/TabWidget;

    if-eqz v0, :cond_7

    .line 3352
    check-cast p0, Landroid/widget/TabWidget;

    return-object p0

    .line 3354
    :cond_7
    instance-of v0, p0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_22

    .line 3355
    check-cast p0, Landroid/view/ViewGroup;

    const/4 v0, 0x0

    .line 3356
    :goto_e
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v1

    if-ge v0, v1, :cond_22

    .line 3357
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    invoke-static {v1}, Lorg/vekendian/nexus/modules/NexusHost;->findTabWidget(Landroid/view/View;)Landroid/widget/TabWidget;

    move-result-object v1

    if-eqz v1, :cond_1f

    return-object v1

    :cond_1f
    add-int/lit8 v0, v0, 0x1

    goto :goto_e

    :cond_22
    const/4 p0, 0x0

    return-object p0
.end method

.method private static fixWhiteSpans(Landroid/widget/TextView;Landroid/content/Context;)V
    .registers 13

    .line 3023
    :try_start_0
    invoke-virtual {p0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object p0

    .line 3024
    instance-of v0, p0, Landroid/text/Spannable;

    if-nez v0, :cond_9

    return-void

    .line 3029
    :cond_9
    move-object v0, p0

    check-cast v0, Landroid/text/Spanned;

    .line 3030
    move-object v1, p0

    check-cast v1, Landroid/text/Spannable;

    .line 3033
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result p0

    const-class v2, Landroid/text/style/ForegroundColorSpan;

    const/4 v3, 0x0

    invoke-interface {v0, v3, p0, v2}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object p0

    check-cast p0, [Landroid/text/style/ForegroundColorSpan;

    if-eqz p0, :cond_63

    .line 3035
    array-length v2, p0

    if-nez v2, :cond_22

    goto :goto_63

    :cond_22
    const-string v2, "nexus_text"

    const/4 v4, -0x1

    .line 3038
    invoke-static {p1, v2, v4}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v2

    const-string v5, "nexus_text2"

    const v6, -0x575750

    .line 3039
    invoke-static {p1, v5, v6}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result p1

    .line 3040
    array-length v5, p0

    :goto_33
    if-ge v3, v5, :cond_63

    aget-object v6, p0, v3

    .line 3041
    invoke-virtual {v6}, Landroid/text/style/ForegroundColorSpan;->getForegroundColor()I

    move-result v7

    if-ne v7, v4, :cond_3f

    move v8, v2

    goto :goto_47

    :cond_3f
    const v8, -0x555556

    if-ne v7, v8, :cond_46

    move v8, p1

    goto :goto_47

    :cond_46
    move v8, v7

    :goto_47
    if-eq v8, v7, :cond_60

    .line 3045
    invoke-interface {v0, v6}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    move-result v7

    .line 3046
    invoke-interface {v0, v6}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    move-result v9

    .line 3047
    invoke-interface {v0, v6}, Landroid/text/Spanned;->getSpanFlags(Ljava/lang/Object;)I

    move-result v10

    .line 3048
    invoke-interface {v1, v6}, Landroid/text/Spannable;->removeSpan(Ljava/lang/Object;)V

    .line 3049
    new-instance v6, Landroid/text/style/ForegroundColorSpan;

    invoke-direct {v6, v8}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    invoke-interface {v1, v6, v7, v9, v10}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V
    :try_end_60
    .catchall {:try_start_0 .. :try_end_60} :catchall_63

    :cond_60
    add-int/lit8 v3, v3, 0x1

    goto :goto_33

    :catchall_63
    :cond_63
    :goto_63
    return-void
.end method

.method private static footerParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;
    .registers 5

    .line 910
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, 0x0

    const/4 v2, -0x2

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-direct {v0, v1, v2, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    const/4 v2, 0x4

    .line 912
    invoke-static {p0, v2}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v3

    invoke-static {p0, v2}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result p0

    invoke-virtual {v0, v3, v1, p0, v1}, Landroid/widget/LinearLayout$LayoutParams;->setMargins(IIII)V

    return-object v0
.end method

.method public static forceSearchTabIfAgent(Landroid/view/View;)V
    .registers 3

    .line 2238
    :try_start_0
    instance-of v0, p0, Landroid/widget/TabHost;

    if-eqz v0, :cond_2e

    move-object v0, p0

    check-cast v0, Landroid/widget/TabHost;

    .line 2239
    invoke-virtual {v0}, Landroid/widget/TabHost;->getCurrentTab()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_2e

    .line 2240
    check-cast p0, Landroid/widget/TabHost;

    const/4 v0, 0x2

    invoke-virtual {p0, v0}, Landroid/widget/TabHost;->setCurrentTab(I)V
    :try_end_14
    .catchall {:try_start_0 .. :try_end_14} :catchall_15

    goto :goto_2e

    :catchall_15
    move-exception p0

    .line 2243
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "forceSearchTabIfAgent failed: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_2e
    :goto_2e
    return-void
.end method

.method private static varargs formatted(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
    .registers 5

    const-string v0, "string"

    .line 1159
    invoke-static {p0, p1, v0}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-eqz p1, :cond_d

    .line 1162
    :try_start_8
    invoke-virtual {p0, p1, p3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0
    :try_end_c
    .catchall {:try_start_8 .. :try_end_c} :catchall_d

    return-object p0

    .line 1166
    :catchall_d
    :cond_d
    sget-object p0, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-static {p0, p2, p3}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static freshInfo(Ljava/lang/String;)Lorg/vekendian/nexus/api/ModuleInfo;
    .registers 5

    .line 1394
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    const/4 v1, 0x0

    if-eqz v0, :cond_42

    if-nez p0, :cond_8

    goto :goto_42

    .line 1398
    :cond_8
    :try_start_8
    invoke-interface {v0}, Lorg/vekendian/nexus/api/NexusExecutor;->modules()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_42

    .line 1400
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_12
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_42

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lorg/vekendian/nexus/api/ModuleInfo;

    .line 1401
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

    .line 1407
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "freshInfo failed: "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_42
    :goto_42
    return-object v1
.end method

.method private static iconFor(Lorg/vekendian/nexus/api/ModuleInfo;)I
    .registers 5

    .line 1170
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->app:Landroid/content/Context;

    if-nez v0, :cond_6

    const/4 p0, 0x0

    return p0

    .line 1174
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

    :cond_19
    const-string p0, "nexus_ic_code"

    .line 1177
    invoke-static {v0, p0, v3}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p0

    return p0

    :cond_20
    :goto_20
    const-string p0, "nexus_ic_archive"

    .line 1175
    invoke-static {v0, p0, v3}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p0

    return p0
.end method

.method static idOfPath(Ljava/lang/String;)Ljava/lang/String;
    .registers 3

    if-nez p0, :cond_5

    const-string p0, ""

    return-object p0

    .line 1185
    :cond_5
    new-instance v0, Ljava/io/File;

    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object p0

    .line 1186
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {p0, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    const-string v1, ".lua"

    .line 1187
    invoke-virtual {v0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_2c

    const-string v1, ".jar"

    invoke-virtual {v0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_2c

    const-string v1, ".dex"

    .line 1188
    invoke-virtual {v0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_37

    :cond_2c
    const/4 v0, 0x0

    .line 1189
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    add-int/lit8 v1, v1, -0x4

    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p0

    :cond_37
    return-object p0
.end method

.method private static idOfUri(Landroid/net/Uri;)Ljava/lang/String;
    .registers 10

    const/4 v0, 0x1

    const/4 v1, 0x0

    .line 1688
    :try_start_2
    invoke-static {p0}, Landroid/provider/DocumentsContract;->getDocumentId(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_19

    const/16 v3, 0x3a

    .line 1690
    invoke-virtual {v2, v3}, Ljava/lang/String;->indexOf(I)I

    move-result v3

    if-ltz v3, :cond_16

    add-int/2addr v3, v0

    .line 1691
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

    .line 1695
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_2f

    .line 1696
    :cond_21
    invoke-virtual {p0}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_2a

    const-string p0, ""

    goto :goto_2e

    .line 1697
    :cond_2a
    invoke-static {p0}, Landroid/net/Uri;->decode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    :goto_2e
    move-object v1, p0

    :cond_2f
    const/16 p0, 0x2f

    .line 1699
    invoke-virtual {v1, p0}, Ljava/lang/String;->lastIndexOf(I)I

    move-result p0

    if-ltz p0, :cond_3c

    add-int/2addr p0, v0

    .line 1701
    invoke-virtual {v1, p0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    .line 1703
    :cond_3c
    sget-object p0, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {v1, p0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p0

    const-string v2, ".lua"

    .line 1704
    invoke-virtual {p0, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v2

    const/4 v3, 0x0

    if-nez v2, :cond_5b

    const-string v2, ".jar"

    invoke-virtual {p0, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_5b

    const-string v2, ".dex"

    .line 1705
    invoke-virtual {p0, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result p0

    if-eqz p0, :cond_65

    .line 1706
    :cond_5b
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result p0

    add-int/lit8 p0, p0, -0x4

    invoke-virtual {v1, v3, p0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v1

    .line 1708
    :cond_65
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v2, 0x0

    const/4 v4, 0x0

    .line 1710
    :goto_6c
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v5

    if-ge v2, v5, :cond_b4

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->length()I

    move-result v5

    const/16 v6, 0x30

    if-ge v5, v6, :cond_b4

    .line 1711
    invoke-virtual {v1, v2}, Ljava/lang/String;->charAt(I)C

    move-result v5

    const/16 v7, 0x61

    const/16 v8, 0x5f

    if-lt v5, v7, :cond_88

    const/16 v7, 0x7a

    if-le v5, v7, :cond_a3

    :cond_88
    const/16 v7, 0x41

    if-lt v5, v7, :cond_90

    const/16 v7, 0x5a

    if-le v5, v7, :cond_a3

    :cond_90
    if-lt v5, v6, :cond_96

    const/16 v6, 0x39

    if-le v5, v6, :cond_a3

    :cond_96
    const/16 v6, 0x2e

    if-eq v5, v6, :cond_a3

    const/16 v6, 0x2d

    if-eq v5, v6, :cond_a3

    if-ne v5, v8, :cond_a1

    goto :goto_a3

    :cond_a1
    const/4 v6, 0x0

    goto :goto_a4

    :cond_a3
    :goto_a3
    const/4 v6, 0x1

    :goto_a4
    if-eqz v6, :cond_ab

    .line 1715
    invoke-virtual {p0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const/4 v4, 0x0

    goto :goto_b1

    :cond_ab
    if-nez v4, :cond_b1

    .line 1718
    invoke-virtual {p0, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const/4 v4, 0x1

    :cond_b1
    :goto_b1
    add-int/lit8 v2, v2, 0x1

    goto :goto_6c

    .line 1722
    :cond_b4
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    :goto_b8
    const-string v1, "_"

    .line 1723
    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_f7

    const-string v2, "-"

    invoke-virtual {p0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_f7

    const-string v4, "."

    invoke-virtual {p0, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_d1

    goto :goto_f7

    .line 1726
    :cond_d1
    :goto_d1
    invoke-virtual {p0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v5

    if-nez v5, :cond_ed

    invoke-virtual {p0, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v5

    if-nez v5, :cond_ed

    invoke-virtual {p0, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_e4

    goto :goto_ed

    .line 1729
    :cond_e4
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_ec

    const-string p0, "module"

    :cond_ec
    return-object p0

    .line 1727
    :cond_ed
    :goto_ed
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v5

    sub-int/2addr v5, v0

    invoke-virtual {p0, v3, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p0

    goto :goto_d1

    .line 1724
    :cond_f7
    :goto_f7
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    goto :goto_b8
.end method

.method private static importFailed(Ljava/lang/String;)V
    .registers 3

    .line 983
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "import failed: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    .line 984
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->activity:Landroid/app/Activity;

    if-eqz v0, :cond_25

    .line 985
    sget-object v1, Lorg/vekendian/nexus/modules/NexusHost;->app:Landroid/content/Context;

    if-nez v1, :cond_1d

    goto :goto_25

    .line 988
    :cond_1d
    new-instance v1, Lorg/vekendian/nexus/modules/NexusHost$9;

    invoke-direct {v1, p0}, Lorg/vekendian/nexus/modules/NexusHost$9;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    :cond_25
    :goto_25
    return-void
.end method

.method private static importNow(Landroid/net/Uri;Lorg/vekendian/nexus/api/ModuleInfo;)V
    .registers 4

    .line 1782
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lorg/vekendian/nexus/modules/NexusHost$21;

    invoke-direct {v1, p0, p1}, Lorg/vekendian/nexus/modules/NexusHost$21;-><init>(Landroid/net/Uri;Lorg/vekendian/nexus/api/ModuleInfo;)V

    const-string p0, "NexusModules:replace"

    invoke-direct {v0, v1, p0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 1787
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method private static importReplaceNow(Landroid/net/Uri;Lorg/vekendian/nexus/api/ModuleInfo;)V
    .registers 7

    .line 1791
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    if-nez v0, :cond_a

    const-string p0, "executor not loaded"

    .line 1792
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->importFailed(Ljava/lang/String;)V

    return-void

    :cond_a
    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eqz p1, :cond_16

    .line 1795
    invoke-virtual {p1}, Lorg/vekendian/nexus/api/ModuleInfo;->autostart()Z

    move-result v2

    if-eqz v2, :cond_16

    const/4 v2, 0x1

    goto :goto_17

    :cond_16
    const/4 v2, 0x0

    :goto_17
    if-eqz p1, :cond_22

    .line 1798
    :try_start_19
    sget-object v3, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    invoke-virtual {p1}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v3, v4}, Lorg/vekendian/nexus/api/NexusExecutor;->remove(Ljava/lang/String;)Z

    .line 1800
    :cond_22
    sget-object v3, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    sget-object v4, Lorg/vekendian/nexus/modules/NexusHost;->app:Landroid/content/Context;

    invoke-interface {v3, v4, p0}, Lorg/vekendian/nexus/api/NexusExecutor;->add(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_32

    const-string p0, "the picked file is not a loadable module (.lua, .jar or .dex)"

    .line 1802
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->importFailed(Ljava/lang/String;)V

    return-void

    :cond_32
    if-eqz p1, :cond_4f

    .line 1807
    sget-object p1, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    invoke-interface {p1, p0, v2}, Lorg/vekendian/nexus/api/NexusExecutor;->setAutostart(Ljava/lang/String;Z)Z

    .line 1808
    sget-object p1, Lorg/vekendian/nexus/modules/NexusHost;->app:Landroid/content/Context;

    const-string v2, "nexus_str_module_updated"

    const-string v3, "Updated %1$s"

    new-array v4, v1, [Ljava/lang/Object;

    .line 1809
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->idOfPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    aput-object p0, v4, v0

    .line 1808
    invoke-static {p1, v2, v3, v4}, Lorg/vekendian/nexus/modules/NexusHost;->formatted(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p1, p0, v1}, Lorg/vekendian/nexus/modules/NexusToast;->show(Landroid/content/Context;Ljava/lang/String;I)V

    goto :goto_64

    .line 1811
    :cond_4f
    sget-object p1, Lorg/vekendian/nexus/modules/NexusHost;->app:Landroid/content/Context;

    const-string v2, "nexus_str_module_added"

    const-string v3, "Added %1$s"

    new-array v4, v1, [Ljava/lang/Object;

    .line 1812
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->idOfPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    aput-object p0, v4, v0

    .line 1811
    invoke-static {p1, v2, v3, v4}, Lorg/vekendian/nexus/modules/NexusHost;->formatted(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p1, p0, v1}, Lorg/vekendian/nexus/modules/NexusToast;->show(Landroid/content/Context;Ljava/lang/String;I)V

    .line 1814
    :goto_64
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->rerender()V
    :try_end_67
    .catchall {:try_start_19 .. :try_end_67} :catchall_68

    goto :goto_70

    :catchall_68
    move-exception p0

    .line 1816
    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->importFailed(Ljava/lang/String;)V

    :goto_70
    return-void
.end method

.method private static importUri(Landroid/net/Uri;)V
    .registers 3

    .line 929
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    if-nez v0, :cond_e

    .line 930
    sget-object p0, Lorg/vekendian/nexus/modules/NexusHost;->failure:Ljava/lang/String;

    if-nez p0, :cond_a

    const-string p0, "executor not loaded"

    :cond_a
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->importFailed(Ljava/lang/String;)V

    return-void

    .line 935
    :cond_e
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lorg/vekendian/nexus/modules/NexusHost$8;

    invoke-direct {v1, p0}, Lorg/vekendian/nexus/modules/NexusHost$8;-><init>(Landroid/net/Uri;)V

    const-string p0, "NexusModules:import"

    invoke-direct {v0, v1, p0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 940
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method private static importUriNow(Landroid/net/Uri;)V
    .registers 2

    .line 944
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->probeReadable(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_a

    .line 946
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->importFailed(Ljava/lang/String;)V

    return-void

    .line 949
    :cond_a
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->idOfUri(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->findByModuleId(Ljava/lang/String;)Lorg/vekendian/nexus/api/ModuleInfo;

    move-result-object v0

    if-eqz v0, :cond_18

    .line 951
    invoke-static {p0, v0}, Lorg/vekendian/nexus/modules/NexusHost;->askReplace(Landroid/net/Uri;Lorg/vekendian/nexus/api/ModuleInfo;)V

    return-void

    :cond_18
    const/4 v0, 0x0

    .line 954
    invoke-static {p0, v0}, Lorg/vekendian/nexus/modules/NexusHost;->importReplaceNow(Landroid/net/Uri;Lorg/vekendian/nexus/api/ModuleInfo;)V

    return-void
.end method

.method public static installSearchParallel(Ljava/lang/Object;)V
    .registers 6

    if-nez p0, :cond_3

    return-void

    .line 4041
    :cond_3
    :try_start_3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    const-string v1, "k"

    const/4 v2, 0x0

    new-array v3, v2, [Ljava/lang/Class;

    invoke-virtual {v0, v1, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    new-array v1, v2, [Ljava/lang/Object;

    invoke-virtual {v0, p0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 4042
    instance-of v1, v0, Landroid/view/View;

    if-nez v1, :cond_1b

    return-void

    .line 4045
    :cond_1b
    check-cast v0, Landroid/view/View;

    const-string v1, "nexus_search_mode_row"

    .line 4046
    invoke-static {v0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->findByName(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object v1

    if-nez v1, :cond_26

    return-void

    .line 4050
    :cond_26
    sput-object p0, Lorg/vekendian/nexus/modules/NexusHost;->parallelSearcher:Ljava/lang/Object;

    .line 4051
    sput-object v0, Lorg/vekendian/nexus/modules/NexusHost;->searchRootView:Landroid/view/View;

    .line 4052
    sput-boolean v2, Lorg/vekendian/nexus/modules/NexusHost;->searchParallelOn:Z

    const-string v3, "nexus_search_workers"

    .line 4053
    invoke-static {v0, v3}, Lorg/vekendian/nexus/modules/NexusHost;->textViewByName(Landroid/view/View;Ljava/lang/String;)Landroid/widget/TextView;

    move-result-object v3

    sput-object v3, Lorg/vekendian/nexus/modules/NexusHost;->searchWorkersView:Landroid/widget/TextView;

    const-string v3, "nexus_search_progress"

    .line 4054
    invoke-static {v0, v3}, Lorg/vekendian/nexus/modules/NexusHost;->textViewByName(Landroid/view/View;Ljava/lang/String;)Landroid/widget/TextView;

    move-result-object v3

    sput-object v3, Lorg/vekendian/nexus/modules/NexusHost;->searchProgressView:Landroid/widget/TextView;

    const-string v3, "F"

    const/4 v4, -0x1

    .line 4055
    invoke-static {p0, v3, v4}, Lorg/vekendian/nexus/modules/NexusHost;->readIntField(Ljava/lang/Object;Ljava/lang/String;I)I

    move-result p0

    if-eqz p0, :cond_4b

    const/4 v3, 0x3

    if-ne p0, v3, :cond_49

    goto :goto_4b

    :cond_49
    const/4 p0, 0x0

    goto :goto_4c

    :cond_4b
    :goto_4b
    const/4 p0, 0x1

    :goto_4c
    if-eqz p0, :cond_4f

    goto :goto_51

    :cond_4f
    const/16 v2, 0x8

    .line 4057
    :goto_51
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    const-string p0, "nexus_search_mode_single"

    .line 4058
    invoke-static {v0, p0}, Lorg/vekendian/nexus/modules/NexusHost;->findByName(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object p0

    sput-object p0, Lorg/vekendian/nexus/modules/NexusHost;->searchSingleButton:Landroid/view/View;

    const-string p0, "nexus_search_mode_parallel"

    .line 4059
    invoke-static {v0, p0}, Lorg/vekendian/nexus/modules/NexusHost;->findByName(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object p0

    sput-object p0, Lorg/vekendian/nexus/modules/NexusHost;->searchParallelButton:Landroid/view/View;

    .line 4060
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->updateModeButtons()V

    .line 4061
    sget-object p0, Lorg/vekendian/nexus/modules/NexusHost;->searchSingleButton:Landroid/view/View;

    if-eqz p0, :cond_75

    .line 4062
    sget-object p0, Lorg/vekendian/nexus/modules/NexusHost;->searchSingleButton:Landroid/view/View;

    new-instance v0, Lorg/vekendian/nexus/modules/NexusHost$26;

    invoke-direct {v0}, Lorg/vekendian/nexus/modules/NexusHost$26;-><init>()V

    invoke-virtual {p0, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 4075
    :cond_75
    sget-object p0, Lorg/vekendian/nexus/modules/NexusHost;->searchParallelButton:Landroid/view/View;

    if-eqz p0, :cond_9d

    .line 4076
    sget-object p0, Lorg/vekendian/nexus/modules/NexusHost;->searchParallelButton:Landroid/view/View;

    new-instance v0, Lorg/vekendian/nexus/modules/NexusHost$27;

    invoke-direct {v0}, Lorg/vekendian/nexus/modules/NexusHost$27;-><init>()V

    invoke-virtual {p0, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V
    :try_end_83
    .catchall {:try_start_3 .. :try_end_83} :catchall_84

    goto :goto_9d

    :catchall_84
    move-exception p0

    .line 4085
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "installSearchParallel failed: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_9d
    :goto_9d
    return-void
.end method

.method private static isFloatLogo(Landroid/view/View;)Z
    .registers 3

    const/4 v0, 0x0

    .line 3411
    :try_start_1
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v1

    if-gtz v1, :cond_8

    return v0

    .line 3415
    :cond_8
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    .line 3416
    invoke-virtual {p0, v1}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    move-result-object p0

    const-string v1, "app_icon"

    .line 3417
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_24

    const-string v1, "small_icon"

    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0
    :try_end_22
    .catchall {:try_start_1 .. :try_end_22} :catchall_25

    if-eqz p0, :cond_25

    :cond_24
    const/4 v0, 0x1

    :catchall_25
    :cond_25
    return v0
.end method

.method private static isScrollableContainer(Landroid/view/View;)Z
    .registers 2

    .line 2385
    instance-of v0, p0, Landroid/widget/ScrollView;

    if-nez v0, :cond_1f

    instance-of v0, p0, Landroid/widget/HorizontalScrollView;

    if-nez v0, :cond_1f

    instance-of v0, p0, Landroid/widget/AbsListView;

    if-nez v0, :cond_1f

    .line 2388
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p0

    const-string v0, "RecyclerView"

    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p0

    if-eqz p0, :cond_1d

    goto :goto_1f

    :cond_1d
    const/4 p0, 0x0

    goto :goto_20

    :cond_1f
    :goto_1f
    const/4 p0, 0x1

    :goto_20
    return p0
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

    .line 4491
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->busyLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_13

    const-string p1, "nexus_str_search_no_workers"

    const-string p2, "No workers attached"

    .line 4492
    invoke-static {p0, p1, p2}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/4 p2, 0x2

    invoke-static {p0, p1, p2}, Lorg/vekendian/nexus/modules/NexusToast;->show(Landroid/content/Context;Ljava/lang/String;I)V

    return-void

    .line 4497
    :cond_13
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    const/4 p1, 0x0

    .line 4498
    :goto_19
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    if-ge p1, v1, :cond_6a

    .line 4499
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "return gg.loadResults({"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    add-int/lit16 v2, p1, 0x1f4

    .line 4500
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v3

    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    move-result v3

    move v4, p1

    :goto_31
    if-ge v4, v3, :cond_5c

    if-le v4, p1, :cond_3a

    const/16 v5, 0x2c

    .line 4503
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 4505
    :cond_3a
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Long;

    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    const-string v7, "{address="

    .line 4506
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v5, ",flags="

    .line 4507
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v5, 0x7d

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    add-int/lit8 v4, v4, 0x1

    goto :goto_31

    :cond_5c
    const-string p1, "})"

    .line 4509
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4510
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

    const-string v0, "NexusMod"

    .line 925
    invoke-static {v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method private static luaString(Ljava/lang/String;)Ljava/lang/String;
    .registers 6

    .line 4555
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "\""

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const/4 v1, 0x0

    .line 4556
    :goto_8
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v2

    const/16 v3, 0x22

    if-ge v1, v2, :cond_2b

    .line 4557
    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v2

    const/16 v4, 0x5c

    if-eq v2, v4, :cond_1a

    if-ne v2, v3, :cond_1d

    .line 4559
    :cond_1a
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :cond_1d
    const/16 v3, 0xa

    if-eq v2, v3, :cond_28

    const/16 v3, 0xd

    if-eq v2, v3, :cond_28

    .line 4562
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :cond_28
    add-int/lit8 v1, v1, 0x1

    goto :goto_8

    .line 4565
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

    .line 902
    invoke-virtual {p0, v0, v0, p2, v0}, Landroid/widget/Button;->setCompoundDrawablesRelativeWithIntrinsicBounds(IIII)V

    goto :goto_c

    .line 904
    :cond_9
    invoke-virtual {p0, v0, v0, v0, v0}, Landroid/widget/Button;->setCompoundDrawablesRelativeWithIntrinsicBounds(IIII)V

    :goto_c
    return-void
.end method

.method private static materialAccent(Landroid/content/Context;)Z
    .registers 3

    .line 2287
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->accentMode(Landroid/content/Context;)I

    move-result p0

    const/4 v0, 0x1

    if-ne p0, v0, :cond_e

    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1b

    if-lt p0, v1, :cond_e

    goto :goto_f

    :cond_e
    const/4 v0, 0x0

    :goto_f
    return v0
.end method

.method private static moduleDesc(Landroid/app/Activity;[ILorg/vekendian/nexus/api/ModuleInfo;)Ljava/lang/String;
    .registers 4

    .line 1286
    invoke-virtual {p2}, Lorg/vekendian/nexus/api/ModuleInfo;->description()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_15

    invoke-virtual {p2}, Lorg/vekendian/nexus/api/ModuleInfo;->description()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    if-lez p1, :cond_15

    .line 1287
    invoke-virtual {p2}, Lorg/vekendian/nexus/api/ModuleInfo;->description()Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 1289
    :cond_15
    invoke-virtual {p2}, Lorg/vekendian/nexus/api/ModuleInfo;->type()Lorg/vekendian/nexus/api/ModuleInfo$Type;

    move-result-object p1

    sget-object v0, Lorg/vekendian/nexus/api/ModuleInfo$Type;->JAR:Lorg/vekendian/nexus/api/ModuleInfo$Type;

    if-ne p1, v0, :cond_26

    const-string p1, "nexus_str_extension_jar"

    const-string p2, "JAR Module"

    .line 1290
    invoke-static {p0, p1, p2}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 1292
    :cond_26
    invoke-virtual {p2}, Lorg/vekendian/nexus/api/ModuleInfo;->type()Lorg/vekendian/nexus/api/ModuleInfo$Type;

    move-result-object p1

    sget-object p2, Lorg/vekendian/nexus/api/ModuleInfo$Type;->DEX:Lorg/vekendian/nexus/api/ModuleInfo$Type;

    if-ne p1, p2, :cond_37

    const-string p1, "nexus_str_extension_dex"

    const-string p2, "DEX Module"

    .line 1293
    invoke-static {p0, p1, p2}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0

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

    .line 1203
    invoke-virtual {p1}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_9

    const-string v0, ""

    goto :goto_d

    :cond_9
    invoke-virtual {p1}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v0

    .line 1204
    :goto_d
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->modulesDir()Ljava/lang/String;

    move-result-object v1

    .line 1206
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_20

    .line 1207
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    goto :goto_21

    :cond_20
    move-object v1, v0

    :goto_21
    const-string v2, "/"

    .line 1209
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    const/4 v3, 0x1

    if-eqz v2, :cond_2f

    .line 1210
    invoke-virtual {v1, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    goto :goto_21

    .line 1212
    :cond_2f
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_3e

    .line 1213
    new-instance v1, Ljava/io/File;

    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v1

    .line 1216
    :cond_3e
    invoke-virtual {p1}, Lorg/vekendian/nexus/api/ModuleInfo;->type()Lorg/vekendian/nexus/api/ModuleInfo$Type;

    move-result-object v0

    sget-object v2, Lorg/vekendian/nexus/api/ModuleInfo$Type;->JAR:Lorg/vekendian/nexus/api/ModuleInfo$Type;

    if-ne v0, v2, :cond_4f

    const-string v0, "nexus_str_extension_jar"

    const-string v2, "JAR Module"

    .line 1217
    invoke-static {p0, v0, v2}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_68

    .line 1218
    :cond_4f
    invoke-virtual {p1}, Lorg/vekendian/nexus/api/ModuleInfo;->type()Lorg/vekendian/nexus/api/ModuleInfo$Type;

    move-result-object v0

    sget-object v2, Lorg/vekendian/nexus/api/ModuleInfo$Type;->DEX:Lorg/vekendian/nexus/api/ModuleInfo$Type;

    if-ne v0, v2, :cond_60

    const-string v0, "nexus_str_extension_dex"

    const-string v2, "DEX Module"

    .line 1219
    invoke-static {p0, v0, v2}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_68

    :cond_60
    const-string v0, "nexus_str_extension_lua"

    const-string v2, "Lua Module"

    .line 1221
    invoke-static {p0, v0, v2}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 1223
    :goto_68
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " \u00b7 "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    new-array v4, v3, [Ljava/lang/Object;

    .line 1224
    invoke-virtual {p1}, Lorg/vekendian/nexus/api/ModuleInfo;->size()J

    move-result-wide v5

    long-to-double v5, v5

    const-wide/high16 v7, 0x4090000000000000L    # 1024.0

    div-double/2addr v5, v7

    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v5

    const/4 v6, 0x0

    aput-object v5, v4, v6

    const-string v5, " \u00b7 %.1f KB"

    .line 1223
    invoke-static {v1, v5, v4}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 1225
    invoke-virtual {p1}, Lorg/vekendian/nexus/api/ModuleInfo;->autostart()Z

    move-result v2

    if-eqz v2, :cond_b8

    .line 1226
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

    .line 1228
    :cond_b8
    invoke-virtual {p1}, Lorg/vekendian/nexus/api/ModuleInfo;->dependsOn()[Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_148

    .line 1229
    array-length v2, p1

    if-lez v2, :cond_148

    .line 1230
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 1231
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 1232
    array-length v5, p1

    const/4 v7, 0x0

    :goto_cd
    if-ge v7, v5, :cond_f7

    aget-object v8, p1, v7

    const-string v9, ", "

    if-eqz p2, :cond_e8

    .line 1233
    invoke-interface {p2, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_e8

    .line 1234
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->length()I

    move-result v10

    if-lez v10, :cond_e4

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1235
    :cond_e4
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_f4

    .line 1237
    :cond_e8
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->length()I

    move-result v10

    if-lez v10, :cond_f1

    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1238
    :cond_f1
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_f4
    add-int/lit8 v7, v7, 0x1

    goto :goto_cd

    .line 1241
    :cond_f7
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->length()I

    move-result p1

    if-lez p1, :cond_120

    .line 1242
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-array p2, v3, [Ljava/lang/Object;

    .line 1244
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    aput-object v0, p2, v6

    const-string v0, "nexus_str_extension_missing"

    const-string v1, "missing %1$s"

    .line 1242
    invoke-static {p0, v0, v1, p2}, Lorg/vekendian/nexus/modules/NexusHost;->formatted(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_148

    .line 1245
    :cond_120
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->length()I

    move-result p1

    if-lez p1, :cond_148

    .line 1246
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-array p2, v3, [Ljava/lang/Object;

    .line 1248
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    aput-object v0, p2, v6

    const-string v0, "nexus_str_extension_needs"

    const-string v1, "needs %1$s"

    .line 1246
    invoke-static {p0, v0, v1, p2}, Lorg/vekendian/nexus/modules/NexusHost;->formatted(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    :cond_148
    :goto_148
    return-object v1
.end method

.method static modulesDir()Ljava/lang/String;
    .registers 3

    .line 921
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

.method private static onAccentInk(I)I
    .registers 7

    .line 3664
    invoke-static {p0}, Landroid/graphics/Color;->red(I)I

    move-result v0

    int-to-double v0, v0

    const-wide v2, 0x3fd322d0e5604189L    # 0.299

    mul-double v0, v0, v2

    .line 3665
    invoke-static {p0}, Landroid/graphics/Color;->green(I)I

    move-result v2

    int-to-double v2, v2

    const-wide v4, 0x3fe2c8b439581062L    # 0.587

    mul-double v2, v2, v4

    add-double/2addr v0, v2

    .line 3666
    invoke-static {p0}, Landroid/graphics/Color;->blue(I)I

    move-result p0

    int-to-double v2, p0

    const-wide v4, 0x3fbd2f1a9fbe76c9L    # 0.114

    mul-double v2, v2, v4

    add-double/2addr v0, v2

    const-wide v2, 0x406fe00000000000L    # 255.0

    div-double/2addr v0, v2

    const-wide v2, 0x3fe199999999999aL    # 0.55

    cmpl-double p0, v0, v2

    if-lez p0, :cond_39

    const p0, -0xe5e5e4

    goto :goto_3a

    :cond_39
    const/4 p0, -0x1

    :goto_3a
    return p0
.end method

.method static onModuleClicked(Lorg/vekendian/nexus/api/ModuleInfo;)V
    .registers 2

    if-nez p0, :cond_3

    return-void

    .line 1389
    :cond_3
    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->freshInfo(Ljava/lang/String;)Lorg/vekendian/nexus/api/ModuleInfo;

    move-result-object v0

    if-eqz v0, :cond_e

    move-object p0, v0

    .line 1390
    :cond_e
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->showModuleDetail(Lorg/vekendian/nexus/api/ModuleInfo;)V

    return-void
.end method

.method static onRemoveClicked(Lorg/vekendian/nexus/api/ModuleInfo;)V
    .registers 7

    if-nez p0, :cond_3

    return-void

    .line 1356
    :cond_3
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->activity:Landroid/app/Activity;

    .line 1357
    sget-object v1, Lorg/vekendian/nexus/modules/NexusHost;->ids:[I

    if-eqz v0, :cond_5f

    if-nez v1, :cond_c

    goto :goto_5f

    .line 1362
    :cond_c
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->dialogContext()Landroid/content/Context;

    move-result-object v0

    if-nez v0, :cond_16

    .line 1364
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->removeModule(Lorg/vekendian/nexus/api/ModuleInfo;)V

    return-void

    .line 1367
    :cond_16
    new-instance v2, Landroid/app/AlertDialog$Builder;

    invoke-direct {v2, v0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    const/16 v3, 0xe

    aget v3, v1, v3

    .line 1368
    invoke-virtual {v2, v3}, Landroid/app/AlertDialog$Builder;->setTitle(I)Landroid/app/AlertDialog$Builder;

    move-result-object v2

    const/16 v3, 0xf

    aget v1, v1, v3

    const/4 v3, 0x1

    new-array v3, v3, [Ljava/lang/Object;

    const/4 v4, 0x0

    .line 1370
    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->name()Ljava/lang/String;

    move-result-object v5

    if-nez v5, :cond_36

    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v5

    goto :goto_3a

    :cond_36
    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->name()Ljava/lang/String;

    move-result-object v5

    :goto_3a
    aput-object v5, v3, v4

    .line 1369
    invoke-virtual {v0, v1, v3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    const v2, 0x104000a

    new-instance v3, Lorg/vekendian/nexus/modules/NexusHost$13;

    invoke-direct {v3, p0}, Lorg/vekendian/nexus/modules/NexusHost$13;-><init>(Lorg/vekendian/nexus/api/ModuleInfo;)V

    .line 1371
    invoke-virtual {v1, v2, v3}, Landroid/app/AlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object p0

    const/high16 v1, 0x1040000

    const/4 v2, 0x0

    .line 1377
    invoke-virtual {p0, v1, v2}, Landroid/app/AlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object p0

    .line 1378
    invoke-virtual {p0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object p0

    .line 1379
    invoke-static {v0, p0}, Lorg/vekendian/nexus/modules/NexusHost;->showDialog(Landroid/content/Context;Landroid/app/AlertDialog;)V

    return-void

    .line 1359
    :cond_5f
    :goto_5f
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->removeModule(Lorg/vekendian/nexus/api/ModuleInfo;)V

    return-void
.end method

.method private static paletteRemap(Landroid/content/Context;)Ljava/util/Map;
    .registers 31
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    move-object/from16 v0, p0

    .line 2774
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 2777
    :try_start_7
    new-instance v2, Landroid/content/res/Configuration;

    .line 2779
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v3

    invoke-direct {v2, v3}, Landroid/content/res/Configuration;-><init>(Landroid/content/res/Configuration;)V

    .line 2780
    new-instance v3, Landroid/content/res/Configuration;

    .line 2782
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    invoke-virtual {v4}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v4

    invoke-direct {v3, v4}, Landroid/content/res/Configuration;-><init>(Landroid/content/res/Configuration;)V

    .line 2784
    iget v4, v2, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v4, v4, -0x31

    or-int/lit8 v4, v4, 0x10

    iput v4, v2, Landroid/content/res/Configuration;->uiMode:I

    .line 2786
    iget v4, v3, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v4, v4, -0x31

    const/16 v5, 0x20

    or-int/2addr v4, v5

    iput v4, v3, Landroid/content/res/Configuration;->uiMode:I

    .line 2788
    invoke-virtual {v0, v2}, Landroid/content/Context;->createConfigurationContext(Landroid/content/res/Configuration;)Landroid/content/Context;

    move-result-object v2

    .line 2789
    invoke-virtual {v0, v3}, Landroid/content/Context;->createConfigurationContext(Landroid/content/res/Configuration;)Landroid/content/Context;

    move-result-object v3

    .line 2790
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v0, v0, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v0, v0, 0x30

    const/4 v4, 0x0

    if-ne v0, v5, :cond_4b

    const/4 v0, 0x1

    goto :goto_4c

    :cond_4b
    const/4 v0, 0x0

    :goto_4c
    const/16 v5, 0x18

    const-string v6, "nexus_text"

    const-string v7, "nexus_text2"

    const-string v8, "address"

    const-string v9, "region_code"

    const-string v10, "region_system_code"

    const-string v11, "region_good"

    const-string v12, "region_other"

    const-string v13, "region_slow"

    const-string v14, "type_dword"

    const-string v15, "type_float"

    const-string v16, "type_double"

    const-string v17, "type_word"

    const-string v18, "type_byte"

    const-string v19, "type_qword"

    const-string v20, "type_xor"

    const-string v21, "process_name"

    const-string v22, "process_pid"

    const-string v23, "process_size"

    const-string v24, "alert"

    const-string v25, "pointer_executable"

    const-string v26, "pointer_executable_writable"

    const-string v27, "pointer_writable"

    const-string v28, "pointer_readable"

    const-string v29, "pointer_unknown"

    .line 2792
    filled-new-array/range {v6 .. v29}, [Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x0

    :goto_83
    if-ge v7, v5, :cond_c4

    .line 2801
    aget-object v8, v6, v7

    .line 2802
    invoke-static {v2, v8, v4}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v9

    .line 2803
    invoke-static {v3, v8, v4}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v8

    if-eqz v9, :cond_a8

    if-eqz v8, :cond_a8

    if-eq v9, v8, :cond_a8

    if-eqz v0, :cond_99

    move v10, v9

    goto :goto_9a

    :cond_99
    move v10, v8

    .line 2805
    :goto_9a
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    if-eqz v0, :cond_a1

    move v9, v8

    :cond_a1
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-interface {v1, v10, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_a8
    .catchall {:try_start_7 .. :try_end_a8} :catchall_ab

    :cond_a8
    add-int/lit8 v7, v7, 0x1

    goto :goto_83

    :catchall_ab
    move-exception v0

    .line 2809
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "paletteRemap failed: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_c4
    return-object v1
.end method

.method public static park(Landroid/net/Uri;)V
    .registers 3

    .line 159
    sput-object p0, Lorg/vekendian/nexus/modules/NexusHost;->pending:Landroid/net/Uri;

    if-eqz p0, :cond_18

    .line 161
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "parked "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_18
    return-void
.end method

.method public static parkFromActivity(Landroid/app/Activity;Landroid/net/Uri;)V
    .registers 4

    if-eqz p1, :cond_26

    if-eqz p0, :cond_26

    .line 148
    :try_start_4
    invoke-virtual {p0}, Landroid/app/Activity;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p0

    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0}, Landroid/content/ContentResolver;->takePersistableUriPermission(Landroid/net/Uri;I)V
    :try_end_c
    .catchall {:try_start_4 .. :try_end_c} :catchall_d

    goto :goto_26

    :catchall_d
    move-exception p0

    .line 151
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "persistable grant refused at pick: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    .line 154
    :cond_26
    :goto_26
    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->park(Landroid/net/Uri;)V

    return-void
.end method

.method private static parseLongOr(Ljava/lang/String;J)J
    .registers 3

    if-nez p0, :cond_3

    return-wide p1

    .line 4548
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
    return-wide p1
.end method

.method private static permissionButton(Landroid/content/Context;I)Landroid/widget/Button;
    .registers 3

    const/4 v0, 0x1

    .line 791
    invoke-static {p0, p1, v0}, Lorg/vekendian/nexus/modules/NexusHost;->permissionButton(Landroid/content/Context;IZ)Landroid/widget/Button;

    move-result-object p0

    return-object p0
.end method

.method private static permissionButton(Landroid/content/Context;IZ)Landroid/widget/Button;
    .registers 6

    .line 795
    new-instance v0, Landroid/widget/Button;

    invoke-direct {v0, p0}, Landroid/widget/Button;-><init>(Landroid/content/Context;)V

    const-string v1, "nexus_accent_button"

    .line 796
    invoke-virtual {v0, v1}, Landroid/widget/Button;->setTag(Ljava/lang/Object;)V

    .line 797
    invoke-virtual {v0, p1}, Landroid/widget/Button;->setText(I)V

    const/4 p1, 0x0

    .line 798
    invoke-virtual {v0, p1}, Landroid/widget/Button;->setAllCaps(Z)V

    const/16 v1, 0x11

    .line 799
    invoke-virtual {v0, v1}, Landroid/widget/Button;->setGravity(I)V

    const/16 v1, 0x58

    .line 800
    invoke-static {p0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v2

    invoke-virtual {v0, v2}, Landroid/widget/Button;->setMinWidth(I)V

    .line 801
    invoke-static {p0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setMinimumWidth(I)V

    const/16 v1, 0x30

    .line 802
    invoke-static {p0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setMinimumHeight(I)V

    const/16 v1, 0xa

    .line 803
    invoke-static {p0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v2

    invoke-static {p0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v1

    invoke-virtual {v0, v2, p1, v1, p1}, Landroid/widget/Button;->setPadding(IIII)V

    if-eqz p2, :cond_41

    const-string v1, "nexus_bg_choice"

    goto :goto_43

    :cond_41
    const-string v1, "nexus_bg_button"

    :goto_43
    const-string v2, "drawable"

    .line 804
    invoke-static {p0, v1, v2}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    if-eqz v1, :cond_4e

    .line 807
    invoke-virtual {v0, v1}, Landroid/widget/Button;->setBackgroundResource(I)V

    :cond_4e
    const/4 v1, 0x0

    .line 812
    invoke-virtual {v0, v1}, Landroid/widget/Button;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V

    if-eqz p2, :cond_6a

    const-string p2, "nexus_choice_text"

    const-string v1, "color"

    .line 814
    invoke-static {p0, p2, v1}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p2

    if-eqz p2, :cond_76

    .line 816
    invoke-virtual {v0}, Landroid/widget/Button;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, p2}, Landroid/content/res/Resources;->getColorStateList(I)Landroid/content/res/ColorStateList;

    move-result-object p2

    invoke-virtual {v0, p2}, Landroid/widget/Button;->setTextColor(Landroid/content/res/ColorStateList;)V

    goto :goto_76

    :cond_6a
    const p2, -0xe5e5e4

    const-string v1, "nexus_on_orange"

    .line 820
    invoke-static {p0, v1, p2}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result p2

    invoke-virtual {v0, p2}, Landroid/widget/Button;->setTextColor(I)V

    .line 822
    :cond_76
    :goto_76
    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, -0x2

    invoke-direct {p2, v1, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/4 v1, 0x6

    .line 825
    invoke-static {p0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result p0

    invoke-virtual {p2, p0, p1, p1, p1}, Landroid/widget/LinearLayout$LayoutParams;->setMargins(IIII)V

    .line 826
    invoke-virtual {v0, p2}, Landroid/widget/Button;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-object v0
.end method

.method public static permissions(Landroid/content/Context;[I)V
    .registers 23

    move-object/from16 v0, p1

    const-string v1, ""

    if-eqz p0, :cond_234

    if-eqz v0, :cond_234

    .line 376
    array-length v2, v0

    const/16 v3, 0xb

    if-ge v2, v3, :cond_f

    goto/16 :goto_234

    .line 379
    :cond_f
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->dialogContext()Landroid/content/Context;

    move-result-object v2

    if-nez v2, :cond_1b

    const-string v0, "permissions dialog needs a running Nexus host"

    .line 381
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    return-void

    .line 385
    :cond_1b
    :try_start_1b
    invoke-static {}, Lorg/vekendian/nexus/modules/LuaBridge;->migrateBroadGrants()V

    .line 386
    invoke-static {}, Lorg/vekendian/nexus/modules/LuaBridge;->capabilities()[Ljava/lang/String;

    move-result-object v3

    .line 387
    array-length v4, v3

    new-array v10, v4, [Landroid/widget/Button;

    .line 388
    array-length v4, v3

    new-array v11, v4, [Landroid/widget/Button;

    const/4 v12, 0x1

    new-array v13, v12, [Landroid/app/AlertDialog;

    .line 391
    new-instance v14, Landroid/widget/LinearLayout;

    invoke-direct {v14, v2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 392
    invoke-virtual {v14, v12}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v4, 0x14

    .line 393
    invoke-static {v2, v4}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v5

    const/16 v6, 0x8

    invoke-static {v2, v6}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v6

    invoke-static {v2, v4}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v4

    const/4 v15, 0x4

    invoke-static {v2, v15}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v7

    invoke-virtual {v14, v5, v6, v4, v7}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 397
    new-instance v4, Landroid/widget/TextView;

    invoke-direct {v4, v2}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    const-string v5, "nexus_str_perm_default_note"

    .line 398
    invoke-static {v2, v5, v1}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 v9, 0x41400000    # 12.0f

    .line 399
    invoke-virtual {v4, v9}, Landroid/widget/TextView;->setTextSize(F)V

    .line 400
    invoke-static {v2}, Lorg/vekendian/nexus/modules/NexusHost;->materialAccent(Landroid/content/Context;)Z

    move-result v5

    if-eqz v5, :cond_70

    .line 401
    invoke-static {v2}, Lorg/vekendian/nexus/modules/NexusHost;->accentColor(Landroid/content/Context;)I

    move-result v5

    const v6, 0x3f51eb85    # 0.82f

    invoke-static {v5, v6}, Lorg/vekendian/nexus/modules/NexusHost;->shade(IF)I

    move-result v5

    goto :goto_78

    :cond_70
    const-string v5, "nexus_orange_dim"

    const/16 v6, -0x4c9a

    .line 402
    invoke-static {v2, v5, v6}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v5

    .line 400
    :goto_78
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setTextColor(I)V

    .line 403
    invoke-static {v2, v15}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v5

    const/4 v8, 0x0

    invoke-virtual {v4, v8, v8, v8, v5}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 404
    invoke-virtual {v14, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    const/4 v7, 0x0

    .line 406
    :goto_87
    array-length v4, v3

    const/4 v5, 0x6

    if-ge v7, v4, :cond_15d

    .line 407
    aget-object v6, v3, v7

    .line 408
    new-instance v4, Landroid/widget/LinearLayout;

    invoke-direct {v4, v2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 409
    invoke-virtual {v4, v8}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v15, 0x10

    .line 410
    invoke-virtual {v4, v15}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 411
    invoke-static {v2, v5}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v15

    invoke-static {v2, v5}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v5

    invoke-virtual {v4, v8, v15, v8, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 415
    new-instance v5, Landroid/widget/LinearLayout;

    invoke-direct {v5, v2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 416
    invoke-virtual {v5, v12}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 418
    new-instance v15, Landroid/widget/TextView;

    invoke-direct {v15, v2}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    add-int/lit8 v12, v7, 0x8

    .line 419
    array-length v8, v0

    if-ge v12, v8, :cond_bd

    .line 420
    aget v8, v0, v12

    invoke-virtual {v15, v8}, Landroid/widget/TextView;->setText(I)V

    goto :goto_c0

    .line 422
    :cond_bd
    invoke-virtual {v15, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :goto_c0
    const/high16 v8, 0x41700000    # 15.0f

    .line 424
    invoke-virtual {v15, v8}, Landroid/widget/TextView;->setTextSize(F)V

    const-string v8, "nexus_text"

    const v12, -0xe8e8e6

    .line 428
    invoke-static {v2, v8, v12}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v8

    invoke-virtual {v15, v8}, Landroid/widget/TextView;->setTextColor(I)V

    .line 429
    invoke-virtual {v5, v15}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 431
    invoke-static {v6}, Lorg/vekendian/nexus/modules/LuaBridge;->scriptOverride(Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_fa

    .line 432
    new-instance v8, Landroid/widget/TextView;

    invoke-direct {v8, v2}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    const-string v12, "nexus_str_perm_script_override"

    .line 433
    invoke-static {v2, v12, v1}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v8, v12}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 434
    invoke-virtual {v8, v9}, Landroid/widget/TextView;->setTextSize(F)V

    const-string v12, "nexus_text2"

    const v15, -0x575750

    .line 435
    invoke-static {v2, v12, v15}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v12

    invoke-virtual {v8, v12}, Landroid/widget/TextView;->setTextColor(I)V

    .line 436
    invoke-virtual {v5, v8}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 438
    :cond_fa
    new-instance v8, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v12, -0x2

    const/high16 v15, 0x3f800000    # 1.0f

    const/4 v9, 0x0

    invoke-direct {v8, v9, v12, v15}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v5, v8}, Landroid/widget/LinearLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 440
    invoke-virtual {v4, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    const/4 v5, 0x1

    .line 442
    aget v8, v0, v5

    invoke-static {v2, v8}, Lorg/vekendian/nexus/modules/NexusHost;->permissionButton(Landroid/content/Context;I)Landroid/widget/Button;

    move-result-object v12

    const/4 v5, 0x2

    .line 443
    aget v5, v0, v5

    invoke-static {v2, v5}, Lorg/vekendian/nexus/modules/NexusHost;->permissionButton(Landroid/content/Context;I)Landroid/widget/Button;

    move-result-object v15

    .line 444
    aput-object v12, v10, v7

    .line 445
    aput-object v15, v11, v7

    .line 446
    new-instance v8, Lorg/vekendian/nexus/modules/NexusHost$1;

    move-object v5, v4

    move-object v4, v8

    move-object/from16 v16, v1

    move-object v1, v5

    move-object v5, v6

    move-object/from16 v18, v6

    move-object v6, v2

    move/from16 v19, v7

    move-object v7, v3

    move-object v9, v8

    move-object/from16 v20, v13

    const/4 v13, 0x0

    move-object v8, v10

    move-object v13, v9

    const/high16 v17, 0x41400000    # 12.0f

    move-object v9, v11

    invoke-direct/range {v4 .. v9}, Lorg/vekendian/nexus/modules/NexusHost$1;-><init>(Ljava/lang/String;Landroid/content/Context;[Ljava/lang/String;[Landroid/widget/Button;[Landroid/widget/Button;)V

    invoke-virtual {v12, v13}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 452
    new-instance v13, Lorg/vekendian/nexus/modules/NexusHost$2;

    move-object v4, v13

    move-object/from16 v5, v18

    move-object v6, v2

    move-object v7, v3

    move-object v8, v10

    move-object v9, v11

    invoke-direct/range {v4 .. v9}, Lorg/vekendian/nexus/modules/NexusHost$2;-><init>(Ljava/lang/String;Landroid/content/Context;[Ljava/lang/String;[Landroid/widget/Button;[Landroid/widget/Button;)V

    invoke-virtual {v15, v13}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 458
    invoke-virtual {v1, v12}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 459
    invoke-virtual {v1, v15}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 460
    invoke-virtual {v14, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    add-int/lit8 v7, v19, 0x1

    move-object/from16 v1, v16

    move-object/from16 v13, v20

    const/4 v8, 0x0

    const/high16 v9, 0x41400000    # 12.0f

    const/4 v12, 0x1

    const/4 v15, 0x4

    goto/16 :goto_87

    :cond_15d
    move-object/from16 v20, v13

    .line 463
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v4, 0x0

    .line 464
    invoke-virtual {v1, v4}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v6, 0xa

    .line 465
    invoke-static {v2, v6}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v6

    invoke-virtual {v1, v4, v6, v4, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    const/4 v6, 0x3

    .line 466
    aget v6, v0, v6

    invoke-static {v2, v6, v4}, Lorg/vekendian/nexus/modules/NexusHost;->permissionButton(Landroid/content/Context;IZ)Landroid/widget/Button;

    move-result-object v6

    .line 467
    invoke-static {v2}, Lorg/vekendian/nexus/modules/NexusHost;->footerParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v4

    invoke-virtual {v6, v4}, Landroid/widget/Button;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 468
    new-instance v4, Lorg/vekendian/nexus/modules/NexusHost$3;

    invoke-direct {v4, v3, v2, v10, v11}, Lorg/vekendian/nexus/modules/NexusHost$3;-><init>([Ljava/lang/String;Landroid/content/Context;[Landroid/widget/Button;[Landroid/widget/Button;)V

    invoke-virtual {v6, v4}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const/4 v4, 0x4

    .line 476
    aget v4, v0, v4

    const/4 v7, 0x0

    invoke-static {v2, v4, v7}, Lorg/vekendian/nexus/modules/NexusHost;->permissionButton(Landroid/content/Context;IZ)Landroid/widget/Button;

    move-result-object v4

    .line 477
    invoke-static {v2}, Lorg/vekendian/nexus/modules/NexusHost;->footerParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v7

    invoke-virtual {v4, v7}, Landroid/widget/Button;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 478
    new-instance v7, Lorg/vekendian/nexus/modules/NexusHost$4;

    invoke-direct {v7, v3, v2, v10, v11}, Lorg/vekendian/nexus/modules/NexusHost$4;-><init>([Ljava/lang/String;Landroid/content/Context;[Landroid/widget/Button;[Landroid/widget/Button;)V

    invoke-virtual {v4, v7}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 486
    invoke-virtual {v1, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 487
    invoke-virtual {v1, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 488
    invoke-virtual {v14, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 490
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v4, 0x0

    .line 491
    invoke-virtual {v1, v4}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 492
    invoke-static {v2, v5}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v5

    invoke-virtual {v1, v4, v5, v4, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    const/4 v5, 0x5

    .line 493
    aget v5, v0, v5

    invoke-static {v2, v5, v4}, Lorg/vekendian/nexus/modules/NexusHost;->permissionButton(Landroid/content/Context;IZ)Landroid/widget/Button;

    move-result-object v5

    .line 494
    invoke-static {v2}, Lorg/vekendian/nexus/modules/NexusHost;->footerParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v4

    invoke-virtual {v5, v4}, Landroid/widget/Button;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 495
    new-instance v4, Lorg/vekendian/nexus/modules/NexusHost$5;

    invoke-direct {v4, v2, v0}, Lorg/vekendian/nexus/modules/NexusHost$5;-><init>(Landroid/content/Context;[I)V

    invoke-virtual {v5, v4}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const/4 v4, 0x7

    .line 501
    aget v4, v0, v4

    const/4 v6, 0x0

    invoke-static {v2, v4, v6}, Lorg/vekendian/nexus/modules/NexusHost;->permissionButton(Landroid/content/Context;IZ)Landroid/widget/Button;

    move-result-object v4

    .line 502
    invoke-static {v2}, Lorg/vekendian/nexus/modules/NexusHost;->footerParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v6

    invoke-virtual {v4, v6}, Landroid/widget/Button;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 503
    new-instance v6, Lorg/vekendian/nexus/modules/NexusHost$6;

    move-object/from16 v7, v20

    invoke-direct {v6, v7}, Lorg/vekendian/nexus/modules/NexusHost$6;-><init>([Landroid/app/AlertDialog;)V

    invoke-virtual {v4, v6}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 510
    invoke-virtual {v1, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 511
    invoke-virtual {v1, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 512
    invoke-virtual {v14, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 516
    new-instance v1, Landroid/widget/ScrollView;

    invoke-direct {v1, v2}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 517
    invoke-virtual {v1, v14}, Landroid/widget/ScrollView;->addView(Landroid/view/View;)V

    .line 518
    new-instance v4, Landroid/app/AlertDialog$Builder;

    invoke-direct {v4, v2}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    const/4 v5, 0x0

    aget v0, v0, v5

    .line 519
    invoke-virtual {v4, v0}, Landroid/app/AlertDialog$Builder;->setTitle(I)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 520
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const/4 v1, 0x1

    .line 521
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setCancelable(Z)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 522
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v0

    aput-object v0, v7, v5

    .line 523
    invoke-static {v2, v3, v10, v11}, Lorg/vekendian/nexus/modules/NexusHost;->syncPermissionButtons(Landroid/content/Context;[Ljava/lang/String;[Landroid/widget/Button;[Landroid/widget/Button;)V

    aget-object v0, v7, v5

    .line 524
    invoke-static {v2, v0}, Lorg/vekendian/nexus/modules/NexusHost;->showDialog(Landroid/content/Context;Landroid/app/AlertDialog;)V
    :try_end_21a
    .catchall {:try_start_1b .. :try_end_21a} :catchall_21b

    goto :goto_234

    :catchall_21b
    move-exception v0

    .line 526
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "permissions dialog failed: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_234
    :goto_234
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

    const-string v1, "android.intent.category.OPENABLE"

    .line 124
    invoke-virtual {v0, v1}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "*/*"

    .line 125
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "android.intent.extra.MIME_TYPES"

    .line 126
    sget-object v2, Lorg/vekendian/nexus/modules/NexusHost;->PICK_MIME:[Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "org.vekendian.nexus.ModulePicker"

    .line 127
    invoke-virtual {v0, p0, v1}, Landroid/content/Intent;->setClassName(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    .line 128
    invoke-virtual {p0, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_23
    .catchall {:try_start_3 .. :try_end_23} :catchall_24

    goto :goto_3d

    :catchall_24
    move-exception p0

    .line 130
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "picker failed: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :goto_3d
    return-void
.end method

.method private static populateRow(Landroid/content/Context;Landroid/view/View;)V
    .registers 7

    .line 1896
    instance-of v0, p1, Landroid/view/ViewGroup;

    if-nez v0, :cond_5

    return-void

    .line 1899
    :cond_5
    move-object v0, p1

    check-cast v0, Landroid/view/ViewGroup;

    .line 1900
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v1

    const/4 v2, 0x2

    if-ge v1, v2, :cond_10

    return-void

    :cond_10
    const/4 v1, 0x0

    .line 1903
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    const/4 v3, 0x1

    .line 1904
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    .line 1905
    instance-of v3, v2, Landroid/widget/TextView;

    if-eqz v3, :cond_88

    instance-of v3, v0, Landroid/widget/TextView;

    if-nez v3, :cond_23

    goto :goto_88

    .line 1908
    :cond_23
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    if-gtz p1, :cond_2a

    return-void

    .line 1914
    :cond_2a
    :try_start_2a
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-virtual {v3, p1}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    move-result-object v3
    :try_end_32
    .catchall {:try_start_2a .. :try_end_32} :catchall_88

    .line 1918
    move-object v4, v2

    check-cast v4, Landroid/widget/TextView;

    invoke-virtual {v4}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    .line 1919
    invoke-static {p0, v3, p1, v4}, Lorg/vekendian/nexus/modules/NexusHost;->settingsValueFor(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 1920
    move-object v3, v0

    check-cast v3, Landroid/widget/TextView;

    if-nez p1, :cond_48

    const-string p1, ""

    :cond_48
    invoke-virtual {v3, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 1925
    :try_start_4b
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->wrapUiMode(Landroid/content/Context;)Landroid/content/Context;

    move-result-object p1

    const-string v3, "nexus_text"

    const/4 v4, -0x1

    .line 1926
    invoke-static {p1, v3, v4}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v3

    .line 1927
    move-object v4, v2

    check-cast v4, Landroid/widget/TextView;

    invoke-virtual {v4, v3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 1928
    check-cast v0, Landroid/widget/TextView;

    const-string v3, "nexus_text2"

    const v4, -0x575750

    .line 1929
    invoke-static {p1, v3, v4}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result p1

    .line 1928
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 1930
    check-cast v2, Landroid/widget/TextView;

    .line 1931
    invoke-virtual {v2}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    move-result-object p1

    if-eqz p1, :cond_88

    .line 1932
    array-length v0, p1

    if-lez v0, :cond_88

    aget-object p1, p1, v1

    if-eqz p1, :cond_88

    .line 1933
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    .line 1935
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->accentColor(Landroid/content/Context;)I

    move-result p0

    .line 1934
    invoke-static {p0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p0

    .line 1933
    invoke-virtual {p1, p0}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V
    :try_end_88
    .catchall {:try_start_4b .. :try_end_88} :catchall_88

    :catchall_88
    :cond_88
    :goto_88
    return-void
.end method

.method public static populateSettingsValues(Landroid/view/View;)V
    .registers 8

    if-nez p0, :cond_3

    return-void

    .line 1845
    :cond_3
    :try_start_3
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->applyAccentToTree(Landroid/view/View;)V

    .line 1846
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "config_list"

    const-string v2, "id"

    .line 1847
    invoke-static {v0, v1, v2}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_17

    move-object p0, v2

    goto :goto_1b

    .line 1848
    :cond_17
    invoke-virtual {p0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    .line 1849
    :goto_1b
    instance-of v1, p0, Landroid/widget/ListView;

    if-nez v1, :cond_20

    return-void

    .line 1852
    :cond_20
    check-cast p0, Landroid/widget/ListView;

    invoke-virtual {p0}, Landroid/widget/ListView;->getAdapter()Landroid/widget/ListAdapter;

    move-result-object p0

    if-nez p0, :cond_29

    return-void

    .line 1857
    :cond_29
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1
    :try_end_2d
    .catchall {:try_start_3 .. :try_end_2d} :catchall_6f

    :goto_2d
    if-eqz v1, :cond_3c

    if-nez v2, :cond_3c

    :try_start_31
    const-string v3, "a"

    .line 1860
    invoke-virtual {v1, v3}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2
    :try_end_37
    .catch Ljava/lang/NoSuchFieldException; {:try_start_31 .. :try_end_37} :catch_37
    .catchall {:try_start_31 .. :try_end_37} :catchall_6f

    .line 1858
    :catch_37
    :try_start_37
    invoke-virtual {v1}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    move-result-object v1

    goto :goto_2d

    :cond_3c
    if-nez v2, :cond_3f

    return-void

    :cond_3f
    const/4 v1, 0x1

    .line 1867
    invoke-virtual {v2, v1}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    .line 1868
    invoke-virtual {v2, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    .line 1869
    instance-of v1, p0, [Landroid/view/View;

    if-nez v1, :cond_4c

    return-void

    .line 1872
    :cond_4c
    check-cast p0, [Landroid/view/View;

    array-length v1, p0

    const/4 v2, 0x0

    :goto_50
    if-ge v2, v1, :cond_88

    aget-object v3, p0, v2

    .line 1878
    invoke-static {v3}, Lorg/vekendian/nexus/modules/NexusHost;->applyAccentToTree(Landroid/view/View;)V

    .line 1884
    instance-of v4, v3, Landroid/view/ViewGroup;

    if-eqz v4, :cond_69

    .line 1885
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->wrapUiMode(Landroid/content/Context;)Landroid/content/Context;

    move-result-object v4

    const-string v5, "nexus_surface"

    const/4 v6, -0x1

    invoke-static {v4, v5, v6}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v4

    invoke-virtual {v3, v4}, Landroid/view/View;->setBackgroundColor(I)V

    .line 1888
    :cond_69
    invoke-static {v0, v3}, Lorg/vekendian/nexus/modules/NexusHost;->populateRow(Landroid/content/Context;Landroid/view/View;)V
    :try_end_6c
    .catchall {:try_start_37 .. :try_end_6c} :catchall_6f

    add-int/lit8 v2, v2, 0x1

    goto :goto_50

    :catchall_6f
    move-exception p0

    .line 1891
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "populateSettingsValues failed: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_88
    return-void
.end method

.method private static postRun(Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;Ljava/lang/String;I)Ljava/lang/String;
    .registers 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 4399
    new-instance v0, Ljava/net/URL;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "http://"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;->url:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "/v1/run?timeout_ms="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 4401
    invoke-virtual {v0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v0

    check-cast v0, Ljava/net/HttpURLConnection;

    const/16 v1, 0x1388

    .line 4402
    invoke-virtual {v0, v1}, Ljava/net/HttpURLConnection;->setConnectTimeout(I)V

    add-int/lit16 p2, p2, 0x2710

    .line 4403
    invoke-virtual {v0, p2}, Ljava/net/HttpURLConnection;->setReadTimeout(I)V

    const-string p2, "POST"

    .line 4404
    invoke-virtual {v0, p2}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 4405
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Bearer "

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;->token:Ljava/lang/String;

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string v1, "Authorization"

    invoke-virtual {v0, v1, p2}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    const-string p2, "Content-Type"

    const-string v1, "text/plain; charset=utf-8"

    .line 4406
    invoke-virtual {v0, p2, v1}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    const/4 p2, 0x1

    .line 4407
    invoke-virtual {v0, p2}, Ljava/net/HttpURLConnection;->setDoOutput(Z)V

    .line 4408
    invoke-virtual {v0}, Ljava/net/HttpURLConnection;->getOutputStream()Ljava/io/OutputStream;

    move-result-object p2

    const-string v1, "UTF-8"

    .line 4409
    invoke-virtual {p1, v1}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/io/OutputStream;->write([B)V

    .line 4410
    invoke-virtual {p2}, Ljava/io/OutputStream;->close()V

    .line 4411
    invoke-virtual {v0}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result p1

    const/16 p2, 0x190

    if-lt p1, p2, :cond_75

    .line 4412
    invoke-virtual {v0}, Ljava/net/HttpURLConnection;->getErrorStream()Ljava/io/InputStream;

    move-result-object p2

    goto :goto_79

    .line 4413
    :cond_75
    invoke-virtual {v0}, Ljava/net/HttpURLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object p2

    .line 4414
    :goto_79
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    if-eqz p2, :cond_97

    .line 4416
    new-instance v3, Ljava/io/BufferedReader;

    new-instance v4, Ljava/io/InputStreamReader;

    invoke-direct {v4, p2, v1}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    invoke-direct {v3, v4}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 4419
    :goto_8a
    invoke-virtual {v3}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_94

    .line 4420
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_8a

    .line 4422
    :cond_94
    invoke-virtual {v3}, Ljava/io/BufferedReader;->close()V

    .line 4424
    :cond_97
    invoke-virtual {v0}, Ljava/net/HttpURLConnection;->disconnect()V

    const/16 p2, 0xc8

    if-ne p1, p2, :cond_b7

    .line 4428
    new-instance p0, Lorg/json/JSONObject;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string p1, "result"

    .line 4429
    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    if-nez p0, :cond_b2

    const-string p0, ""

    goto :goto_b6

    .line 4430
    :cond_b2
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    :goto_b6
    return-object p0

    .line 4426
    :cond_b7
    new-instance p2, Ljava/io/IOException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "worker "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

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

    .line 300
    :try_start_0
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->get()Lorg/vekendian/nexus/modules/WatchHost;

    move-result-object v0

    invoke-virtual {v0}, Lorg/vekendian/nexus/modules/WatchHost;->stopAll()V
    :try_end_7
    .catchall {:try_start_0 .. :try_end_7} :catchall_8

    goto :goto_9

    :catchall_8
    nop

    .line 304
    :goto_9
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    if-nez v0, :cond_e

    return-void

    .line 308
    :cond_e
    :try_start_e
    invoke-interface {v0}, Lorg/vekendian/nexus/api/NexusExecutor;->stopAll()V
    :try_end_11
    .catchall {:try_start_e .. :try_end_11} :catchall_12

    goto :goto_2b

    :catchall_12
    move-exception v0

    .line 310
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "stopAll failed: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :goto_2b
    return-void
.end method

.method public static powerOn()V
    .registers 3

    .line 274
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->retintFloatFrameNow()V

    .line 275
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    if-nez v0, :cond_8

    return-void

    .line 279
    :cond_8
    :try_start_8
    invoke-interface {v0}, Lorg/vekendian/nexus/api/NexusExecutor;->runAll()V
    :try_end_b
    .catchall {:try_start_8 .. :try_end_b} :catchall_c

    goto :goto_25

    :catchall_c
    move-exception v0

    .line 281
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "runAll failed: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :goto_25
    return-void
.end method

.method private static powerState()Z
    .registers 3

    const/4 v0, 0x0

    :try_start_1
    const-string v1, "android.ext.r"

    .line 3682
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const-string v2, "nexusPower"

    .line 3681
    invoke-static {v1, v2}, Lorg/vekendian/nexus/modules/NexusHost;->findField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v1

    if-nez v1, :cond_10

    return v0

    :cond_10
    const/4 v2, 0x1

    .line 3686
    invoke-virtual {v1, v2}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    const/4 v2, 0x0

    .line 3687
    invoke-virtual {v1, v2}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result v0
    :try_end_19
    .catchall {:try_start_1 .. :try_end_19} :catchall_19

    :catchall_19
    return v0
.end method

.method private static declared-synchronized prefFile(Landroid/content/Context;)Ljava/util/Map;
    .registers 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    const-class v0, Lorg/vekendian/nexus/modules/NexusHost;

    monitor-enter v0

    .line 2107
    :try_start_3
    sget-object v1, Lorg/vekendian/nexus/modules/NexusHost;->prefFileCache:Ljava/util/Map;

    if-eqz v1, :cond_b

    .line 2108
    sget-object p0, Lorg/vekendian/nexus/modules/NexusHost;->prefFileCache:Ljava/util/Map;
    :try_end_9
    .catchall {:try_start_3 .. :try_end_9} :catchall_5a

    monitor-exit v0

    return-object p0

    .line 2110
    :cond_b
    :try_start_b
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V
    :try_end_10
    .catchall {:try_start_b .. :try_end_10} :catchall_5a

    .line 2113
    :try_start_10
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->accentContext(Landroid/content/Context;)Landroid/content/Context;

    move-result-object p0

    if-eqz p0, :cond_56

    .line 2115
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->prefStateFile(Landroid/content/Context;)Ljava/io/File;

    move-result-object p0

    .line 2116
    invoke-virtual {p0}, Ljava/io/File;->isFile()Z

    move-result v2

    if-eqz v2, :cond_56

    .line 2117
    new-instance v2, Ljava/io/BufferedReader;

    new-instance v3, Ljava/io/FileReader;

    invoke-direct {v3, p0}, Ljava/io/FileReader;-><init>(Ljava/io/File;)V

    invoke-direct {v2, v3}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 2120
    :catchall_2a
    :cond_2a
    :goto_2a
    invoke-virtual {v2}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object p0

    if-eqz p0, :cond_53

    const/16 v3, 0x3d

    .line 2121
    invoke-virtual {p0, v3}, Ljava/lang/String;->indexOf(I)I

    move-result v3
    :try_end_36
    .catchall {:try_start_10 .. :try_end_36} :catchall_56

    if-lez v3, :cond_2a

    const/4 v4, 0x0

    .line 2124
    :try_start_39
    invoke-virtual {p0, v4, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v4

    add-int/lit8 v3, v3, 0x1

    .line 2126
    invoke-virtual {p0, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p0

    .line 2125
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object p0

    .line 2124
    invoke-interface {v1, v4, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_52
    .catchall {:try_start_39 .. :try_end_52} :catchall_2a

    goto :goto_2a

    .line 2131
    :cond_53
    :try_start_53
    invoke-virtual {v2}, Ljava/io/BufferedReader;->close()V
    :try_end_56
    .catchall {:try_start_53 .. :try_end_56} :catchall_56

    .line 2137
    :catchall_56
    :cond_56
    :try_start_56
    sput-object v1, Lorg/vekendian/nexus/modules/NexusHost;->prefFileCache:Ljava/util/Map;
    :try_end_58
    .catchall {:try_start_56 .. :try_end_58} :catchall_5a

    .line 2138
    monitor-exit v0

    return-object v1

    :catchall_5a
    move-exception p0

    monitor-exit v0

    throw p0
.end method

.method private static prefStateFile(Landroid/content/Context;)Ljava/io/File;
    .registers 3

    .line 2102
    new-instance v0, Ljava/io/File;

    invoke-virtual {p0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object p0

    const-string v1, "nexus_ui_state.txt"

    invoke-direct {v0, p0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    return-object v0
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

    .line 4434
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const-string v1, "local r=gg.getRangesList() local o={} for i=1,#r do o[#o+1]=r[i].start..\':\'..r[i].end end return table.concat(o,\',\')"

    .line 4435
    invoke-static {p0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->scriptLuaString(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    if-eqz p0, :cond_4d

    const-string v1, ","

    .line 4440
    invoke-virtual {p0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p0

    array-length v1, p0

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_16
    if-ge v3, v1, :cond_4d

    aget-object v4, p0, v3

    .line 4441
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v4

    const-string v5, ":"

    invoke-virtual {v4, v5}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v4

    .line 4442
    array-length v5, v4

    const/4 v6, 0x2

    if-ne v5, v6, :cond_4a

    .line 4443
    aget-object v5, v4, v2

    const-wide/16 v7, -0x1

    invoke-static {v5, v7, v8}, Lorg/vekendian/nexus/modules/NexusHost;->parseLongOr(Ljava/lang/String;J)J

    move-result-wide v9

    const/4 v5, 0x1

    .line 4444
    aget-object v4, v4, v5

    invoke-static {v4, v7, v8}, Lorg/vekendian/nexus/modules/NexusHost;->parseLongOr(Ljava/lang/String;J)J

    move-result-wide v7

    const-wide/16 v11, 0x0

    cmp-long v4, v9, v11

    if-ltz v4, :cond_4a

    cmp-long v4, v7, v9

    if-lez v4, :cond_4a

    new-array v4, v6, [J

    aput-wide v9, v4, v2

    aput-wide v7, v4, v5

    .line 4446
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

    .line 961
    :try_start_1
    sget-object v1, Lorg/vekendian/nexus/modules/NexusHost;->app:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v1

    invoke-virtual {v1, p0}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    move-result-object p0
    :try_end_b
    .catchall {:try_start_1 .. :try_end_b} :catchall_2b

    if-nez p0, :cond_15

    :try_start_d
    const-string v0, "the picked file cannot be opened"
    :try_end_f
    .catchall {:try_start_d .. :try_end_f} :catchall_29

    if-eqz p0, :cond_14

    .line 974
    :try_start_11
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_14
    .catchall {:try_start_11 .. :try_end_14} :catchall_14

    :catchall_14
    :cond_14
    return-object v0

    .line 965
    :cond_15
    :try_start_15
    invoke-virtual {p0}, Ljava/io/InputStream;->read()I

    move-result v1

    if-gez v1, :cond_23

    const-string v0, "the picked file is empty"
    :try_end_1d
    .catchall {:try_start_15 .. :try_end_1d} :catchall_29

    if-eqz p0, :cond_22

    .line 974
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

    .line 970
    :goto_2f
    :try_start_2f
    invoke-static {v0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0
    :try_end_33
    .catchall {:try_start_2f .. :try_end_33} :catchall_39

    if-eqz p0, :cond_38

    .line 974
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

    .line 979
    :catchall_3f
    :cond_3f
    throw v0
.end method

.method private static readBooleanField(Ljava/lang/Object;Ljava/lang/String;)Z
    .registers 6

    .line 2041
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    :goto_4
    const/4 v1, 0x0

    if-eqz v0, :cond_1a

    .line 2044
    :try_start_7
    invoke-virtual {v0, p1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    const/4 v3, 0x1

    .line 2045
    invoke-virtual {v2, v3}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    .line 2046
    invoke-virtual {v2, p0}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result p0
    :try_end_13
    .catch Ljava/lang/NoSuchFieldException; {:try_start_7 .. :try_end_13} :catch_15
    .catchall {:try_start_7 .. :try_end_13} :catchall_14

    return p0

    :catchall_14
    return v1

    .line 2042
    :catch_15
    invoke-virtual {v0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    move-result-object v0

    goto :goto_4

    :cond_1a
    return v1
.end method

.method private static readIntField(Ljava/lang/Object;Ljava/lang/String;)I
    .registers 6

    .line 2026
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    :goto_4
    const/4 v1, 0x0

    if-eqz v0, :cond_1a

    .line 2029
    :try_start_7
    invoke-virtual {v0, p1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    const/4 v3, 0x1

    .line 2030
    invoke-virtual {v2, v3}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    .line 2031
    invoke-virtual {v2, p0}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result p0
    :try_end_13
    .catch Ljava/lang/NoSuchFieldException; {:try_start_7 .. :try_end_13} :catch_15
    .catchall {:try_start_7 .. :try_end_13} :catchall_14

    return p0

    :catchall_14
    return v1

    .line 2027
    :catch_15
    invoke-virtual {v0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    move-result-object v0

    goto :goto_4

    :cond_1a
    return v1
.end method

.method private static readIntField(Ljava/lang/Object;Ljava/lang/String;I)I
    .registers 4

    .line 4619
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-static {v0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->findField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object p1

    if-nez p1, :cond_b

    return p2

    :cond_b
    const/4 v0, 0x1

    .line 4624
    :try_start_c
    invoke-virtual {p1, v0}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    .line 4625
    invoke-virtual {p1, p0}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result p0
    :try_end_13
    .catchall {:try_start_c .. :try_end_13} :catchall_14

    return p0

    :catchall_14
    return p2
.end method

.method private static readPrefInt(Landroid/content/Context;Ljava/lang/String;I)I
    .registers 6

    .line 2143
    :try_start_0
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->prefFile(Landroid/content/Context;)Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_11

    .line 2145
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result p0

    return p0

    .line 2147
    :cond_11
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->accentContext(Landroid/content/Context;)Landroid/content/Context;

    move-result-object p0

    if-nez p0, :cond_18

    return p2

    :cond_18
    const-string v0, "nexus_ui"

    const/4 v1, 0x0

    .line 2151
    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 2153
    invoke-interface {v0, p1}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_2a

    .line 2154
    invoke-interface {v0, p1, p2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result p0

    return p0

    .line 2156
    :cond_2a
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 2157
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "_preferences"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 2156
    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    .line 2158
    invoke-interface {p0, p1}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_4d

    invoke-interface {p0, p1, p2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result p2
    :try_end_4d
    .catchall {:try_start_0 .. :try_end_4d} :catchall_4d

    :catchall_4d
    :cond_4d
    return p2
.end method

.method public static refreshPowerCardAccent(Landroid/app/Activity;)V
    .registers 3

    if-eqz p0, :cond_3b

    .line 3700
    :try_start_2
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    if-nez v0, :cond_9

    goto :goto_3b

    .line 3703
    :cond_9
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p0

    invoke-virtual {p0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p0

    const-string v0, "nexus_power_card"

    .line 3704
    invoke-static {p0, v0}, Lorg/vekendian/nexus/modules/NexusHost;->findByName(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object v0

    .line 3705
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->powerState()Z

    move-result v1

    invoke-static {v0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->applyPowerCardAccent(Landroid/view/View;Z)V

    .line 3706
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->applyAccentToTree(Landroid/view/View;)V
    :try_end_21
    .catchall {:try_start_2 .. :try_end_21} :catchall_22

    goto :goto_3b

    :catchall_22
    move-exception p0

    .line 3708
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "refreshPowerCardAccent failed: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_3b
    :goto_3b
    return-void
.end method

.method private static refreshWorkersSummary()V
    .registers 5

    .line 4153
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->searchRootView:Landroid/view/View;

    .line 4154
    sget-object v1, Lorg/vekendian/nexus/modules/NexusHost;->searchWorkersView:Landroid/widget/TextView;

    if-eqz v0, :cond_20

    if-nez v1, :cond_9

    goto :goto_20

    .line 4158
    :cond_9
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    .line 4159
    new-instance v3, Ljava/lang/Thread;

    new-instance v4, Lorg/vekendian/nexus/modules/NexusHost$28;

    invoke-direct {v4, v2, v0, v1}, Lorg/vekendian/nexus/modules/NexusHost$28;-><init>(Landroid/content/Context;Landroid/view/View;Landroid/widget/TextView;)V

    const-string v0, "NexusFleet:discover"

    invoke-direct {v3, v4, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    const/4 v0, 0x1

    .line 4179
    invoke-virtual {v3, v0}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 4180
    invoke-virtual {v3}, Ljava/lang/Thread;->start()V

    :cond_20
    :goto_20
    return-void
.end method

.method private static removeModule(Lorg/vekendian/nexus/api/ModuleInfo;)V
    .registers 3

    .line 1320
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    if-eqz v0, :cond_4e

    if-nez p0, :cond_7

    goto :goto_4e

    .line 1324
    :cond_7
    :try_start_7
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "remove "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " -> "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v1, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object p0

    invoke-interface {v1, p0}, Lorg/vekendian/nexus/api/NexusExecutor;->remove(Ljava/lang/String;)Z

    move-result p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V
    :try_end_31
    .catchall {:try_start_7 .. :try_end_31} :catchall_32

    goto :goto_4b

    :catchall_32
    move-exception p0

    .line 1326
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "remove failed: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    .line 1328
    :goto_4b
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->rerender()V

    :cond_4e
    :goto_4e
    return-void
.end method

.method public static render(Landroid/app/Activity;IIIIIIIIIIIIIIII)V
    .registers 20

    move-object v0, p0

    if-nez v0, :cond_4

    return-void

    .line 213
    :cond_4
    sput-object v0, Lorg/vekendian/nexus/modules/NexusHost;->activity:Landroid/app/Activity;

    const/16 v1, 0x10

    new-array v1, v1, [I

    const/4 v2, 0x0

    aput p1, v1, v2

    const/4 v2, 0x1

    aput p2, v1, v2

    const/4 v2, 0x2

    aput p3, v1, v2

    const/4 v2, 0x3

    aput p4, v1, v2

    const/4 v2, 0x4

    aput p5, v1, v2

    const/4 v2, 0x5

    aput p6, v1, v2

    const/4 v2, 0x6

    aput p7, v1, v2

    const/4 v2, 0x7

    aput p8, v1, v2

    const/16 v2, 0x8

    aput p9, v1, v2

    const/16 v2, 0x9

    aput p10, v1, v2

    const/16 v2, 0xa

    aput p11, v1, v2

    const/16 v2, 0xb

    aput p12, v1, v2

    const/16 v2, 0xc

    aput p13, v1, v2

    const/16 v2, 0xd

    aput p14, v1, v2

    const/16 v2, 0xe

    aput p15, v1, v2

    const/16 v2, 0xf

    aput p16, v1, v2

    .line 214
    sput-object v1, Lorg/vekendian/nexus/modules/NexusHost;->ids:[I

    .line 218
    invoke-static {p0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->draw(Landroid/app/Activity;[I)V

    return-void
.end method

.method private static repaintFloatTexts(Landroid/view/View;Landroid/content/Context;)V
    .registers 3

    .line 2816
    :try_start_0
    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->paletteRemap(Landroid/content/Context;)Ljava/util/Map;

    move-result-object p1

    const/4 v0, 0x0

    invoke-static {p0, p1, v0}, Lorg/vekendian/nexus/modules/NexusHost;->repaintFloatTextsNode(Landroid/view/View;Ljava/util/Map;I)V
    :try_end_8
    .catchall {:try_start_0 .. :try_end_8} :catchall_9

    goto :goto_22

    :catchall_9
    move-exception p0

    .line 2818
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "repaintFloatTexts failed: "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :goto_22
    return-void
.end method

.method private static repaintFloatTextsNode(Landroid/view/View;Ljava/util/Map;I)V
    .registers 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;I)V"
        }
    .end annotation

    if-eqz p0, :cond_67

    const/16 v0, 0xc

    if-le p2, v0, :cond_7

    goto :goto_67

    .line 2833
    :cond_7
    instance-of v0, p0, Landroid/widget/TextView;

    if-eqz v0, :cond_4e

    .line 2834
    move-object v0, p0

    check-cast v0, Landroid/widget/TextView;

    .line 2835
    invoke-virtual {v0}, Landroid/widget/TextView;->getCurrentTextColor()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    .line 2834
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    if-eqz v1, :cond_25

    .line 2837
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 2839
    :cond_25
    instance-of v0, p0, Landroid/widget/EditText;

    if-eqz v0, :cond_4e

    .line 2841
    :try_start_29
    move-object v0, p0

    check-cast v0, Landroid/widget/EditText;

    .line 2842
    invoke-virtual {v0}, Landroid/widget/EditText;->getHintTextColors()Landroid/content/res/ColorStateList;

    move-result-object v0

    if-eqz v0, :cond_4e

    .line 2845
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    .line 2844
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_4e

    .line 2847
    move-object v1, p0

    check-cast v1, Landroid/widget/EditText;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {v1, v0}, Landroid/widget/EditText;->setHintTextColor(I)V
    :try_end_4c
    .catchall {:try_start_29 .. :try_end_4c} :catchall_4d

    goto :goto_4e

    :catchall_4d
    nop

    .line 2854
    :cond_4e
    :goto_4e
    instance-of v0, p0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_67

    .line 2855
    check-cast p0, Landroid/view/ViewGroup;

    const/4 v0, 0x0

    .line 2856
    :goto_55
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v1

    if-ge v0, v1, :cond_67

    .line 2857
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    add-int/lit8 v2, p2, 0x1

    invoke-static {v1, p1, v2}, Lorg/vekendian/nexus/modules/NexusHost;->repaintFloatTextsNode(Landroid/view/View;Ljava/util/Map;I)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_55

    :cond_67
    :goto_67
    return-void
.end method

.method static rerender()V
    .registers 3

    .line 1338
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->activity:Landroid/app/Activity;

    .line 1339
    sget-object v1, Lorg/vekendian/nexus/modules/NexusHost;->ids:[I

    if-eqz v0, :cond_11

    if-nez v1, :cond_9

    goto :goto_11

    .line 1343
    :cond_9
    new-instance v2, Lorg/vekendian/nexus/modules/NexusHost$12;

    invoke-direct {v2, v0, v1}, Lorg/vekendian/nexus/modules/NexusHost$12;-><init>(Landroid/app/Activity;[I)V

    invoke-virtual {v0, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    :cond_11
    :goto_11
    return-void
.end method

.method static resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I
    .registers 4

    .line 716
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    .line 717
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    .line 716
    invoke-virtual {v0, p1, p2, p0}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result p0
    :try_end_c
    .catchall {:try_start_0 .. :try_end_c} :catchall_d

    return p0

    :catchall_d
    const/4 p0, 0x0

    return p0
.end method

.method private static retintFloatFrameNow()V
    .registers 7

    :try_start_0
    const-string v0, "android.ext.MainService"

    .line 229
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const-string v1, "instance"

    .line 230
    invoke-static {v0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->findField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v1

    if-nez v1, :cond_f

    return-void

    :cond_f
    const/4 v2, 0x1

    .line 234
    invoke-virtual {v1, v2}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    const/4 v3, 0x0

    .line 235
    invoke-virtual {v1, v3}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_1b

    return-void

    :cond_1b
    const-string v3, "j"

    .line 239
    invoke-static {v0, v3}, Lorg/vekendian/nexus/modules/NexusHost;->findField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v3

    if-nez v3, :cond_24

    return-void

    .line 243
    :cond_24
    invoke-virtual {v3, v2}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    .line 244
    invoke-virtual {v3, v1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    .line 245
    instance-of v4, v3, Landroid/view/View;

    if-nez v4, :cond_35

    const-string v0, "retintFloatFrameNow: no HotPoint view yet"

    .line 246
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    return-void

    .line 249
    :cond_35
    move-object v4, v3

    check-cast v4, Landroid/view/View;

    const-string v5, "hot_point_icon"

    invoke-static {v4, v5}, Lorg/vekendian/nexus/modules/NexusHost;->findByName(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object v4

    .line 250
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "retintFloatFrameNow: icon="

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz v4, :cond_4c

    const/4 v6, 0x1

    goto :goto_4d

    :cond_4c
    const/4 v6, 0x0

    :goto_4d
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v6, " mode="

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    check-cast v3, Landroid/view/View;

    .line 251
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-static {v3}, Lorg/vekendian/nexus/modules/NexusHost;->accentMode(Landroid/content/Context;)I

    move-result v3

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 250
    invoke-static {v3}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    .line 252
    invoke-static {v4}, Lorg/vekendian/nexus/modules/NexusHost;->tintFloatFrame(Landroid/view/View;)V

    const-string v3, "m"

    .line 258
    invoke-static {v0, v3}, Lorg/vekendian/nexus/modules/NexusHost;->findField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    if-eqz v0, :cond_a4

    .line 260
    invoke-virtual {v0, v2}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    .line 261
    invoke-virtual {v0, v1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 262
    instance-of v1, v0, Landroid/view/View;

    if-eqz v1, :cond_a4

    .line 263
    move-object v1, v0

    check-cast v1, Landroid/view/View;

    invoke-static {v1}, Lorg/vekendian/nexus/modules/NexusHost;->tintFloatChrome(Landroid/view/View;)V

    .line 264
    check-cast v0, Landroid/view/View;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->populateSettingsValues(Landroid/view/View;)V
    :try_end_8a
    .catchall {:try_start_0 .. :try_end_8a} :catchall_8b

    goto :goto_a4

    :catchall_8b
    move-exception v0

    .line 268
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "retintFloatFrameNow failed: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_a4
    :goto_a4
    return-void
.end method

.method public static rowHighlightColor(Landroid/content/Context;)I
    .registers 2

    const/16 v0, 0x29

    .line 2303
    invoke-static {p0, v0}, Lorg/vekendian/nexus/modules/NexusHost;->accentWithAlpha(Landroid/content/Context;I)I

    move-result p0

    return p0
.end method

.method public static rowSelectedColor(Landroid/content/Context;)I
    .registers 2

    const/16 v0, 0x61

    .line 2299
    invoke-static {p0, v0}, Lorg/vekendian/nexus/modules/NexusHost;->accentWithAlpha(Landroid/content/Context;I)I

    move-result p0

    return p0
.end method

.method private static runParallelSearch(Ljava/lang/Object;)V
    .registers 29

    .line 4253
    sget-object v1, Lorg/vekendian/nexus/modules/NexusHost;->app:Landroid/content/Context;

    if-nez v1, :cond_5

    return-void

    .line 4258
    :cond_5
    new-instance v2, Ljava/util/TreeSet;

    invoke-direct {v2}, Ljava/util/TreeSet;-><init>()V

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/4 v5, 0x0

    .line 4262
    :try_start_d
    sget-object v6, Lorg/vekendian/nexus/modules/NexusHost;->searchRootView:Landroid/view/View;

    if-nez v6, :cond_2d

    .line 4264
    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v6

    const-string v7, "k"

    new-array v8, v5, [Ljava/lang/Class;

    invoke-virtual {v6, v7, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    new-array v7, v5, [Ljava/lang/Object;

    move-object/from16 v8, p0

    invoke-virtual {v6, v8, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    .line 4265
    instance-of v7, v6, Landroid/view/View;

    if-eqz v7, :cond_2c

    check-cast v6, Landroid/view/View;

    goto :goto_2d

    :cond_2c
    const/4 v6, 0x0

    :cond_2d
    :goto_2d
    if-nez v6, :cond_30

    return-void

    :cond_30
    const-string v7, "number"

    .line 4270
    invoke-static {v6, v7}, Lorg/vekendian/nexus/modules/NexusHost;->editText(Landroid/view/View;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-string v8, "type"

    .line 4271
    invoke-static {v6, v8}, Lorg/vekendian/nexus/modules/NexusHost;->spinnerSelected(Landroid/view/View;Ljava/lang/String;)I

    move-result v15

    const-string v8, "sign_spinner"

    .line 4272
    invoke-static {v6, v8}, Lorg/vekendian/nexus/modules/NexusHost;->spinnerSelected(Landroid/view/View;Ljava/lang/String;)I

    move-result v19

    const-string v8, "mode_hacking"

    .line 4273
    invoke-static {v6, v8}, Lorg/vekendian/nexus/modules/NexusHost;->checkBoxChecked(Landroid/view/View;Ljava/lang/String;)Z

    move-result v20

    const-string v8, "limit"

    .line 4274
    invoke-static {v6, v8}, Lorg/vekendian/nexus/modules/NexusHost;->editText(Landroid/view/View;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-wide/16 v8, 0x0

    invoke-static {v6, v8, v9}, Lorg/vekendian/nexus/modules/NexusHost;->parseLongOr(Ljava/lang/String;J)J

    move-result-wide v21

    .line 4275
    invoke-virtual {v7}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6
    :try_end_5c
    .catchall {:try_start_d .. :try_end_5c} :catchall_136

    const-string v10, "No workers attached"

    const-string v11, "nexus_str_search_no_workers"

    if-nez v6, :cond_6a

    .line 4276
    :try_start_62
    invoke-static {v1, v11, v10}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0, v3}, Lorg/vekendian/nexus/modules/NexusToast;->show(Landroid/content/Context;Ljava/lang/String;I)V

    return-void

    .line 4281
    :cond_6a
    invoke-static {v1}, Lorg/vekendian/nexus/modules/NexusHost;->attachedWorkers(Landroid/content/Context;)Ljava/util/List;

    move-result-object v6

    .line 4282
    invoke-static {v6}, Lorg/vekendian/nexus/modules/NexusHost;->cacheFleet(Ljava/util/List;)V

    .line 4283
    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v23
    :try_end_75
    .catchall {:try_start_62 .. :try_end_75} :catchall_136

    .line 4284
    :try_start_75
    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v12

    if-eqz v12, :cond_83

    .line 4285
    invoke-static {v1, v11, v10}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0, v3}, Lorg/vekendian/nexus/modules/NexusToast;->show(Landroid/content/Context;Ljava/lang/String;I)V

    return-void

    :cond_83
    const-string v10, "return gg.getRanges()"

    .line 4290
    invoke-static {v1, v10}, Lorg/vekendian/nexus/modules/NexusHost;->scriptLuaLong(Landroid/content/Context;Ljava/lang/String;)J

    move-result-wide v24

    .line 4291
    invoke-static {v1}, Lorg/vekendian/nexus/modules/NexusHost;->primaryIntervals(Landroid/content/Context;)Ljava/util/List;

    move-result-object v10

    .line 4292
    invoke-interface {v10}, Ljava/util/List;->isEmpty()Z

    move-result v11

    if-eqz v11, :cond_a6

    .line 4293
    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    new-array v11, v3, [J

    aput-wide v8, v11, v5

    const-wide v8, 0x7fffffffffffL

    aput-wide v8, v11, v4

    .line 4294
    invoke-interface {v10, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4296
    :cond_a6
    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v8

    invoke-static {v10, v8}, Lorg/vekendian/nexus/modules/NexusHost;->shardIntervals(Ljava/util/List;I)Ljava/util/List;

    move-result-object v14

    .line 4299
    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v8

    const/16 v9, 0x8

    invoke-static {v8, v9}, Ljava/lang/Math;->min(II)I

    move-result v8

    .line 4298
    invoke-static {v8}, Ljava/util/concurrent/Executors;->newFixedThreadPool(I)Ljava/util/concurrent/ExecutorService;

    move-result-object v13

    .line 4300
    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    const/4 v11, 0x0

    .line 4302
    :goto_c2
    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v8

    if-ge v11, v8, :cond_101

    .line 4303
    invoke-interface {v6, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    move-object v9, v8

    check-cast v9, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;

    .line 4304
    invoke-interface {v14, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    move-object v10, v8

    check-cast v10, Ljava/util/List;

    .line 4311
    new-instance v8, Lorg/vekendian/nexus/modules/NexusHost$30;

    move-object/from16 p0, v8

    move-object/from16 v8, p0

    move/from16 v26, v11

    move-object v11, v7

    move-object v0, v12

    move v12, v15

    move-object v3, v13

    move/from16 v13, v20

    move-object/from16 v27, v14

    move/from16 v14, v19

    move v4, v15

    move-wide/from16 v15, v21

    move-wide/from16 v17, v24

    invoke-direct/range {v8 .. v18}, Lorg/vekendian/nexus/modules/NexusHost$30;-><init>(Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;Ljava/util/List;Ljava/lang/String;IZIJJ)V

    invoke-interface {v3, v8}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    move-result-object v8

    invoke-interface {v0, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v11, v26, 0x1

    move-object v12, v0

    move-object v13, v3

    move v15, v4

    move-object/from16 v14, v27

    const/4 v3, 0x2

    const/4 v4, 0x1

    goto :goto_c2

    :cond_101
    move-object v0, v12

    move-object v3, v13

    move v4, v15

    .line 4319
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0
    :try_end_108
    .catchall {:try_start_75 .. :try_end_108} :catchall_133

    const/4 v6, 0x0

    :catchall_109
    :goto_109
    :try_start_109
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_121

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/util/concurrent/Future;
    :try_end_115
    .catchall {:try_start_109 .. :try_end_115} :catchall_131

    .line 4321
    :try_start_115
    invoke-interface {v7}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/util/Collection;

    invoke-virtual {v2, v7}, Ljava/util/TreeSet;->addAll(Ljava/util/Collection;)Z
    :try_end_11e
    .catchall {:try_start_115 .. :try_end_11e} :catchall_109

    add-int/lit8 v6, v6, 0x1

    goto :goto_109

    .line 4327
    :cond_121
    :try_start_121
    invoke-interface {v3}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    .line 4328
    invoke-virtual {v2}, Ljava/util/TreeSet;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_12d

    .line 4329
    invoke-static {v1, v2, v4}, Lorg/vekendian/nexus/modules/NexusHost;->loadHitsIntoPrimary(Landroid/content/Context;Ljava/util/TreeSet;I)V
    :try_end_12d
    .catchall {:try_start_121 .. :try_end_12d} :catchall_131

    :cond_12d
    move/from16 v3, v23

    const/4 v0, 0x0

    goto :goto_154

    :catchall_131
    move-exception v0

    goto :goto_13a

    :catchall_133
    move-exception v0

    const/4 v6, 0x0

    goto :goto_13a

    :catchall_136
    move-exception v0

    const/4 v6, 0x0

    const/16 v23, 0x0

    .line 4332
    :goto_13a
    invoke-static {v0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    .line 4333
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "parallel search failed: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    move/from16 v3, v23

    :goto_154
    if-eqz v0, :cond_159

    const/4 v4, 0x1

    const/4 v5, 0x2

    goto :goto_17c

    :cond_159
    const/4 v0, 0x3

    new-array v0, v0, [Ljava/lang/Object;

    .line 4340
    invoke-virtual {v2}, Ljava/util/TreeSet;->size()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    aput-object v2, v0, v5

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/4 v4, 0x1

    aput-object v2, v0, v4

    .line 4341
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/4 v5, 0x2

    aput-object v2, v0, v5

    const-string v2, "nexus_str_search_parallel_done"

    const-string v7, "%1$d hits \u00b7 %2$d/%3$d workers"

    .line 4339
    invoke-static {v1, v2, v7, v0}, Lorg/vekendian/nexus/modules/NexusHost;->formatted(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    :goto_17c
    if-ne v6, v3, :cond_180

    const/4 v3, 0x1

    goto :goto_181

    :cond_180
    const/4 v3, 0x2

    .line 4343
    :goto_181
    invoke-static {v1, v0, v3}, Lorg/vekendian/nexus/modules/NexusToast;->show(Landroid/content/Context;Ljava/lang/String;I)V

    .line 4345
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->switchToSearchTab()V

    return-void
.end method

.method private static runWorkerSlices(Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;Ljava/util/List;Ljava/lang/String;IZIJJ)Ljava/util/TreeSet;
    .registers 29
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

    const-string v0, ","

    .line 4351
    new-instance v2, Ljava/util/TreeSet;

    invoke-direct {v2}, Ljava/util/TreeSet;-><init>()V

    .line 4353
    :try_start_9
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "gg.clearResults()\ngg.setRanges("

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-wide/from16 v4, p8

    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v4, ")\n"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 4355
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "return true"

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const/16 v4, 0x7530

    invoke-static {v1, v3, v4}, Lorg/vekendian/nexus/modules/NexusHost;->postRun(Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;Ljava/lang/String;I)Ljava/lang/String;
    :try_end_37
    .catchall {:try_start_9 .. :try_end_37} :catchall_127

    .line 4362
    :try_start_37
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_3b
    :goto_3b
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_126

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, [J

    .line 4363
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "local ok,err=gg.searchNumber("

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4364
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

    .line 4368
    invoke-static {v1, v5, v6}, Lorg/vekendian/nexus/modules/NexusHost;->postRun(Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_3b

    const-string v6, "ERR"

    .line 4369
    invoke-virtual {v5}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v6, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_a9

    goto :goto_3b

    :cond_a9
    const-wide/16 v13, 0x0

    .line 4372
    invoke-static {v5, v13, v14}, Lorg/vekendian/nexus/modules/NexusHost;->parseLongOr(Ljava/lang/String;J)J

    move-result-wide v5

    move-wide v10, v13

    :goto_b0
    cmp-long v12, v10, v5

    if-gez v12, :cond_ff

    .line 4374
    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    const-string v15, "local r=gg.getResults(1000,"

    invoke-virtual {v12, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v15, ")\nlocal o={}\nfor i=1,#r do o[#o+1]=r[i].address end\nreturn table.concat(o,\',\')"

    invoke-virtual {v12, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v12

    .line 4378
    invoke-static {v1, v12, v4}, Lorg/vekendian/nexus/modules/NexusHost;->postRun(Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v12

    if-nez v12, :cond_d1

    goto :goto_ff

    .line 4382
    :cond_d1
    invoke-virtual {v12, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v12

    array-length v15, v12

    const/4 v4, 0x0

    :goto_d7
    if-ge v4, v15, :cond_f5

    aget-object v13, v12, v4

    move-wide/from16 v17, v5

    const-wide/16 v5, -0x1

    .line 4383
    invoke-static {v13, v5, v6}, Lorg/vekendian/nexus/modules/NexusHost;->parseLongOr(Ljava/lang/String;J)J

    move-result-wide v5

    const-wide/16 v13, 0x0

    cmp-long v16, v5, v13

    if-ltz v16, :cond_f0

    .line 4385
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    invoke-virtual {v2, v5}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z
    :try_end_f0
    .catchall {:try_start_37 .. :try_end_f0} :catchall_103

    :cond_f0
    add-int/lit8 v4, v4, 0x1

    move-wide/from16 v5, v17

    goto :goto_d7

    :cond_f5
    move-wide/from16 v17, v5

    const-wide/16 v4, 0x3e8

    add-long/2addr v10, v4

    move-wide/from16 v5, v17

    const/16 v4, 0x7530

    goto :goto_b0

    :cond_ff
    :goto_ff
    const/16 v4, 0x7530

    goto/16 :goto_3b

    :catchall_103
    move-exception v0

    .line 4391
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "worker "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, v1, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;->pkg:Ljava/lang/String;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " failed: "

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_126
    return-object v2

    :catchall_127
    move-exception v0

    .line 4359
    new-instance v1, Ljava/io/IOException;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method private static scriptLuaLong(Landroid/content/Context;Ljava/lang/String;)J
    .registers 4

    .line 4540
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

    :try_start_1
    const-string v0, "android.ext.Script"

    .line 4529
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const-string v1, "lua"

    const/4 v2, 0x1

    new-array v3, v2, [Ljava/lang/Class;

    const-class v4, Ljava/lang/String;

    const/4 v5, 0x0

    aput-object v4, v3, v5

    .line 4530
    invoke-virtual {v0, v1, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    new-array v1, v2, [Ljava/lang/Object;

    aput-object p1, v1, v5

    .line 4531
    invoke-virtual {v0, p0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_22

    const-string p0, ""

    goto :goto_26

    .line 4532
    :cond_22
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0
    :try_end_26
    .catchall {:try_start_1 .. :try_end_26} :catchall_27

    :goto_26
    return-object p0

    :catchall_27
    move-exception p1

    .line 4534
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "scriptLua failed: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p1}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    return-object p0
.end method

.method private static settingsValueFor(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;
    .registers 10

    const-string v0, "nexus_row_permissions"

    .line 1944
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    const-string v0, ""

    if-eqz p1, :cond_b

    return-object v0

    :cond_b
    :try_start_b
    const-string p1, "android.ext.Config"

    .line 1948
    invoke-static {p1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p1

    const-string v1, "b"

    const/4 v2, 0x1

    new-array v3, v2, [Ljava/lang/Class;

    .line 1949
    sget-object v4, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/4 v5, 0x0

    aput-object v4, v3, v5

    invoke-virtual {p1, v1, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p1

    new-array v1, v2, [Ljava/lang/Object;

    .line 1950
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    aput-object p2, v1, v5

    const/4 p2, 0x0

    invoke-virtual {p1, p2, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_2f

    return-object v0

    :cond_2f
    const-string v1, "g"

    .line 1954
    invoke-static {p1, v1}, Lorg/vekendian/nexus/modules/NexusHost;->readBooleanField(Ljava/lang/Object;Ljava/lang/String;)Z

    move-result v1
    :try_end_35
    .catchall {:try_start_b .. :try_end_35} :catchall_e1

    .line 1957
    :try_start_35
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    const-string v3, "a"

    new-array v4, v5, [Ljava/lang/Class;

    invoke-virtual {v2, v3, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    new-array v3, v5, [Ljava/lang/Object;

    invoke-virtual {v2, p1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_53

    .line 1959
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, p3}, Lorg/vekendian/nexus/modules/NexusHost;->stripLabelPrefix(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2
    :try_end_51
    .catchall {:try_start_35 .. :try_end_51} :catchall_52

    goto :goto_53

    :catchall_52
    nop

    :cond_53
    :goto_53
    const-string p3, "1"

    const-string v2, "0"

    if-eqz p2, :cond_5f

    .line 1964
    :try_start_59
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_72

    :cond_5f
    const-string p2, "d"

    .line 1965
    invoke-static {p1, p2}, Lorg/vekendian/nexus/modules/NexusHost;->readIntField(Ljava/lang/Object;Ljava/lang/String;)I

    move-result p1

    if-eqz v1, :cond_6d

    if-eqz p1, :cond_6b

    move-object p2, p3

    goto :goto_72

    :cond_6b
    move-object p2, v2

    goto :goto_72

    .line 1968
    :cond_6d
    invoke-static {p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object p1

    move-object p2, p1

    :cond_72
    :goto_72
    if-eqz v1, :cond_c1

    .line 1971
    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p1

    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {p1, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p1

    .line 1972
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1
    :try_end_82
    .catchall {:try_start_59 .. :try_end_82} :catchall_e1

    const-string v2, "Off"

    const-string v3, "nexus_str_off"

    if-nez v1, :cond_bc

    :try_start_88
    const-string v1, "false"

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_91

    goto :goto_bc

    .line 1975
    :cond_91
    invoke-virtual {p3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p3
    :try_end_95
    .catchall {:try_start_88 .. :try_end_95} :catchall_e1

    const-string v1, "On"

    const-string v4, "nexus_str_on"

    if-nez p3, :cond_b7

    :try_start_9b
    const-string p3, "true"

    invoke-virtual {p3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p3
    :try_end_a1
    .catchall {:try_start_9b .. :try_end_a1} :catchall_e1

    if-eqz p3, :cond_a4

    goto :goto_b7

    .line 1980
    :cond_a4
    :try_start_a4
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p3

    if-eqz p3, :cond_ab

    move-object v3, v4

    .line 1981
    :cond_ab
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p1

    if-eqz p1, :cond_b2

    move-object v2, v1

    .line 1979
    :cond_b2
    invoke-static {p0, v3, v2}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0
    :try_end_b6
    .catch Ljava/lang/NumberFormatException; {:try_start_a4 .. :try_end_b6} :catch_c1
    .catchall {:try_start_a4 .. :try_end_b6} :catchall_e1

    return-object p0

    .line 1976
    :cond_b7
    :goto_b7
    :try_start_b7
    invoke-static {p0, v4, v1}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 1973
    :cond_bc
    :goto_bc
    invoke-static {p0, v3, v2}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 1985
    :catch_c1
    :cond_c1
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result p0

    const/16 p1, 0x30

    if-le p0, p1, :cond_e0

    .line 1986
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    const/16 p1, 0x2f

    invoke-virtual {p2, v5, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\u2026"

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2
    :try_end_e0
    .catchall {:try_start_b7 .. :try_end_e0} :catchall_e1

    :cond_e0
    return-object p2

    :catchall_e1
    return-object v0
.end method

.method private static shade(IF)I
    .registers 6

    .line 3671
    invoke-static {p0}, Landroid/graphics/Color;->alpha(I)I

    move-result v0

    .line 3672
    invoke-static {p0}, Landroid/graphics/Color;->red(I)I

    move-result v1

    int-to-float v1, v1

    mul-float v1, v1, p1

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    const/16 v2, 0xff

    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    move-result v1

    .line 3673
    invoke-static {p0}, Landroid/graphics/Color;->green(I)I

    move-result v3

    int-to-float v3, v3

    mul-float v3, v3, p1

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result v3

    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    move-result v3

    .line 3674
    invoke-static {p0}, Landroid/graphics/Color;->blue(I)I

    move-result p0

    int-to-float p0, p0

    mul-float p0, p0, p1

    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    move-result p0

    invoke-static {v2, p0}, Ljava/lang/Math;->min(II)I

    move-result p0

    .line 3675
    invoke-static {v0, v1, v3, p0}, Landroid/graphics/Color;->argb(IIII)I

    move-result p0

    return p0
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

    .line 4456
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_9
    if-ge v3, v0, :cond_16

    .line 4458
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_9

    :cond_16
    if-gtz v0, :cond_19

    return-object v1

    .line 4464
    :cond_19
    invoke-interface/range {p0 .. p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    const-wide/16 v6, 0x0

    :goto_1f
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    const/4 v9, 0x1

    if-eqz v8, :cond_33

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, [J

    .line 4465
    aget-wide v9, v8, v9

    aget-wide v11, v8, v2

    sub-long/2addr v9, v11

    add-long/2addr v6, v9

    goto :goto_1f

    :cond_33
    int-to-long v10, v0

    add-long/2addr v6, v10

    const-wide/16 v12, 0x1

    sub-long/2addr v6, v12

    .line 4467
    div-long/2addr v6, v10

    const-wide/16 v10, 0x1000

    .line 4471
    invoke-interface/range {p0 .. p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    const/4 v8, 0x0

    const-wide/16 v12, 0x0

    :goto_42
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_9a

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, [J

    .line 4472
    aget-wide v15, v14, v2

    .line 4473
    :goto_50
    aget-wide v17, v14, v9

    cmp-long v19, v15, v17

    if-gez v19, :cond_90

    if-ge v8, v0, :cond_90

    sub-long v4, v6, v12

    move-object/from16 p0, v3

    sub-long v2, v17, v15

    .line 4475
    invoke-static {v4, v5, v10, v11}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v4

    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v2

    add-long v4, v15, v2

    .line 4477
    invoke-interface {v1, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v17

    move-object/from16 v10, v17

    check-cast v10, Ljava/util/List;

    const/4 v11, 0x2

    new-array v11, v11, [J

    const/16 v17, 0x0

    aput-wide v15, v11, v17

    aput-wide v4, v11, v9

    invoke-interface {v10, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-long/2addr v12, v2

    cmp-long v2, v12, v6

    if-ltz v2, :cond_89

    add-int/lit8 v2, v0, -0x1

    if-ge v8, v2, :cond_89

    add-int/lit8 v8, v8, 0x1

    const-wide/16 v12, 0x0

    :cond_89
    move-object/from16 v3, p0

    move-wide v15, v4

    const/4 v2, 0x0

    const-wide/16 v10, 0x1000

    goto :goto_50

    :cond_90
    move-object/from16 p0, v3

    const/16 v17, 0x0

    move-object/from16 v3, p0

    const/4 v2, 0x0

    const-wide/16 v10, 0x1000

    goto :goto_42

    :cond_9a
    return-object v1
.end method

.method public static showAccentPicker(Landroid/content/Context;)V
    .registers 6

    if-nez p0, :cond_3

    return-void

    :cond_3
    const/4 v0, 0x2

    :try_start_4
    new-array v0, v0, [Ljava/lang/CharSequence;

    const/4 v1, 0x0

    const-string v2, "nexus_str_accent_nexus"

    const-string v3, "Nexus orange"

    .line 3941
    invoke-static {p0, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    const/4 v1, 0x1

    const-string v2, "nexus_str_theme_follow"

    const-string v3, "Follow system"

    .line 3942
    invoke-static {p0, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    .line 3943
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->accentMode(Landroid/content/Context;)I

    move-result v1

    .line 3944
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->dialogBuilder(Landroid/content/Context;)Landroid/app/AlertDialog$Builder;

    move-result-object v2

    if-nez v2, :cond_27

    return-void

    :cond_27
    const-string v3, "nexus_str_accent"

    const-string v4, "Accent colour"

    .line 3948
    invoke-static {p0, v3, v4}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v3

    new-instance v4, Lorg/vekendian/nexus/modules/NexusHost$25;

    invoke-direct {v4, p0}, Lorg/vekendian/nexus/modules/NexusHost$25;-><init>(Landroid/content/Context;)V

    .line 3949
    invoke-virtual {v3, v0, v1, v4}, Landroid/app/AlertDialog$Builder;->setSingleChoiceItems([Ljava/lang/CharSequence;ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const/high16 v1, 0x1040000

    const/4 v3, 0x0

    .line 3985
    invoke-virtual {v0, v1, v3}, Landroid/app/AlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 3986
    invoke-virtual {v2}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v0

    .line 3987
    instance-of v1, p0, Landroid/app/Activity;

    if-eqz v1, :cond_4d

    .line 3988
    check-cast p0, Landroid/app/Activity;

    goto :goto_51

    :cond_4d
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->dialogContext()Landroid/content/Context;

    move-result-object p0

    .line 3987
    :goto_51
    invoke-static {p0, v0}, Lorg/vekendian/nexus/modules/NexusHost;->showDialog(Landroid/content/Context;Landroid/app/AlertDialog;)V
    :try_end_54
    .catchall {:try_start_4 .. :try_end_54} :catchall_55

    goto :goto_6e

    :catchall_55
    move-exception p0

    .line 3990
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "showAccentPicker failed: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :goto_6e
    return-void
.end method

.method private static showDialog(Landroid/content/Context;Landroid/app/AlertDialog;)V
    .registers 10

    if-eqz p0, :cond_ae

    if-nez p1, :cond_6

    goto/16 :goto_ae

    .line 666
    :cond_6
    invoke-virtual {p1}, Landroid/app/AlertDialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    const-string v1, "drawable"

    if-eqz v0, :cond_44

    const-string v2, "nexus_bg_dialog"

    .line 668
    invoke-static {p0, v2, v1}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v2

    if-eqz v2, :cond_19

    .line 670
    invoke-virtual {v0, v2}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    .line 673
    :cond_19
    :try_start_19
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1a

    if-lt v2, v3, :cond_25

    const/16 v2, 0x7f6

    .line 674
    invoke-virtual {v0, v2}, Landroid/view/Window;->setType(I)V

    goto :goto_44

    :cond_25
    const/16 v2, 0x7d2

    .line 676
    invoke-virtual {v0, v2}, Landroid/view/Window;->setType(I)V
    :try_end_2a
    .catchall {:try_start_19 .. :try_end_2a} :catchall_2b

    goto :goto_44

    :catchall_2b
    move-exception v0

    .line 679
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "dialog overlay type failed: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    .line 683
    :cond_44
    :goto_44
    :try_start_44
    invoke-virtual {p1}, Landroid/app/AlertDialog;->show()V
    :try_end_47
    .catchall {:try_start_44 .. :try_end_47} :catchall_95

    .line 688
    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->clampDialogHeight(Landroid/app/Dialog;)V

    const/4 v0, -0x1

    .line 689
    invoke-virtual {p1, v0}, Landroid/app/AlertDialog;->getButton(I)Landroid/widget/Button;

    move-result-object v0

    const/4 v2, -0x2

    .line 690
    invoke-virtual {p1, v2}, Landroid/app/AlertDialog;->getButton(I)Landroid/widget/Button;

    move-result-object v2

    const/4 v3, -0x3

    .line 691
    invoke-virtual {p1, v3}, Landroid/app/AlertDialog;->getButton(I)Landroid/widget/Button;

    move-result-object p1

    const/16 v3, 0xc

    .line 692
    invoke-static {p0, v3}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v3

    const v4, -0xe5e5e4

    const-string v5, "nexus_on_orange"

    const/4 v6, 0x0

    if-eqz v0, :cond_7c

    const-string v7, "nexus_bg_primary"

    .line 694
    invoke-static {p0, v7, v1}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    if-eqz v1, :cond_72

    .line 696
    invoke-virtual {v0, v1}, Landroid/widget/Button;->setBackgroundResource(I)V

    .line 698
    :cond_72
    invoke-static {p0, v5, v4}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setTextColor(I)V

    .line 699
    invoke-virtual {v0, v3, v6, v3, v6}, Landroid/widget/Button;->setPadding(IIII)V

    :cond_7c
    if-eqz v2, :cond_88

    .line 705
    invoke-static {p0, v5, v4}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v0

    invoke-virtual {v2, v0}, Landroid/widget/Button;->setTextColor(I)V

    .line 706
    invoke-virtual {v2, v3, v6, v3, v6}, Landroid/widget/Button;->setPadding(IIII)V

    :cond_88
    if-eqz p1, :cond_94

    .line 709
    invoke-static {p0, v5, v4}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result p0

    invoke-virtual {p1, p0}, Landroid/widget/Button;->setTextColor(I)V

    .line 710
    invoke-virtual {p1, v3, v6, v3, v6}, Landroid/widget/Button;->setPadding(IIII)V

    :cond_94
    return-void

    :catchall_95
    move-exception p0

    .line 685
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "dialog show failed: "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_ae
    :goto_ae
    return-void
.end method

.method private static showModuleDetail(Lorg/vekendian/nexus/api/ModuleInfo;)V
    .registers 18

    move-object/from16 v0, p0

    .line 1451
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->dialogContext()Landroid/content/Context;

    move-result-object v8

    if-eqz v8, :cond_353

    if-nez v0, :cond_c

    goto/16 :goto_353

    :cond_c
    const/4 v9, 0x1

    :try_start_d
    new-array v10, v9, [Landroid/app/AlertDialog;

    .line 1457
    new-instance v11, Landroid/widget/LinearLayout;

    invoke-direct {v11, v8}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 1458
    invoke-virtual {v11, v9}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v1, 0x14

    .line 1459
    invoke-static {v8, v1}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v2

    const/16 v3, 0x8

    invoke-static {v8, v3}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v3

    invoke-static {v8, v1}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v1

    const/4 v12, 0x4

    invoke-static {v8, v12}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v4

    invoke-virtual {v11, v2, v3, v1, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 1461
    invoke-virtual/range {p0 .. p0}, Lorg/vekendian/nexus/api/ModuleInfo;->type()Lorg/vekendian/nexus/api/ModuleInfo$Type;

    move-result-object v1

    sget-object v2, Lorg/vekendian/nexus/api/ModuleInfo$Type;->JAR:Lorg/vekendian/nexus/api/ModuleInfo$Type;

    const/4 v13, 0x0

    if-eq v1, v2, :cond_43

    .line 1462
    invoke-virtual/range {p0 .. p0}, Lorg/vekendian/nexus/api/ModuleInfo;->type()Lorg/vekendian/nexus/api/ModuleInfo$Type;

    move-result-object v1

    sget-object v2, Lorg/vekendian/nexus/api/ModuleInfo$Type;->DEX:Lorg/vekendian/nexus/api/ModuleInfo$Type;

    if-ne v1, v2, :cond_41

    goto :goto_43

    :cond_41
    const/4 v14, 0x0

    goto :goto_44

    :cond_43
    :goto_43
    const/4 v14, 0x1

    .line 1463
    :goto_44
    sget-object v1, Lorg/vekendian/nexus/modules/NexusHost;->ids:[I

    if-eqz v1, :cond_4e

    .line 1465
    invoke-static {v8, v1, v0}, Lorg/vekendian/nexus/modules/NexusHost;->statusWord(Landroid/content/Context;[ILorg/vekendian/nexus/api/ModuleInfo;)Ljava/lang/String;

    move-result-object v1

    :goto_4c
    move-object v2, v1

    goto :goto_57

    :cond_4e
    const-string v1, "nexus_str_extension_idle"

    const-string v2, "Idle"

    .line 1466
    invoke-static {v8, v1, v2}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto :goto_4c

    :goto_57
    const/16 v3, 0xd

    const-string v4, "nexus_text"

    const/4 v5, -0x1

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v1, v8

    .line 1467
    invoke-static/range {v1 .. v7}, Lorg/vekendian/nexus/modules/NexusHost;->detailLine(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;IZZ)Landroid/widget/TextView;

    move-result-object v1

    invoke-virtual {v11, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 1470
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 1471
    invoke-virtual/range {p0 .. p0}, Lorg/vekendian/nexus/api/ModuleInfo;->type()Lorg/vekendian/nexus/api/ModuleInfo$Type;

    move-result-object v2

    sget-object v3, Lorg/vekendian/nexus/api/ModuleInfo$Type;->JAR:Lorg/vekendian/nexus/api/ModuleInfo$Type;

    if-ne v2, v3, :cond_7c

    const-string v2, "nexus_str_extension_jar"

    const-string v3, "JAR Module"

    .line 1472
    invoke-static {v8, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    goto :goto_95

    .line 1473
    :cond_7c
    invoke-virtual/range {p0 .. p0}, Lorg/vekendian/nexus/api/ModuleInfo;->type()Lorg/vekendian/nexus/api/ModuleInfo$Type;

    move-result-object v2

    sget-object v3, Lorg/vekendian/nexus/api/ModuleInfo$Type;->DEX:Lorg/vekendian/nexus/api/ModuleInfo$Type;

    if-ne v2, v3, :cond_8d

    const-string v2, "nexus_str_extension_dex"

    const-string v3, "DEX Module"

    .line 1474
    invoke-static {v8, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    goto :goto_95

    :cond_8d
    const-string v2, "nexus_str_extension_lua"

    const-string v3, "Lua Module"

    .line 1475
    invoke-static {v8, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 1471
    :goto_95
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1476
    invoke-virtual/range {p0 .. p0}, Lorg/vekendian/nexus/api/ModuleInfo;->version()I

    move-result v2

    if-lez v2, :cond_aa

    const-string v2, " \u00b7 v"

    .line 1477
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p0 .. p0}, Lorg/vekendian/nexus/api/ModuleInfo;->version()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    :cond_aa
    const-string v2, " \u00b7 "

    .line 1479
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    const-string v3, "%.1f KB"

    new-array v4, v9, [Ljava/lang/Object;

    .line 1480
    invoke-virtual/range {p0 .. p0}, Lorg/vekendian/nexus/api/ModuleInfo;->size()J

    move-result-wide v5

    long-to-double v5, v5

    const-wide/high16 v15, 0x4090000000000000L    # 1024.0

    div-double/2addr v5, v15

    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v5

    aput-object v5, v4, v13

    .line 1479
    invoke-static {v2, v3, v4}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1481
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/16 v3, 0xc

    const-string v4, "nexus_text2"

    const v5, -0x575750

    const/4 v6, 0x0

    const/4 v7, 0x1

    move-object v1, v8

    invoke-static/range {v1 .. v7}, Lorg/vekendian/nexus/modules/NexusHost;->detailLine(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;IZZ)Landroid/widget/TextView;

    move-result-object v1

    invoke-virtual {v11, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 1483
    invoke-virtual/range {p0 .. p0}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lorg/vekendian/nexus/modules/NexusHost;->idOfPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/16 v3, 0xc

    const-string v4, "nexus_text2"

    const v5, -0x575750

    const/4 v6, 0x1

    const/4 v7, 0x1

    move-object v1, v8

    invoke-static/range {v1 .. v7}, Lorg/vekendian/nexus/modules/NexusHost;->detailLine(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;IZZ)Landroid/widget/TextView;

    move-result-object v1

    invoke-virtual {v11, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 1485
    invoke-virtual/range {p0 .. p0}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v2

    const/16 v3, 0xb

    const-string v4, "nexus_text2"

    const v5, -0x575750

    const/4 v6, 0x1

    const/4 v7, 0x1

    move-object v1, v8

    invoke-static/range {v1 .. v7}, Lorg/vekendian/nexus/modules/NexusHost;->detailLine(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;IZZ)Landroid/widget/TextView;

    move-result-object v1

    invoke-virtual {v11, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 1487
    invoke-virtual/range {p0 .. p0}, Lorg/vekendian/nexus/api/ModuleInfo;->description()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_130

    invoke-virtual/range {p0 .. p0}, Lorg/vekendian/nexus/api/ModuleInfo;->description()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_130

    .line 1488
    invoke-virtual/range {p0 .. p0}, Lorg/vekendian/nexus/api/ModuleInfo;->description()Ljava/lang/String;

    move-result-object v2

    const/16 v3, 0xd

    const-string v4, "nexus_text"

    const/4 v5, -0x1

    const/4 v6, 0x0

    const/4 v7, 0x1

    move-object v1, v8

    invoke-static/range {v1 .. v7}, Lorg/vekendian/nexus/modules/NexusHost;->detailLine(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;IZZ)Landroid/widget/TextView;

    move-result-object v1

    invoke-virtual {v11, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 1491
    :cond_130
    invoke-virtual/range {p0 .. p0}, Lorg/vekendian/nexus/api/ModuleInfo;->state()I

    move-result v1

    if-ne v1, v12, :cond_151

    invoke-virtual/range {p0 .. p0}, Lorg/vekendian/nexus/api/ModuleInfo;->message()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_151

    .line 1492
    invoke-virtual/range {p0 .. p0}, Lorg/vekendian/nexus/api/ModuleInfo;->message()Ljava/lang/String;

    move-result-object v2

    const/16 v3, 0xc

    const-string v4, "nexus_bad"

    const v5, -0xa3a4

    const/4 v6, 0x1

    const/4 v7, 0x1

    move-object v1, v8

    invoke-static/range {v1 .. v7}, Lorg/vekendian/nexus/modules/NexusHost;->detailLine(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;IZZ)Landroid/widget/TextView;

    move-result-object v1

    invoke-virtual {v11, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 1496
    :cond_151
    invoke-virtual/range {p0 .. p0}, Lorg/vekendian/nexus/api/ModuleInfo;->dependsOn()[Ljava/lang/String;

    move-result-object v1
    :try_end_155
    .catchall {:try_start_d .. :try_end_155} :catchall_33a

    const-string v12, "\n"

    if-eqz v1, :cond_1cc

    .line 1497
    :try_start_159
    array-length v2, v1

    if-lez v2, :cond_1cc

    .line 1498
    new-instance v2, Ljava/util/HashSet;

    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    .line 1499
    sget-object v3, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    if-eqz v3, :cond_18d

    invoke-interface {v3}, Lorg/vekendian/nexus/api/NexusExecutor;->modules()Ljava/util/List;

    move-result-object v3

    if-eqz v3, :cond_18d

    .line 1500
    sget-object v3, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    invoke-interface {v3}, Lorg/vekendian/nexus/api/NexusExecutor;->modules()Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_175
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_18d

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lorg/vekendian/nexus/api/ModuleInfo;

    .line 1501
    invoke-virtual {v4}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lorg/vekendian/nexus/modules/NexusHost;->idOfPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-interface {v2, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    goto :goto_175

    .line 1504
    :cond_18d
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "nexus_str_module_dependencies"

    const-string v5, "Dependencies"

    .line 1505
    invoke-static {v8, v4, v5}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1506
    array-length v4, v1

    const/4 v5, 0x0

    :goto_19c
    if-ge v5, v4, :cond_1b7

    aget-object v6, v1, v5

    .line 1507
    invoke-virtual {v3, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v2, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_1ac

    const-string v7, "\u2713 "

    goto :goto_1ae

    :cond_1ac
    const-string v7, "\u2717 "

    :goto_1ae
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1508
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v5, v5, 0x1

    goto :goto_19c

    .line 1510
    :cond_1b7
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/16 v3, 0xc

    const-string v4, "nexus_text2"

    const v5, -0x575750

    const/4 v6, 0x1

    const/4 v7, 0x0

    move-object v1, v8

    invoke-static/range {v1 .. v7}, Lorg/vekendian/nexus/modules/NexusHost;->detailLine(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;IZZ)Landroid/widget/TextView;

    move-result-object v1

    invoke-virtual {v11, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    :cond_1cc
    if-eqz v14, :cond_21c

    .line 1514
    sget-object v1, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;
    :try_end_1d0
    .catchall {:try_start_159 .. :try_end_1d0} :catchall_33a

    if-eqz v1, :cond_21c

    .line 1516
    :try_start_1d2
    invoke-virtual/range {p0 .. p0}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lorg/vekendian/nexus/modules/NexusHost;->idOfPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v2}, Lorg/vekendian/nexus/api/NexusExecutor;->jarSpec(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_21c

    .line 1517
    array-length v2, v1

    if-lez v2, :cond_21c

    .line 1518
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "nexus_str_module_exports"

    const-string v4, "Exports"

    .line 1519
    invoke-static {v8, v3, v4}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1520
    array-length v3, v1

    const/4 v4, 0x0

    :goto_1f2
    if-ge v4, v3, :cond_207

    aget-object v5, v1, v4

    .line 1521
    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, "\t"

    const-string v7, "  "

    invoke-virtual {v5, v6, v7}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v4, v4, 0x1

    goto :goto_1f2

    .line 1523
    :cond_207
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/16 v3, 0xc

    const-string v4, "nexus_text2"

    const v5, -0x575750

    const/4 v6, 0x1

    const/4 v7, 0x1

    move-object v1, v8

    invoke-static/range {v1 .. v7}, Lorg/vekendian/nexus/modules/NexusHost;->detailLine(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;IZZ)Landroid/widget/TextView;

    move-result-object v1

    invoke-virtual {v11, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V
    :try_end_21c
    .catchall {:try_start_1d2 .. :try_end_21c} :catchall_21c

    .line 1531
    :catchall_21c
    :cond_21c
    :try_start_21c
    invoke-static {v8, v11}, Lorg/vekendian/nexus/modules/NexusHost;->actionRow(Landroid/content/Context;Landroid/widget/LinearLayout;)Landroid/widget/LinearLayout;

    move-result-object v1

    if-nez v14, :cond_254

    .line 1533
    invoke-virtual/range {p0 .. p0}, Lorg/vekendian/nexus/api/ModuleInfo;->state()I

    move-result v2

    if-ne v2, v9, :cond_22a

    const/4 v2, 0x1

    goto :goto_22b

    :cond_22a
    const/4 v2, 0x0

    :goto_22b
    if-eqz v2, :cond_230

    const-string v3, "nexus_str_module_stop"

    goto :goto_232

    :cond_230
    const-string v3, "nexus_str_module_run"

    :goto_232
    if-eqz v2, :cond_237

    const-string v4, "Stop"

    goto :goto_239

    :cond_237
    const-string v4, "Run"

    .line 1534
    :goto_239
    invoke-static {v8, v3, v4}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v8, v3}, Lorg/vekendian/nexus/modules/NexusHost;->detailButton(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/Button;

    move-result-object v3

    .line 1537
    invoke-virtual/range {p0 .. p0}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v4

    .line 1538
    new-instance v5, Lorg/vekendian/nexus/modules/NexusHost$14;

    invoke-direct {v5, v2, v4, v10}, Lorg/vekendian/nexus/modules/NexusHost$14;-><init>(ZLjava/lang/String;[Landroid/app/AlertDialog;)V

    invoke-virtual {v3, v5}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1557
    invoke-static {v8}, Lorg/vekendian/nexus/modules/NexusHost;->footerParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v2

    invoke-virtual {v1, v3, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 1559
    :cond_254
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "nexus_str_extension_autostart"

    const-string v4, "autostart"

    invoke-static {v8, v3, v4}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, ": "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1561
    invoke-virtual/range {p0 .. p0}, Lorg/vekendian/nexus/api/ModuleInfo;->autostart()Z

    move-result v3

    if-eqz v3, :cond_272

    const-string v3, "On"

    goto :goto_274

    :cond_272
    const-string v3, "Off"

    :goto_274
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 1559
    invoke-static {v8, v2}, Lorg/vekendian/nexus/modules/NexusHost;->detailButton(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/Button;

    move-result-object v2

    .line 1562
    new-instance v3, Lorg/vekendian/nexus/modules/NexusHost$15;

    invoke-direct {v3, v0, v10}, Lorg/vekendian/nexus/modules/NexusHost$15;-><init>(Lorg/vekendian/nexus/api/ModuleInfo;[Landroid/app/AlertDialog;)V

    invoke-virtual {v2, v3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1577
    invoke-static {v8}, Lorg/vekendian/nexus/modules/NexusHost;->footerParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 1579
    invoke-static {v8, v11}, Lorg/vekendian/nexus/modules/NexusHost;->actionRow(Landroid/content/Context;Landroid/widget/LinearLayout;)Landroid/widget/LinearLayout;

    move-result-object v1

    const-string v2, "nexus_str_module_copy_id"

    const-string v3, "Copy id"

    .line 1581
    invoke-static {v8, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 1580
    invoke-static {v8, v2}, Lorg/vekendian/nexus/modules/NexusHost;->detailButton(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/Button;

    move-result-object v2

    .line 1582
    new-instance v3, Lorg/vekendian/nexus/modules/NexusHost$16;

    invoke-direct {v3, v8, v0}, Lorg/vekendian/nexus/modules/NexusHost$16;-><init>(Landroid/content/Context;Lorg/vekendian/nexus/api/ModuleInfo;)V

    invoke-virtual {v2, v3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1596
    invoke-static {v8}, Lorg/vekendian/nexus/modules/NexusHost;->footerParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    if-nez v14, :cond_2ca

    const-string v2, "nexus_str_module_view_source"

    const-string v3, "View source"

    .line 1599
    invoke-static {v8, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 1598
    invoke-static {v8, v2}, Lorg/vekendian/nexus/modules/NexusHost;->detailButton(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/Button;

    move-result-object v2

    .line 1600
    new-instance v3, Lorg/vekendian/nexus/modules/NexusHost$17;

    invoke-direct {v3, v8, v0}, Lorg/vekendian/nexus/modules/NexusHost$17;-><init>(Landroid/content/Context;Lorg/vekendian/nexus/api/ModuleInfo;)V

    invoke-virtual {v2, v3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1605
    invoke-static {v8}, Lorg/vekendian/nexus/modules/NexusHost;->footerParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 1608
    :cond_2ca
    invoke-static {v8, v11}, Lorg/vekendian/nexus/modules/NexusHost;->actionRow(Landroid/content/Context;Landroid/widget/LinearLayout;)Landroid/widget/LinearLayout;

    move-result-object v1

    const-string v2, "nexus_str_module_remove"

    const-string v3, "Remove"

    .line 1610
    invoke-static {v8, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 1609
    invoke-static {v8, v2}, Lorg/vekendian/nexus/modules/NexusHost;->detailButton(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/Button;

    move-result-object v2

    .line 1611
    new-instance v3, Lorg/vekendian/nexus/modules/NexusHost$18;

    invoke-direct {v3, v10, v0}, Lorg/vekendian/nexus/modules/NexusHost$18;-><init>([Landroid/app/AlertDialog;Lorg/vekendian/nexus/api/ModuleInfo;)V

    invoke-virtual {v2, v3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1617
    invoke-static {v8}, Lorg/vekendian/nexus/modules/NexusHost;->footerParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    const-string v2, "nexus_str_perm_close"

    const-string v3, "Close"

    .line 1619
    invoke-static {v8, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 1618
    invoke-static {v8, v2}, Lorg/vekendian/nexus/modules/NexusHost;->detailButton(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/Button;

    move-result-object v2

    .line 1620
    new-instance v3, Lorg/vekendian/nexus/modules/NexusHost$19;

    invoke-direct {v3, v10}, Lorg/vekendian/nexus/modules/NexusHost$19;-><init>([Landroid/app/AlertDialog;)V

    invoke-virtual {v2, v3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1625
    invoke-static {v8}, Lorg/vekendian/nexus/modules/NexusHost;->footerParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 1627
    new-instance v1, Landroid/widget/ScrollView;

    invoke-direct {v1, v8}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 1628
    invoke-virtual {v1, v11}, Landroid/widget/ScrollView;->addView(Landroid/view/View;)V

    .line 1629
    new-instance v2, Landroid/app/AlertDialog$Builder;

    invoke-direct {v2, v8}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 1630
    invoke-virtual/range {p0 .. p0}, Lorg/vekendian/nexus/api/ModuleInfo;->name()Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_320

    invoke-virtual/range {p0 .. p0}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->idOfPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_324

    :cond_320
    invoke-virtual/range {p0 .. p0}, Lorg/vekendian/nexus/api/ModuleInfo;->name()Ljava/lang/String;

    move-result-object v0

    :goto_324
    invoke-virtual {v2, v0}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 1631
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 1632
    invoke-virtual {v0, v9}, Landroid/app/AlertDialog$Builder;->setCancelable(Z)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 1633
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v0

    aput-object v0, v10, v13

    .line 1634
    invoke-static {v8, v0}, Lorg/vekendian/nexus/modules/NexusHost;->showDialog(Landroid/content/Context;Landroid/app/AlertDialog;)V
    :try_end_339
    .catchall {:try_start_21c .. :try_end_339} :catchall_33a

    goto :goto_353

    :catchall_33a
    move-exception v0

    .line 1636
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "module detail failed: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_353
    :goto_353
    return-void
.end method

.method private static showModuleSource(Landroid/content/Context;Lorg/vekendian/nexus/api/ModuleInfo;)V
    .registers 7

    const-string v0, ""

    const/4 v1, 0x0

    .line 1651
    :try_start_3
    sget-object v2, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    invoke-virtual {p1}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lorg/vekendian/nexus/modules/NexusHost;->idOfPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-interface {v2, v3}, Lorg/vekendian/nexus/api/NexusExecutor;->luaSource(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_1d

    .line 1652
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

    .line 1657
    :cond_1d
    :goto_1d
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    const/16 v3, 0x7d00

    if-le v2, v3, :cond_3a

    .line 1658
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v1, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\n\u2026 (truncated)"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 1660
    :cond_3a
    new-instance v1, Landroid/widget/TextView;

    invoke-direct {v1, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 1661
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_47

    const-string v0, "-"

    :cond_47
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 v0, 0x41400000    # 12.0f

    .line 1662
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 1663
    sget-object v0, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    const/4 v0, -0x1

    const-string v2, "nexus_text"

    .line 1664
    invoke-static {p0, v2, v0}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v0

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    const/4 v0, 0x1

    .line 1665
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTextIsSelectable(Z)V

    const/16 v0, 0x14

    .line 1666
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

    .line 1667
    new-instance v0, Landroid/widget/ScrollView;

    invoke-direct {v0, p0}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 1668
    invoke-virtual {v0, v1}, Landroid/widget/ScrollView;->addView(Landroid/view/View;)V

    .line 1669
    new-instance v1, Landroid/app/AlertDialog$Builder;

    invoke-direct {v1, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 1670
    invoke-virtual {p1}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->idOfPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    .line 1671
    invoke-virtual {p1, v0}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    const/high16 v0, 0x1040000

    const/4 v1, 0x0

    .line 1672
    invoke-virtual {p1, v0, v1}, Landroid/app/AlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    .line 1673
    invoke-virtual {p1}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object p1

    .line 1674
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->showDialog(Landroid/content/Context;Landroid/app/AlertDialog;)V

    return-void
.end method

.method public static showThemePicker(Landroid/content/Context;)V
    .registers 6

    if-nez p0, :cond_3

    return-void

    :cond_3
    const/4 v0, 0x3

    :try_start_4
    new-array v0, v0, [Ljava/lang/CharSequence;

    const/4 v1, 0x0

    const-string v2, "nexus_str_theme_follow"

    const-string v3, "Follow system"

    .line 3623
    invoke-static {p0, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    const/4 v1, 0x1

    const-string v2, "nexus_str_theme_light"

    const-string v3, "Light"

    .line 3624
    invoke-static {p0, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    const/4 v1, 0x2

    const-string v2, "nexus_str_theme_dark"

    const-string v3, "Dark"

    .line 3625
    invoke-static {p0, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    .line 3626
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->uiModePref(Landroid/content/Context;)I

    move-result v1

    .line 3627
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->dialogBuilder(Landroid/content/Context;)Landroid/app/AlertDialog$Builder;

    move-result-object v2

    if-nez v2, :cond_32

    return-void

    :cond_32
    const-string v3, "nexus_str_theme"

    const-string v4, "Theme"

    .line 3631
    invoke-static {p0, v3, v4}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v3

    new-instance v4, Lorg/vekendian/nexus/modules/NexusHost$23;

    invoke-direct {v4, p0}, Lorg/vekendian/nexus/modules/NexusHost$23;-><init>(Landroid/content/Context;)V

    .line 3632
    invoke-virtual {v3, v0, v1, v4}, Landroid/app/AlertDialog$Builder;->setSingleChoiceItems([Ljava/lang/CharSequence;ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const/high16 v1, 0x1040000

    const/4 v3, 0x0

    .line 3653
    invoke-virtual {v0, v1, v3}, Landroid/app/AlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 3654
    invoke-virtual {v2}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v0

    .line 3655
    instance-of v1, p0, Landroid/app/Activity;

    if-eqz v1, :cond_58

    .line 3656
    check-cast p0, Landroid/app/Activity;

    goto :goto_5c

    :cond_58
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->dialogContext()Landroid/content/Context;

    move-result-object p0

    .line 3655
    :goto_5c
    invoke-static {p0, v0}, Lorg/vekendian/nexus/modules/NexusHost;->showDialog(Landroid/content/Context;Landroid/app/AlertDialog;)V
    :try_end_5f
    .catchall {:try_start_4 .. :try_end_5f} :catchall_60

    goto :goto_79

    :catchall_60
    move-exception p0

    .line 3658
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "showThemePicker failed: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :goto_79
    return-void
.end method

.method private static spinnerSelected(Landroid/view/View;Ljava/lang/String;)I
    .registers 5

    .line 4588
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->findByName(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object p0

    const/4 p1, 0x0

    if-nez p0, :cond_8

    return p1

    .line 4593
    :cond_8
    :try_start_8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    const-string v1, "getSelected"

    new-array v2, p1, [Ljava/lang/Class;

    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    new-array v1, p1, [Ljava/lang/Object;

    .line 4594
    invoke-virtual {v0, p0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    .line 4595
    instance-of v0, p0, Ljava/lang/Number;

    if-eqz v0, :cond_24

    check-cast p0, Ljava/lang/Number;

    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    move-result p1
    :try_end_24
    .catchall {:try_start_8 .. :try_end_24} :catchall_24

    :catchall_24
    :cond_24
    return p1
.end method

.method private static startParallelSearch(Ljava/lang/Object;)V
    .registers 3

    .line 4243
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lorg/vekendian/nexus/modules/NexusHost$29;

    invoke-direct {v1, p0}, Lorg/vekendian/nexus/modules/NexusHost$29;-><init>(Ljava/lang/Object;)V

    const-string p0, "NexusSearch:parallel"

    invoke-direct {v0, v1, p0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    const/4 p0, 0x1

    .line 4248
    invoke-virtual {v0, p0}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 4249
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method static statusColor(Landroid/content/Context;Lorg/vekendian/nexus/api/ModuleInfo;)I
    .registers 6

    .line 1265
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

    .line 1268
    :cond_16
    invoke-virtual {p1}, Lorg/vekendian/nexus/api/ModuleInfo;->state()I

    move-result p1

    const/4 v0, 0x1

    if-eq p1, v0, :cond_3f

    const/4 v0, 0x2

    if-eq p1, v0, :cond_37

    const/4 v0, 0x4

    if-eq p1, v0, :cond_2d

    const p1, -0x575750

    const-string v0, "nexus_text2"

    .line 1276
    invoke-static {p0, v0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result p0

    return p0

    :cond_2d
    const p1, -0xa3a4

    const-string v0, "nexus_bad"

    .line 1272
    invoke-static {p0, v0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result p0

    return p0

    :cond_37
    const/4 p1, -0x1

    const-string v0, "nexus_text"

    .line 1274
    invoke-static {p0, v0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result p0

    return p0

    .line 1270
    :cond_3f
    invoke-static {p0, v3, v2}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result p0

    return p0

    .line 1266
    :cond_44
    :goto_44
    invoke-static {p0, v3, v2}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result p0

    return p0
.end method

.method private static statusWord(Landroid/content/Context;[ILorg/vekendian/nexus/api/ModuleInfo;)Ljava/lang/String;
    .registers 5

    .line 1300
    invoke-virtual {p2}, Lorg/vekendian/nexus/api/ModuleInfo;->type()Lorg/vekendian/nexus/api/ModuleInfo$Type;

    move-result-object v0

    sget-object v1, Lorg/vekendian/nexus/api/ModuleInfo$Type;->JAR:Lorg/vekendian/nexus/api/ModuleInfo$Type;

    if-eq v0, v1, :cond_4e

    invoke-virtual {p2}, Lorg/vekendian/nexus/api/ModuleInfo;->type()Lorg/vekendian/nexus/api/ModuleInfo$Type;

    move-result-object v0

    sget-object v1, Lorg/vekendian/nexus/api/ModuleInfo$Type;->DEX:Lorg/vekendian/nexus/api/ModuleInfo$Type;

    if-ne v0, v1, :cond_11

    goto :goto_4e

    .line 1303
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

    .line 1314
    aget p1, p1, p2

    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_2a
    const-string p1, "nexus_str_extension_error_word"

    const-string p2, "Failed"

    .line 1311
    invoke-static {p0, p1, p2}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_33
    const/16 p2, 0xc

    .line 1309
    aget p1, p1, p2

    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_3c
    const/16 p2, 0xb

    .line 1307
    aget p1, p1, p2

    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_45
    const/16 p2, 0xa

    .line 1305
    aget p1, p1, p2

    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_4e
    :goto_4e
    const/16 p2, 0x8

    .line 1301
    aget p1, p1, p2

    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static stripLabelPrefix(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .registers 4

    .line 2003
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p0

    .line 2004
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p1

    .line 2006
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x0

    if-lez v0, :cond_1e

    invoke-virtual {p0, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1e

    .line 2007
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    invoke-virtual {p0, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p1

    goto :goto_44

    :cond_1e
    const-string v0, ":"

    .line 2008
    invoke-virtual {p1, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_43

    .line 2009
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p1

    .line 2010
    invoke-virtual {p0, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_43

    .line 2011
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    invoke-virtual {p0, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p1

    goto :goto_44

    :cond_43
    const/4 p1, 0x0

    :goto_44
    if-eqz p1, :cond_64

    .line 2016
    :goto_46
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p0

    if-ge v1, p0, :cond_5b

    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    move-result p0

    const-string v0, " :-"

    invoke-virtual {v0, p0}, Ljava/lang/String;->indexOf(I)I

    move-result p0

    if-ltz p0, :cond_5b

    add-int/lit8 v1, v1, 0x1

    goto :goto_46

    .line 2019
    :cond_5b
    invoke-virtual {p1, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_64
    const/16 p1, 0x20

    .line 2021
    invoke-virtual {p0, p1}, Ljava/lang/String;->lastIndexOf(I)I

    move-result p1

    if-ltz p1, :cond_76

    add-int/lit8 p1, p1, 0x1

    .line 2022
    invoke-virtual {p0, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p0

    :cond_76
    return-object p0
.end method

.method private static styleChoice(Landroid/content/Context;Landroid/widget/Button;ZIIII)V
    .registers 14

    .line 868
    invoke-virtual {p1, p2}, Landroid/widget/Button;->setSelected(Z)V

    const/4 v0, 0x1

    .line 869
    invoke-virtual {p1, v0}, Landroid/widget/Button;->setEnabled(Z)V

    .line 870
    invoke-static {p1, p2, p3}, Lorg/vekendian/nexus/modules/NexusHost;->markChosen(Landroid/widget/Button;ZI)V

    .line 871
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->wrapUiMode(Landroid/content/Context;)Landroid/content/Context;

    move-result-object p3

    const-string v1, "nexus_surface_alt"

    const v2, -0xcbcbc6

    .line 872
    invoke-static {p3, v1, v2}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v1

    const-string v2, "nexus_surface_high"

    const v3, -0xd5d5d2

    .line 873
    invoke-static {p3, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v2

    const-string v3, "nexus_divider"

    const v4, -0xd1d1cd

    .line 874
    invoke-static {p3, v3, v4}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result p3

    .line 875
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p0

    iget p0, p0, Landroid/util/DisplayMetrics;->density:F

    .line 876
    new-instance v3, Landroid/graphics/drawable/StateListDrawable;

    invoke-direct {v3}, Landroid/graphics/drawable/StateListDrawable;-><init>()V

    new-array v4, v0, [I

    const v5, 0x10100a7

    const/4 v6, 0x0

    aput v5, v4, v6

    .line 879
    invoke-static {v2, p4, p0}, Lorg/vekendian/nexus/modules/NexusHost;->choicePill(IIF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v2

    .line 878
    invoke-virtual {v3, v4, v2}, Landroid/graphics/drawable/StateListDrawable;->addState([ILandroid/graphics/drawable/Drawable;)V

    new-array v0, v0, [I

    const v2, 0x10100a1

    aput v2, v0, v6

    .line 881
    invoke-static {p4, p4, p0}, Lorg/vekendian/nexus/modules/NexusHost;->choicePill(IIF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object p4

    .line 880
    invoke-virtual {v3, v0, p4}, Landroid/graphics/drawable/StateListDrawable;->addState([ILandroid/graphics/drawable/Drawable;)V

    new-array p4, v6, [I

    .line 883
    invoke-static {v1, p3, p0}, Lorg/vekendian/nexus/modules/NexusHost;->choicePill(IIF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object p0

    .line 882
    invoke-virtual {v3, p4, p0}, Landroid/graphics/drawable/StateListDrawable;->addState([ILandroid/graphics/drawable/Drawable;)V

    .line 884
    invoke-virtual {p1, v3}, Landroid/widget/Button;->setBackground(Landroid/graphics/drawable/Drawable;)V

    const-string p0, "nexus_no_accent_tint"

    .line 885
    invoke-virtual {p1, p0}, Landroid/widget/Button;->setTag(Ljava/lang/Object;)V

    if-eqz p2, :cond_69

    goto :goto_6a

    :cond_69
    move p5, p6

    .line 886
    :goto_6a
    invoke-virtual {p1, p5}, Landroid/widget/Button;->setTextColor(I)V

    return-void
.end method

.method private static sweepHandleFields(Ljava/lang/Object;II)V
    .registers 10

    if-eqz p0, :cond_43

    const/4 v0, 0x1

    if-le p2, v0, :cond_6

    goto :goto_43

    .line 2625
    :cond_6
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    move-result-object v1

    array-length v2, v1

    const/4 v3, 0x0

    :goto_10
    if-ge v3, v2, :cond_43

    aget-object v4, v1, v3

    .line 2626
    invoke-virtual {v4}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v5

    const-string v6, "handle"

    invoke-virtual {v5, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v5

    if-nez v5, :cond_25

    goto :goto_40

    .line 2630
    :cond_25
    :try_start_25
    invoke-virtual {v4, v0}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    .line 2631
    invoke-virtual {v4, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    .line 2632
    instance-of v5, v4, Landroid/graphics/drawable/Drawable;

    if-nez v5, :cond_3d

    instance-of v5, v4, Landroid/widget/ImageView;

    if-eqz v5, :cond_35

    goto :goto_3d

    :cond_35
    if-eqz v4, :cond_40

    add-int/lit8 v5, p2, 0x1

    .line 2636
    invoke-static {v4, p1, v5}, Lorg/vekendian/nexus/modules/NexusHost;->sweepHandleFields(Ljava/lang/Object;II)V

    goto :goto_40

    .line 2634
    :cond_3d
    :goto_3d
    invoke-static {v4, p1}, Lorg/vekendian/nexus/modules/NexusHost;->tintHandleObject(Ljava/lang/Object;I)V
    :try_end_40
    .catchall {:try_start_25 .. :try_end_40} :catchall_40

    :catchall_40
    :cond_40
    :goto_40
    add-int/lit8 v3, v3, 0x1

    goto :goto_10

    :cond_43
    :goto_43
    return-void
.end method

.method private static switchToSearchTab()V
    .registers 7

    :try_start_0
    const-string v0, "android.ext.MainService"

    .line 4516
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const-string v1, "instance"

    .line 4517
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    const/4 v1, 0x0

    .line 4518
    invoke-virtual {v0, v1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_30

    .line 4520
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

    new-array v2, v3, [Ljava/lang/Object;

    .line 4521
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    aput-object v3, v2, v6

    invoke-virtual {v1, v0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_30
    .catchall {:try_start_0 .. :try_end_30} :catchall_30

    :catchall_30
    :cond_30
    return-void
.end method

.method private static syncLaBConfig(I)V
    .registers 6

    :try_start_0
    const-string v0, "a.b"

    .line 3590
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const-string v1, "d"

    .line 3591
    invoke-static {v0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->findField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    if-nez v0, :cond_f

    return-void

    :cond_f
    const/4 v1, 0x1

    .line 3595
    invoke-virtual {v0, v1}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    const/4 v1, 0x0

    .line 3596
    invoke-virtual {v0, v1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    .line 3598
    instance-of v3, v2, Landroid/content/res/Configuration;

    if-eqz v3, :cond_25

    .line 3599
    new-instance v3, Landroid/content/res/Configuration;

    move-object v4, v2

    check-cast v4, Landroid/content/res/Configuration;

    invoke-direct {v3, v4}, Landroid/content/res/Configuration;-><init>(Landroid/content/res/Configuration;)V

    goto :goto_29

    .line 3601
    :cond_25
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->baseLaBConfig()Landroid/content/res/Configuration;

    move-result-object v3

    .line 3603
    :goto_29
    invoke-static {v3, p0}, Lorg/vekendian/nexus/modules/NexusHost;->applyUiModeBits(Landroid/content/res/Configuration;I)V

    .line 3604
    instance-of p0, v2, Landroid/content/res/Configuration;

    if-eqz p0, :cond_36

    invoke-virtual {v3, v2}, Landroid/content/res/Configuration;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_53

    .line 3605
    :cond_36
    invoke-virtual {v0, v1, v3}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_39
    .catchall {:try_start_0 .. :try_end_39} :catchall_3a

    goto :goto_53

    :catchall_3a
    move-exception p0

    .line 3608
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "syncLaBConfig failed: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_53
    :goto_53
    return-void
.end method

.method private static syncPermissionButtons(Landroid/content/Context;[Ljava/lang/String;[Landroid/widget/Button;[Landroid/widget/Button;)V
    .registers 19

    move-object/from16 v0, p1

    const-string v1, "nexus_ic_check"

    const-string v2, "drawable"

    move-object v10, p0

    .line 841
    invoke-static {p0, v1, v2}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    .line 842
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->accentColor(Landroid/content/Context;)I

    move-result v2

    .line 843
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->wrapUiMode(Landroid/content/Context;)Landroid/content/Context;

    move-result-object v3

    const-string v4, "nexus_text"

    const v5, -0xe8e8e6

    invoke-static {v3, v4, v5}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v11

    .line 844
    invoke-static {v2}, Lorg/vekendian/nexus/modules/NexusHost;->onAccentInk(I)I

    move-result v12

    const/4 v3, 0x0

    const/4 v13, 0x0

    .line 845
    :goto_22
    array-length v3, v0

    if-ge v13, v3, :cond_49

    .line 846
    aget-object v3, v0, v13

    invoke-static {v3}, Lorg/vekendian/nexus/modules/LuaBridge;->global(Ljava/lang/String;)Z

    move-result v14

    .line 847
    aget-object v4, p2, v13

    if-eqz v4, :cond_38

    move-object v3, p0

    move v5, v14

    move v6, v1

    move v7, v2

    move v8, v12

    move v9, v11

    .line 848
    invoke-static/range {v3 .. v9}, Lorg/vekendian/nexus/modules/NexusHost;->styleChoice(Landroid/content/Context;Landroid/widget/Button;ZIIII)V

    .line 850
    :cond_38
    aget-object v4, p3, v13

    if-eqz v4, :cond_46

    xor-int/lit8 v5, v14, 0x1

    move-object v3, p0

    move v6, v1

    move v7, v2

    move v8, v12

    move v9, v11

    .line 851
    invoke-static/range {v3 .. v9}, Lorg/vekendian/nexus/modules/NexusHost;->styleChoice(Landroid/content/Context;Landroid/widget/Button;ZIIII)V

    :cond_46
    add-int/lit8 v13, v13, 0x1

    goto :goto_22

    :cond_49
    return-void
.end method

.method private static text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .registers 4

    const-string v0, "string"

    .line 731
    invoke-static {p0, p1, v0}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_9

    return-object p2

    .line 736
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

    .line 4574
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->findByName(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object p0

    .line 4575
    instance-of p1, p0, Landroid/widget/TextView;

    if-eqz p1, :cond_b

    check-cast p0, Landroid/widget/TextView;

    goto :goto_c

    :cond_b
    const/4 p0, 0x0

    :goto_c
    return-object p0
.end method

.method private static themedContext(Landroid/content/Context;)Landroid/content/Context;
    .registers 3

    const-string v0, "NexusDialog"

    const-string v1, "style"

    .line 543
    invoke-static {p0, v0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    if-nez v0, :cond_d

    const v0, 0x1030226

    .line 554
    :cond_d
    new-instance v1, Landroid/view/ContextThemeWrapper;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->wrapUiMode(Landroid/content/Context;)Landroid/content/Context;

    move-result-object p0

    invoke-direct {v1, p0, v0}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    return-object v1
.end method

.method private static tintAllDialogButtons(Landroid/view/View;I)V
    .registers 3

    if-nez p0, :cond_3

    return-void

    .line 2876
    :cond_3
    :try_start_3
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->tintAllDialogButtonsNode(Landroid/view/View;I)V
    :try_end_6
    .catchall {:try_start_3 .. :try_end_6} :catchall_7

    goto :goto_20

    :catchall_7
    move-exception p0

    .line 2879
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "tintAllDialogButtons failed: "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :goto_20
    return-void
.end method

.method private static tintAllDialogButtonsNode(Landroid/view/View;I)V
    .registers 11

    .line 2884
    invoke-virtual {p0}, Landroid/view/View;->getTag()Ljava/lang/Object;

    move-result-object v0

    const-string v1, "nexus_no_accent_tint"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_a1

    .line 2892
    instance-of v0, p0, Landroid/widget/Switch;

    if-eqz v0, :cond_20

    .line 2894
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v0

    .line 2895
    move-object v2, p0

    check-cast v2, Landroid/widget/Switch;

    invoke-virtual {v2, v0}, Landroid/widget/Switch;->setThumbTintList(Landroid/content/res/ColorStateList;)V

    .line 2896
    invoke-virtual {v2, v0}, Landroid/widget/Switch;->setTrackTintList(Landroid/content/res/ColorStateList;)V

    goto/16 :goto_a1

    .line 2897
    :cond_20
    instance-of v0, p0, Landroid/widget/CompoundButton;

    if-eqz v0, :cond_2f

    instance-of v0, p0, Landroid/widget/ToggleButton;

    if-nez v0, :cond_2f

    .line 2899
    move-object v0, p0

    check-cast v0, Landroid/widget/CompoundButton;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->applyCheckboxLook(Landroid/widget/CompoundButton;)V

    goto :goto_a1

    .line 2900
    :cond_2f
    instance-of v0, p0, Landroid/widget/Button;

    if-eqz v0, :cond_37

    .line 2901
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->tintButtonBackground(Landroid/view/View;I)V

    goto :goto_a1

    .line 2902
    :cond_37
    instance-of v0, p0, Landroid/widget/CheckedTextView;

    if-eqz v0, :cond_a1

    .line 2907
    :try_start_3b
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v2, "nexus_ic_radio"

    const-string v3, "drawable"

    .line 2908
    invoke-static {v0, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v2

    if-eqz v2, :cond_8f

    .line 2913
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    .line 2914
    invoke-virtual {v3, v2}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v2

    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v2

    .line 2915
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->wrapUiMode(Landroid/content/Context;)Landroid/content/Context;

    move-result-object v0

    const-string v3, "nexus_text2"

    const v4, -0x575750

    invoke-static {v0, v3, v4}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v0

    .line 2916
    new-instance v3, Landroid/content/res/ColorStateList;

    const/4 v4, 0x2

    new-array v5, v4, [[I

    const/4 v6, 0x1

    new-array v7, v6, [I

    const v8, 0x10100a0

    aput v8, v7, v1

    aput-object v7, v5, v1

    new-array v7, v1, [I

    aput-object v7, v5, v6

    new-array v4, v4, [I

    aput p1, v4, v1

    aput v0, v4, v6

    invoke-direct {v3, v5, v4}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    invoke-virtual {v2, v3}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 2922
    move-object v0, p0

    check-cast v0, Landroid/widget/CheckedTextView;

    .line 2923
    invoke-virtual {v0, v2}, Landroid/widget/CheckedTextView;->setCheckMarkDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 2927
    move-object v0, p0

    check-cast v0, Landroid/widget/CheckedTextView;

    const/4 v2, 0x0

    .line 2928
    invoke-virtual {v0, v2, v2, v2, v2}, Landroid/widget/CheckedTextView;->setCompoundDrawablesWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    goto :goto_a1

    .line 2910
    :cond_8f
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "no radio drawable"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_97
    .catchall {:try_start_3b .. :try_end_97} :catchall_97

    .line 2931
    :catchall_97
    move-object v0, p0

    check-cast v0, Landroid/widget/CheckedTextView;

    .line 2932
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v2

    .line 2931
    invoke-virtual {v0, v2}, Landroid/widget/CheckedTextView;->setCheckMarkTintList(Landroid/content/res/ColorStateList;)V

    .line 2936
    :cond_a1
    :goto_a1
    instance-of v0, p0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_b7

    .line 2937
    check-cast p0, Landroid/view/ViewGroup;

    .line 2938
    :goto_a7
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    if-ge v1, v0, :cond_b7

    .line 2939
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    invoke-static {v0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->tintAllDialogButtons(Landroid/view/View;I)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_a7

    :cond_b7
    return-void
.end method

.method private static tintButtonBackground(Landroid/view/View;I)V
    .registers 10

    .line 2664
    instance-of v0, p0, Landroid/widget/CompoundButton;

    if-eqz v0, :cond_5

    return-void

    .line 2667
    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-nez v0, :cond_c

    return-void

    .line 2671
    :cond_c
    instance-of v1, v0, Landroid/graphics/drawable/StateListDrawable;

    const/4 v2, 0x0

    const/4 v3, 0x0

    if-eqz v1, :cond_50

    .line 2672
    check-cast v0, Landroid/graphics/drawable/StateListDrawable;

    const/4 p0, 0x0

    .line 2674
    :goto_15
    invoke-virtual {v0}, Landroid/graphics/drawable/StateListDrawable;->getStateCount()I

    move-result v1

    if-ge p0, v1, :cond_8f

    .line 2676
    invoke-virtual {v0, p0}, Landroid/graphics/drawable/StateListDrawable;->getStateSet(I)[I

    move-result-object v1

    if-eqz v1, :cond_37

    .line 2678
    array-length v4, v1

    const/4 v5, 0x0

    :goto_23
    if-ge v5, v4, :cond_37

    aget v6, v1, v5

    const v7, 0x10100a1

    if-eq v6, v7, :cond_35

    const v7, 0x10100a7

    if-ne v6, v7, :cond_32

    goto :goto_35

    :cond_32
    add-int/lit8 v5, v5, 0x1

    goto :goto_23

    :cond_35
    :goto_35
    const/4 v1, 0x1

    goto :goto_38

    :cond_37
    const/4 v1, 0x0

    .line 2687
    :goto_38
    invoke-virtual {v0, p0}, Landroid/graphics/drawable/StateListDrawable;->getStateDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v4

    if-eqz v4, :cond_4d

    .line 2689
    invoke-virtual {v4}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v4

    if-eqz v1, :cond_49

    .line 2690
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v1

    goto :goto_4a

    :cond_49
    move-object v1, v2

    .line 2689
    :goto_4a
    invoke-virtual {v4, v1}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    :cond_4d
    add-int/lit8 p0, p0, 0x1

    goto :goto_15

    .line 2694
    :cond_50
    instance-of v1, v0, Landroid/graphics/drawable/LayerDrawable;

    if-eqz v1, :cond_7b

    .line 2698
    check-cast v0, Landroid/graphics/drawable/LayerDrawable;

    .line 2700
    invoke-virtual {v0}, Landroid/graphics/drawable/LayerDrawable;->getNumberOfLayers()I

    move-result v1

    if-lez v1, :cond_60

    .line 2701
    invoke-virtual {v0, v3}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v2

    :cond_60
    if-eqz v2, :cond_6d

    .line 2703
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    .line 2704
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v1

    .line 2703
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 2706
    :cond_6d
    instance-of v0, p0, Landroid/widget/Button;

    if-eqz v0, :cond_8f

    .line 2707
    check-cast p0, Landroid/widget/Button;

    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->onAccentInk(I)I

    move-result p1

    invoke-virtual {p0, p1}, Landroid/widget/Button;->setTextColor(I)V

    goto :goto_8f

    .line 2711
    :cond_7b
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v0

    .line 2710
    invoke-virtual {p0, v0}, Landroid/view/View;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V

    .line 2712
    instance-of v0, p0, Landroid/widget/Button;

    if-eqz v0, :cond_8f

    .line 2715
    check-cast p0, Landroid/widget/Button;

    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->onAccentInk(I)I

    move-result p1

    invoke-virtual {p0, p1}, Landroid/widget/Button;->setTextColor(I)V

    :cond_8f
    :goto_8f
    return-void
.end method

.method private static tintDialogFields(Landroid/view/View;I)V
    .registers 5

    if-nez p0, :cond_3

    return-void

    .line 3145
    :cond_3
    instance-of v0, p0, Landroid/widget/EditText;

    if-eqz v0, :cond_39

    .line 3147
    :try_start_7
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "nexus_bg_field"

    const-string v2, "drawable"

    invoke-static {v0, v1, v2}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    if-eqz v0, :cond_30

    .line 3149
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    .line 3150
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    .line 3152
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v1

    .line 3151
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 3153
    invoke-virtual {p0, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    goto :goto_39

    .line 3156
    :cond_30
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v0

    .line 3155
    invoke-virtual {p0, v0}, Landroid/view/View;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V
    :try_end_37
    .catchall {:try_start_7 .. :try_end_37} :catchall_38

    goto :goto_39

    :catchall_38
    nop

    .line 3161
    :cond_39
    :goto_39
    instance-of v0, p0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_50

    .line 3162
    check-cast p0, Landroid/view/ViewGroup;

    const/4 v0, 0x0

    .line 3163
    :goto_40
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v1

    if-ge v0, v1, :cond_50

    .line 3164
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    invoke-static {v1, p1}, Lorg/vekendian/nexus/modules/NexusHost;->tintDialogFields(Landroid/view/View;I)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_40

    :cond_50
    return-void
.end method

.method private static tintDialogText(Landroid/view/View;Landroid/content/Context;)V
    .registers 4

    if-nez p0, :cond_3

    return-void

    .line 2961
    :cond_3
    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->paletteRemap(Landroid/content/Context;)Ljava/util/Map;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {p0, p1, v0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->tintDialogTextNode(Landroid/view/View;Landroid/content/Context;Ljava/util/Map;I)V

    return-void
.end method

.method private static tintDialogTextNode(Landroid/view/View;Landroid/content/Context;Ljava/util/Map;I)V
    .registers 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Landroid/content/Context;",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;I)V"
        }
    .end annotation

    if-eqz p0, :cond_a7

    const/16 v0, 0xe

    if-le p3, v0, :cond_8

    goto/16 :goto_a7

    .line 2969
    :cond_8
    instance-of v0, p0, Landroid/widget/TextView;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_8f

    .line 2970
    move-object v0, p0

    check-cast v0, Landroid/widget/TextView;

    .line 2971
    instance-of v3, p0, Landroid/widget/Button;

    if-eqz v3, :cond_1b

    instance-of v3, p0, Landroid/widget/CompoundButton;

    if-nez v3, :cond_1b

    const/4 v3, 0x1

    goto :goto_1c

    :cond_1b
    const/4 v3, 0x0

    .line 2973
    :goto_1c
    invoke-virtual {v0}, Landroid/widget/TextView;->getCurrentTextColor()I

    move-result v4

    .line 2974
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-interface {p2, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Integer;

    const v6, -0x575750

    const-string v7, "nexus_text2"

    const v8, -0x555556

    if-eqz v5, :cond_3c

    .line 2976
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v3

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setTextColor(I)V

    goto :goto_56

    :cond_3c
    if-nez v3, :cond_4b

    const/4 v5, -0x1

    if-ne v4, v5, :cond_4b

    const-string v3, "nexus_text"

    .line 2979
    invoke-static {p1, v3, v5}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v3

    .line 2978
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setTextColor(I)V

    goto :goto_56

    :cond_4b
    if-nez v3, :cond_56

    if-ne v4, v8, :cond_56

    .line 2982
    invoke-static {p1, v7, v6}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v3

    .line 2981
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 2984
    :cond_56
    :goto_56
    invoke-static {v0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->fixWhiteSpans(Landroid/widget/TextView;Landroid/content/Context;)V

    .line 2985
    instance-of v0, p0, Landroid/widget/EditText;

    if-eqz v0, :cond_8f

    .line 2987
    :try_start_5d
    move-object v0, p0

    check-cast v0, Landroid/widget/EditText;

    .line 2988
    invoke-virtual {v0}, Landroid/widget/EditText;->getHintTextColors()Landroid/content/res/ColorStateList;

    move-result-object v0

    if-eqz v0, :cond_8f

    .line 2990
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    move-result v0

    .line 2991
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {p2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    if-eqz v3, :cond_81

    .line 2993
    move-object v0, p0

    check-cast v0, Landroid/widget/EditText;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    invoke-virtual {v0, v3}, Landroid/widget/EditText;->setHintTextColor(I)V

    goto :goto_8f

    :cond_81
    if-ne v0, v8, :cond_8f

    .line 2995
    move-object v0, p0

    check-cast v0, Landroid/widget/EditText;

    .line 2996
    invoke-static {p1, v7, v6}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v3

    .line 2995
    invoke-virtual {v0, v3}, Landroid/widget/EditText;->setHintTextColor(I)V
    :try_end_8d
    .catchall {:try_start_5d .. :try_end_8d} :catchall_8e

    goto :goto_8f

    :catchall_8e
    nop

    .line 3004
    :cond_8f
    :goto_8f
    instance-of v0, p0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_a7

    .line 3005
    check-cast p0, Landroid/view/ViewGroup;

    .line 3006
    :goto_95
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    if-ge v1, v0, :cond_a7

    .line 3007
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    add-int/lit8 v3, p3, 0x1

    invoke-static {v0, p1, p2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->tintDialogTextNode(Landroid/view/View;Landroid/content/Context;Ljava/util/Map;I)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_95

    :cond_a7
    :goto_a7
    return-void
.end method

.method public static tintFloatChrome(Landroid/view/View;)V
    .registers 16

    if-nez p0, :cond_3

    return-void

    .line 3228
    :cond_3
    :try_start_3
    instance-of v0, p0, Landroid/widget/TabWidget;

    const/4 v1, 0x0

    if-eqz v0, :cond_c

    .line 3229
    move-object v0, p0

    check-cast v0, Landroid/widget/TabWidget;

    goto :goto_19

    .line 3230
    :cond_c
    instance-of v0, p0, Landroid/widget/TabHost;

    if-eqz v0, :cond_18

    .line 3231
    move-object v0, p0

    check-cast v0, Landroid/widget/TabHost;

    invoke-virtual {v0}, Landroid/widget/TabHost;->getTabWidget()Landroid/widget/TabWidget;

    move-result-object v0

    goto :goto_19

    :cond_18
    move-object v0, v1

    :goto_19
    if-nez v0, :cond_1f

    .line 3234
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->findTabWidget(Landroid/view/View;)Landroid/widget/TabWidget;

    move-result-object v0

    :cond_1f
    if-nez v0, :cond_22

    return-void

    .line 3239
    :cond_22
    invoke-virtual {v0}, Landroid/widget/TabWidget;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2}, Lorg/vekendian/nexus/modules/NexusHost;->accentColor(Landroid/content/Context;)I

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    .line 3240
    :goto_2c
    invoke-virtual {v0}, Landroid/widget/TabWidget;->getChildCount()I

    move-result v5

    if-ge v4, v5, :cond_3c

    .line 3241
    invoke-virtual {v0, v4}, Landroid/widget/TabWidget;->getChildAt(I)Landroid/view/View;

    move-result-object v5

    invoke-static {v5, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->tintTabNode(Landroid/view/View;II)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_2c

    .line 3248
    :cond_3c
    invoke-virtual {v0}, Landroid/widget/TabWidget;->getContext()Landroid/content/Context;

    move-result-object v4

    invoke-static {v4}, Lorg/vekendian/nexus/modules/NexusHost;->wrapUiMode(Landroid/content/Context;)Landroid/content/Context;

    move-result-object v4

    move-object v5, p0

    :goto_45
    if-eqz v5, :cond_58

    .line 3252
    instance-of v6, v5, Landroid/widget/TabHost;

    if-nez v6, :cond_58

    .line 3253
    invoke-virtual {v5}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v5

    .line 3254
    instance-of v6, v5, Landroid/view/View;

    if-eqz v6, :cond_56

    check-cast v5, Landroid/view/View;

    goto :goto_45

    :cond_56
    move-object v5, v1

    goto :goto_45

    :cond_58
    if-eqz v5, :cond_65

    const-string v6, "nexus_scrim"

    const/high16 v7, -0x40000000    # -2.0f

    .line 3258
    invoke-static {v4, v6, v7}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v6

    .line 3257
    invoke-virtual {v5, v6}, Landroid/view/View;->setBackgroundColor(I)V

    .line 3260
    :cond_65
    invoke-static {p0, v4}, Lorg/vekendian/nexus/modules/NexusHost;->repaintFloatTexts(Landroid/view/View;Landroid/content/Context;)V
    :try_end_68
    .catchall {:try_start_3 .. :try_end_68} :catchall_152

    const-string v6, "id"

    if-eqz v5, :cond_c0

    const/4 v7, 0x3

    :try_start_6d
    const-string v8, "addr_list"

    const-string v9, "saved_list"

    const-string v10, "mem_listview"

    .line 3267
    filled-new-array {v8, v9, v10}, [Ljava/lang/String;

    move-result-object v8

    const/4 v9, 0x0

    :goto_78
    if-ge v9, v7, :cond_c0

    aget-object v10, v8, v9

    .line 3269
    invoke-static {v4, v10, v6}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v10

    if-nez v10, :cond_84

    move-object v10, v1

    goto :goto_88

    .line 3270
    :cond_84
    invoke-virtual {v5, v10}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v10

    .line 3271
    :goto_88
    instance-of v11, v10, Landroid/widget/ListView;

    if-eqz v11, :cond_bd

    .line 3272
    check-cast v10, Landroid/widget/ListView;

    .line 3273
    invoke-virtual {v10}, Landroid/widget/ListView;->getAdapter()Landroid/widget/ListAdapter;

    move-result-object v10

    const/4 v11, 0x0

    :goto_93
    const/4 v12, 0x4

    if-ge v11, v12, :cond_bd

    if-eqz v10, :cond_bd

    .line 3275
    instance-of v12, v10, Landroid/widget/BaseAdapter;

    if-eqz v12, :cond_a2

    .line 3276
    check-cast v10, Landroid/widget/BaseAdapter;

    .line 3277
    invoke-virtual {v10}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V
    :try_end_a1
    .catchall {:try_start_6d .. :try_end_a1} :catchall_152

    goto :goto_bd

    .line 3281
    :cond_a2
    :try_start_a2
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v12

    const-string v13, "getWrappedAdapter"

    new-array v14, v3, [Ljava/lang/Class;

    .line 3282
    invoke-virtual {v12, v13, v14}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v12

    new-array v13, v3, [Ljava/lang/Object;

    .line 3283
    invoke-virtual {v12, v10, v13}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12
    :try_end_b4
    .catchall {:try_start_a2 .. :try_end_b4} :catchall_bd

    if-eqz v12, :cond_bd

    if-ne v12, v10, :cond_b9

    goto :goto_bd

    :cond_b9
    add-int/lit8 v11, v11, 0x1

    move-object v10, v12

    goto :goto_93

    :catchall_bd
    :cond_bd
    :goto_bd
    add-int/lit8 v9, v9, 0x1

    goto :goto_78

    .line 3299
    :cond_c0
    :try_start_c0
    instance-of v7, v5, Landroid/widget/TabHost;

    if-eqz v7, :cond_e9

    const-string v7, "toolbar_row"

    .line 3300
    invoke-static {v4, v7, v6}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v4

    if-nez v4, :cond_cd

    goto :goto_d1

    .line 3301
    :cond_cd
    invoke-virtual {v5, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    :goto_d1
    if-eqz v1, :cond_e9

    .line 3303
    check-cast v5, Landroid/widget/TabHost;

    invoke-virtual {v5}, Landroid/widget/TabHost;->getCurrentTab()I

    move-result v4

    if-eqz v4, :cond_e4

    const/4 v5, 0x1

    if-eq v4, v5, :cond_e4

    const/4 v5, 0x5

    if-ne v4, v5, :cond_e2

    goto :goto_e4

    :cond_e2
    const/4 v4, 0x0

    goto :goto_e6

    :cond_e4
    :goto_e4
    const/16 v4, 0x8

    .line 3304
    :goto_e6
    invoke-virtual {v1, v4}, Landroid/view/View;->setVisibility(I)V

    :cond_e9
    const/4 v1, -0x1

    const/4 v4, 0x0

    .line 3309
    :goto_eb
    invoke-virtual {v0}, Landroid/widget/TabWidget;->getChildCount()I

    move-result v5

    if-ge v4, v5, :cond_100

    .line 3310
    invoke-virtual {v0, v4}, Landroid/widget/TabWidget;->getChildAt(I)Landroid/view/View;

    move-result-object v5

    invoke-virtual {v5}, Landroid/view/View;->isSelected()Z

    move-result v5

    if-eqz v5, :cond_fd

    move v1, v4

    goto :goto_100

    :cond_fd
    add-int/lit8 v4, v4, 0x1

    goto :goto_eb

    :cond_100
    :goto_100
    const v4, 0xffffff

    and-int/2addr v4, v2

    const/high16 v5, -0x4d000000

    or-int/2addr v4, v5

    const/4 v5, 0x0

    .line 3316
    :goto_108
    invoke-virtual {v0}, Landroid/widget/TabWidget;->getChildCount()I

    move-result v6

    if-ge v5, v6, :cond_11d

    .line 3317
    invoke-virtual {v0, v5}, Landroid/widget/TabWidget;->getChildAt(I)Landroid/view/View;

    move-result-object v6

    if-ne v5, v1, :cond_116

    move v7, v2

    goto :goto_117

    :cond_116
    move v7, v4

    :goto_117
    invoke-static {v6, v7, v3}, Lorg/vekendian/nexus/modules/NexusHost;->tintGlyphs(Landroid/view/View;II)V

    add-int/lit8 v5, v5, 0x1

    goto :goto_108

    .line 3320
    :cond_11d
    invoke-static {p0, v0, v2}, Lorg/vekendian/nexus/modules/NexusHost;->tintFloatGlyphs(Landroid/view/View;Landroid/view/View;I)V

    const/4 v0, 0x2

    const-string v1, "search_tab_counter"

    const-string v4, "saved_tab_counter"

    .line 3323
    filled-new-array {v1, v4}, [Ljava/lang/String;

    move-result-object v1

    :goto_129
    if-ge v3, v0, :cond_14b

    aget-object v4, v1, v3

    .line 3325
    invoke-static {p0, v4}, Lorg/vekendian/nexus/modules/NexusHost;->findByName(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object v4

    if-eqz v4, :cond_148

    .line 3326
    invoke-virtual {v4}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v5

    if-eqz v5, :cond_148

    .line 3327
    invoke-virtual {v4}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v4

    invoke-virtual {v4}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v4

    .line 3328
    invoke-static {v2}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v5

    .line 3327
    invoke-virtual {v4, v5}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V
    :try_end_148
    .catchall {:try_start_c0 .. :try_end_148} :catchall_152

    :cond_148
    add-int/lit8 v3, v3, 0x1

    goto :goto_129

    .line 3338
    :cond_14b
    :try_start_14b
    invoke-static {p0}, Lorg/vekendian/nexus/debug/DebugHost;->onTabShown(Landroid/view/View;)V
    :try_end_14e
    .catchall {:try_start_14b .. :try_end_14e} :catchall_14e

    .line 3342
    :catchall_14e
    :try_start_14e
    invoke-static {p0}, Lorg/vekendian/nexus/link/AgentHost;->onTabShown(Landroid/view/View;)V
    :try_end_151
    .catchall {:try_start_14e .. :try_end_151} :catchall_16b

    goto :goto_16b

    :catchall_152
    move-exception p0

    .line 3346
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "tintFloatChrome failed: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :catchall_16b
    :goto_16b
    return-void
.end method

.method public static tintFloatFrame(Landroid/view/View;)V
    .registers 11

    if-nez p0, :cond_3

    return-void

    .line 3805
    :cond_3
    :try_start_3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    .line 3811
    instance-of v1, p0, Landroid/widget/ImageView;

    if-eqz v1, :cond_13

    .line 3812
    move-object v1, p0

    check-cast v1, Landroid/widget/ImageView;

    sget-object v2, Landroid/widget/ImageView$ScaleType;->FIT_CENTER:Landroid/widget/ImageView$ScaleType;

    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 3815
    :cond_13
    invoke-static {p0, v0}, Lorg/vekendian/nexus/modules/NexusHost;->clipFloatIcon(Landroid/view/View;Landroid/content/Context;)V

    .line 3816
    invoke-static {p0, v0}, Lorg/vekendian/nexus/modules/NexusHost;->tintSpeedButtons(Landroid/view/View;Landroid/content/Context;)V

    .line 3817
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->materialAccent(Landroid/content/Context;)Z

    move-result v1

    if-nez v1, :cond_35

    const-string v1, "nexus_bg_float_icon_frame"

    const-string v2, "drawable"

    .line 3818
    invoke-static {v0, v1, v2}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    if-eqz v1, :cond_34

    .line 3821
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    .line 3820
    invoke-static {p0, v0}, Lorg/vekendian/nexus/modules/NexusHost;->applyFrameLayer(Landroid/view/View;Landroid/graphics/drawable/Drawable;)V

    :cond_34
    return-void

    .line 3830
    :cond_35
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    iget v1, v1, Landroid/util/DisplayMetrics;->density:F

    .line 3831
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->accentColor(Landroid/content/Context;)I

    move-result v0

    .line 3832
    new-instance v3, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v3}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    const/4 v8, 0x0

    .line 3834
    invoke-virtual {v3, v8}, Landroid/graphics/drawable/GradientDrawable;->setShape(I)V

    const/high16 v2, 0x41000000    # 8.0f

    mul-float v2, v2, v1

    .line 3835
    invoke-virtual {v3, v2}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    const v2, 0x40133333    # 2.3f

    mul-float v2, v2, v1

    .line 3836
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    invoke-virtual {v3, v2, v0}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 3837
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v7

    .line 3838
    new-instance v0, Landroid/graphics/drawable/LayerDrawable;

    const/4 v1, 0x1

    new-array v1, v1, [Landroid/graphics/drawable/Drawable;

    new-instance v9, Landroid/graphics/drawable/InsetDrawable;

    move-object v2, v9

    move v4, v7

    move v5, v7

    move v6, v7

    invoke-direct/range {v2 .. v7}, Landroid/graphics/drawable/InsetDrawable;-><init>(Landroid/graphics/drawable/Drawable;IIII)V

    aput-object v9, v1, v8

    invoke-direct {v0, v1}, Landroid/graphics/drawable/LayerDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    .line 3842
    invoke-static {p0, v0}, Lorg/vekendian/nexus/modules/NexusHost;->applyFrameLayer(Landroid/view/View;Landroid/graphics/drawable/Drawable;)V
    :try_end_79
    .catchall {:try_start_3 .. :try_end_79} :catchall_7a

    goto :goto_93

    :catchall_7a
    move-exception p0

    .line 3844
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "tintFloatFrame failed: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :goto_93
    return-void
.end method

.method private static tintFloatGlyphs(Landroid/view/View;Landroid/view/View;I)V
    .registers 5

    if-eqz p0, :cond_34

    if-ne p0, p1, :cond_5

    goto :goto_34

    .line 3396
    :cond_5
    instance-of v0, p0, Landroid/widget/ImageView;

    if-eqz v0, :cond_1d

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->isFloatLogo(Landroid/view/View;)Z

    move-result v0

    if-nez v0, :cond_1d

    .line 3397
    move-object v0, p0

    check-cast v0, Landroid/widget/ImageView;

    .line 3398
    invoke-static {p2}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v1

    .line 3397
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    const/4 v0, 0x0

    .line 3399
    invoke-virtual {p0, v0}, Landroid/view/View;->setElevation(F)V

    .line 3401
    :cond_1d
    instance-of v0, p0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_34

    .line 3402
    check-cast p0, Landroid/view/ViewGroup;

    const/4 v0, 0x0

    .line 3403
    :goto_24
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v1

    if-ge v0, v1, :cond_34

    .line 3404
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    invoke-static {v1, p1, p2}, Lorg/vekendian/nexus/modules/NexusHost;->tintFloatGlyphs(Landroid/view/View;Landroid/view/View;I)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_24

    :cond_34
    :goto_34
    return-void
.end method

.method private static tintGlyphs(Landroid/view/View;II)V
    .registers 6

    if-eqz p0, :cond_35

    const/4 v0, 0x3

    if-le p2, v0, :cond_6

    goto :goto_35

    .line 3371
    :cond_6
    instance-of v0, p0, Landroid/widget/ImageView;

    if-eqz v0, :cond_1c

    .line 3372
    move-object v0, p0

    check-cast v0, Landroid/widget/ImageView;

    if-nez p1, :cond_11

    const/4 v1, 0x0

    goto :goto_15

    .line 3373
    :cond_11
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v1

    .line 3372
    :goto_15
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    const/4 v0, 0x0

    .line 3375
    invoke-virtual {p0, v0}, Landroid/view/View;->setElevation(F)V

    .line 3377
    :cond_1c
    instance-of v0, p0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_35

    .line 3378
    check-cast p0, Landroid/view/ViewGroup;

    const/4 v0, 0x0

    .line 3379
    :goto_23
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v1

    if-ge v0, v1, :cond_35

    .line 3380
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    add-int/lit8 v2, p2, 0x1

    invoke-static {v1, p1, v2}, Lorg/vekendian/nexus/modules/NexusHost;->tintGlyphs(Landroid/view/View;II)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_23

    :cond_35
    :goto_35
    return-void
.end method

.method private static tintHandleObject(Ljava/lang/Object;I)V
    .registers 3

    .line 2610
    instance-of v0, p0, Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_12

    .line 2611
    check-cast p0, Landroid/graphics/drawable/Drawable;

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object p0

    .line 2613
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p1

    .line 2612
    invoke-virtual {p0, p1}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    goto :goto_1b

    .line 2614
    :cond_12
    instance-of v0, p0, Landroid/widget/ImageView;

    if-eqz v0, :cond_1b

    .line 2615
    check-cast p0, Landroid/widget/ImageView;

    invoke-virtual {p0, p1}, Landroid/widget/ImageView;->setColorFilter(I)V

    :cond_1b
    :goto_1b
    return-void
.end method

.method private static tintHandles(Landroid/widget/TextView;I)V
    .registers 11

    .line 2553
    :try_start_0
    const-class v0, Landroid/widget/TextView;

    const-string v1, "mEditor"

    .line 2554
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    const/4 v1, 0x1

    .line 2555
    invoke-virtual {v0, v1}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    .line 2556
    invoke-virtual {v0, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0
    :try_end_10
    .catchall {:try_start_0 .. :try_end_10} :catchall_9e

    if-nez p0, :cond_13

    return-void

    :cond_13
    const/4 v0, 0x0

    .line 2561
    :try_start_14
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    const-string v3, "loadHandleDrawables"

    new-array v4, v0, [Ljava/lang/Class;

    .line 2562
    invoke-virtual {v2, v3, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    .line 2563
    invoke-virtual {v2, v1}, Ljava/lang/reflect/Method;->setAccessible(Z)V

    new-array v3, v0, [Ljava/lang/Object;

    .line 2564
    invoke-virtual {v2, p0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_28
    .catchall {:try_start_14 .. :try_end_28} :catchall_28

    :catchall_28
    const/4 v2, 0x6

    :try_start_29
    const-string v3, "mSelectHandleLeft"

    const-string v4, "mSelectHandleRight"

    const-string v5, "mSelectHandleCenter"

    const-string v6, "mHandleLeft"

    const-string v7, "mHandleRight"

    const-string v8, "mHandleCenter"

    .line 2568
    filled-new-array/range {v3 .. v8}, [Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    :goto_3a
    if-ge v4, v2, :cond_56

    .line 2571
    aget-object v5, v3, v4
    :try_end_3e
    .catchall {:try_start_29 .. :try_end_3e} :catchall_9e

    .line 2574
    :try_start_3e
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v6

    .line 2573
    invoke-static {v6, v5}, Lorg/vekendian/nexus/modules/NexusHost;->findFieldInHierarchy(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v5

    if-nez v5, :cond_49

    goto :goto_53

    .line 2578
    :cond_49
    invoke-virtual {v5, v1}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    .line 2579
    invoke-virtual {v5, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    invoke-static {v5, p1}, Lorg/vekendian/nexus/modules/NexusHost;->tintHandleObject(Ljava/lang/Object;I)V
    :try_end_53
    .catchall {:try_start_3e .. :try_end_53} :catchall_53

    :catchall_53
    :goto_53
    add-int/lit8 v4, v4, 0x1

    goto :goto_3a

    .line 2585
    :cond_56
    :try_start_56
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 2587
    invoke-virtual {v2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2589
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    move-result-object v3

    array-length v4, v3

    const/4 v5, 0x0

    :goto_68
    if-ge v5, v4, :cond_8c

    aget-object v6, v3, v5

    .line 2590
    invoke-virtual {v6}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v7

    const-string v8, "controller"

    invoke-virtual {v7, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v7
    :try_end_7a
    .catchall {:try_start_56 .. :try_end_7a} :catchall_9e

    if-nez v7, :cond_7d

    goto :goto_89

    .line 2594
    :cond_7d
    :try_start_7d
    invoke-virtual {v6, v1}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    .line 2595
    invoke-virtual {v6, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    if-eqz v6, :cond_89

    .line 2597
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_89
    .catchall {:try_start_7d .. :try_end_89} :catchall_89

    :catchall_89
    :cond_89
    :goto_89
    add-int/lit8 v5, v5, 0x1

    goto :goto_68

    .line 2602
    :cond_8c
    :try_start_8c
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_90
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_9e

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    .line 2603
    invoke-static {v1, p1, v0}, Lorg/vekendian/nexus/modules/NexusHost;->sweepHandleFields(Ljava/lang/Object;II)V
    :try_end_9d
    .catchall {:try_start_8c .. :try_end_9d} :catchall_9e

    goto :goto_90

    :catchall_9e
    :cond_9e
    return-void
.end method

.method public static tintModeButton(Landroid/view/View;)V
    .registers 2

    if-eqz p0, :cond_12

    const-string v0, "nexus_accent_button"

    .line 3061
    invoke-virtual {p0, v0}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 3062
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->accentColor(Landroid/content/Context;)I

    move-result v0

    invoke-static {p0, v0}, Lorg/vekendian/nexus/modules/NexusHost;->tintButtonBackground(Landroid/view/View;I)V

    :cond_12
    return-void
.end method

.method public static tintRowTexts(Landroid/view/View;)V
    .registers 3

    if-nez p0, :cond_3

    return-void

    .line 3080
    :cond_3
    :try_start_3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->wrapUiMode(Landroid/content/Context;)Landroid/content/Context;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {p0, v0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->tintRowTextsNode(Landroid/view/View;Landroid/content/Context;I)V
    :try_end_f
    .catchall {:try_start_3 .. :try_end_f} :catchall_10

    goto :goto_29

    :catchall_10
    move-exception p0

    .line 3082
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "tintRowTexts failed: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :goto_29
    return-void
.end method

.method private static tintRowTextsNode(Landroid/view/View;Landroid/content/Context;I)V
    .registers 7

    if-eqz p0, :cond_c4

    const/4 v0, 0x4

    if-le p2, v0, :cond_7

    goto/16 :goto_c4

    .line 3090
    :cond_7
    instance-of v0, p0, Landroid/widget/CompoundButton;

    if-eqz v0, :cond_15

    instance-of v0, p0, Landroid/widget/Switch;

    if-nez v0, :cond_15

    .line 3092
    move-object v0, p0

    check-cast v0, Landroid/widget/CompoundButton;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->applyCheckboxLook(Landroid/widget/CompoundButton;)V

    .line 3094
    :cond_15
    instance-of v0, p0, Landroid/widget/TextView;

    if-eqz v0, :cond_ab

    instance-of v0, p0, Landroid/widget/Button;

    if-nez v0, :cond_ab

    instance-of v0, p0, Landroid/widget/EditText;

    if-nez v0, :cond_ab

    const-string v0, "nexus_text"

    const/4 v1, 0x0

    .line 3099
    :try_start_24
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v2

    if-lez v2, :cond_38

    .line 3101
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    .line 3102
    invoke-virtual {v3, v2}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    move-result-object v1
    :try_end_36
    .catchall {:try_start_24 .. :try_end_36} :catchall_37

    goto :goto_38

    :catchall_37
    nop

    :cond_38
    :goto_38
    const-string v2, "address"

    if-eqz v1, :cond_9d

    .line 3107
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_44

    move-object v0, v2

    goto :goto_9d

    :cond_44
    const-string v2, "value_arm"

    .line 3109
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_9b

    const-string v2, "value_arm8"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_55

    goto :goto_9b

    :cond_55
    const-string v2, "value_thumb"

    .line 3111
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_60

    const-string v0, "region_system_code"

    goto :goto_9d

    :cond_60
    const-string v2, "value_"

    .line 3113
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_88

    const/4 v2, 0x6

    .line 3114
    invoke-virtual {v1, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    .line 3115
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "type_"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "color"

    .line 3116
    invoke-static {p1, v1, v2}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v2

    if-eqz v2, :cond_9d

    move-object v0, v1

    goto :goto_9d

    :cond_88
    const-string v2, "addr_item_type"

    .line 3119
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_98

    const-string v2, "addr_item_region"

    .line 3120
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_9d

    :cond_98
    const-string v0, "nexus_text2"

    goto :goto_9d

    :cond_9b
    :goto_9b
    const-string v0, "region_code"

    .line 3124
    :cond_9d
    :goto_9d
    move-object v1, p0

    check-cast v1, Landroid/widget/TextView;

    invoke-virtual {v1}, Landroid/widget/TextView;->getCurrentTextColor()I

    move-result v2

    .line 3125
    invoke-static {p1, v0, v2}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v0

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 3127
    :cond_ab
    instance-of v0, p0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_c4

    .line 3128
    check-cast p0, Landroid/view/ViewGroup;

    const/4 v0, 0x0

    .line 3129
    :goto_b2
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v1

    if-ge v0, v1, :cond_c4

    .line 3130
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    add-int/lit8 v2, p2, 0x1

    invoke-static {v1, p1, v2}, Lorg/vekendian/nexus/modules/NexusHost;->tintRowTextsNode(Landroid/view/View;Landroid/content/Context;I)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_b2

    :cond_c4
    :goto_c4
    return-void
.end method

.method private static tintSpeedButtons(Landroid/view/View;Landroid/content/Context;)V
    .registers 11

    .line 3897
    :try_start_0
    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->accentColor(Landroid/content/Context;)I

    move-result p1

    .line 3899
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p1

    const/4 v0, 0x0

    const/4 v1, 0x0

    :goto_a
    const/4 v2, 0x4

    if-ge v1, v2, :cond_84

    if-eqz p0, :cond_84

    const-string v2, "speed_dec"

    const-string v3, "speed_inc"

    .line 3903
    filled-new-array {v2, v3}, [Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    :goto_19
    const/4 v5, 0x2

    const/4 v6, 0x1

    if-ge v3, v5, :cond_35

    aget-object v5, v2, v3

    .line 3904
    invoke-static {p0, v5}, Lorg/vekendian/nexus/modules/NexusHost;->findByName(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object v5

    .line 3905
    instance-of v7, v5, Landroid/widget/ImageView;

    if-eqz v7, :cond_32

    .line 3906
    move-object v4, v5

    check-cast v4, Landroid/widget/ImageView;

    invoke-virtual {v4, p1}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    const/4 v4, 0x0

    .line 3907
    invoke-virtual {v5, v4}, Landroid/view/View;->setElevation(F)V

    const/4 v4, 0x1

    :cond_32
    add-int/lit8 v3, v3, 0x1

    goto :goto_19

    :cond_35
    const-string v2, "progress_bar"

    const-string v3, "progress_bar_stage"

    .line 3911
    filled-new-array {v2, v3}, [Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    :goto_3e
    if-ge v3, v5, :cond_59

    aget-object v7, v2, v3

    .line 3912
    invoke-static {p0, v7}, Lorg/vekendian/nexus/modules/NexusHost;->findByName(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object v7

    .line 3913
    instance-of v8, v7, Landroid/widget/ProgressBar;

    if-eqz v8, :cond_56

    .line 3914
    move-object v4, v7

    check-cast v4, Landroid/widget/ProgressBar;

    invoke-virtual {v4, p1}, Landroid/widget/ProgressBar;->setProgressTintList(Landroid/content/res/ColorStateList;)V

    .line 3915
    check-cast v7, Landroid/widget/ProgressBar;

    invoke-virtual {v7, p1}, Landroid/widget/ProgressBar;->setIndeterminateTintList(Landroid/content/res/ColorStateList;)V

    const/4 v4, 0x1

    :cond_56
    add-int/lit8 v3, v3, 0x1

    goto :goto_3e

    :cond_59
    if-eqz v4, :cond_5c

    return-void

    .line 3922
    :cond_5c
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p0

    .line 3923
    instance-of v2, p0, Landroid/view/View;

    if-eqz v2, :cond_67

    check-cast p0, Landroid/view/View;
    :try_end_66
    .catchall {:try_start_0 .. :try_end_66} :catchall_6b

    goto :goto_68

    :cond_67
    const/4 p0, 0x0

    :goto_68
    add-int/lit8 v1, v1, 0x1

    goto :goto_a

    :catchall_6b
    move-exception p0

    .line 3926
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "tintSpeedButtons failed: "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_84
    return-void
.end method

.method private static tintTabNode(Landroid/view/View;II)V
    .registers 12

    if-eqz p0, :cond_6d

    const/4 v0, 0x3

    if-le p2, v0, :cond_6

    goto :goto_6d

    .line 3427
    :cond_6
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    .line 3428
    instance-of v1, v0, Landroid/graphics/drawable/StateListDrawable;

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v1, :cond_48

    .line 3429
    check-cast v0, Landroid/graphics/drawable/StateListDrawable;

    const/4 v1, 0x0

    .line 3431
    :goto_13
    invoke-virtual {v0}, Landroid/graphics/drawable/StateListDrawable;->getStateCount()I

    move-result v4

    if-ge v1, v4, :cond_55

    .line 3432
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/StateListDrawable;->getStateSet(I)[I

    move-result-object v4

    if-eqz v4, :cond_2f

    .line 3435
    array-length v5, v4

    const/4 v6, 0x0

    :goto_21
    if-ge v6, v5, :cond_2f

    aget v7, v4, v6

    const v8, 0x10100a1

    if-ne v7, v8, :cond_2c

    const/4 v4, 0x1

    goto :goto_30

    :cond_2c
    add-int/lit8 v6, v6, 0x1

    goto :goto_21

    :cond_2f
    const/4 v4, 0x0

    .line 3443
    :goto_30
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/StateListDrawable;->getStateDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v5

    if-eqz v5, :cond_45

    .line 3445
    invoke-virtual {v5}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v5

    if-eqz v4, :cond_41

    .line 3447
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v4

    goto :goto_42

    :cond_41
    const/4 v4, 0x0

    .line 3446
    :goto_42
    invoke-virtual {v5, v4}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    :cond_45
    add-int/lit8 v1, v1, 0x1

    goto :goto_13

    :cond_48
    if-eqz v0, :cond_55

    .line 3452
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    .line 3453
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v1

    .line 3452
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 3455
    :cond_55
    instance-of v0, p0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_6d

    .line 3456
    check-cast p0, Landroid/view/ViewGroup;

    .line 3457
    :goto_5b
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    if-ge v2, v0, :cond_6d

    .line 3458
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    add-int/lit8 v1, p2, 0x1

    invoke-static {v0, p1, v1}, Lorg/vekendian/nexus/modules/NexusHost;->tintTabNode(Landroid/view/View;II)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_5b

    :cond_6d
    :goto_6d
    return-void
.end method

.method private static toast(Landroid/content/Context;Ljava/lang/String;)V
    .registers 3

    const/4 v0, 0x0

    .line 294
    invoke-static {p0, p1, v0}, Lorg/vekendian/nexus/modules/NexusToast;->show(Landroid/content/Context;Ljava/lang/String;I)V

    return-void
.end method

.method public static tryRunParallelSearch(Ljava/lang/Object;I)Z
    .registers 9

    const/4 v0, -0x1

    const/4 v1, 0x0

    if-ne p1, v0, :cond_90

    .line 4107
    :try_start_4
    sget-boolean p1, Lorg/vekendian/nexus/modules/NexusHost;->searchParallelOn:Z

    if-eqz p1, :cond_90

    if-nez p0, :cond_c

    goto/16 :goto_90

    .line 4110
    :cond_c
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    const-string v2, "j"

    invoke-static {p1, v2}, Lorg/vekendian/nexus/modules/NexusHost;->findField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object p1

    if-nez p1, :cond_19

    return v1

    :cond_19
    const/4 v2, 0x1

    .line 4114
    invoke-virtual {p1, v2}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    .line 4115
    invoke-virtual {p1, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    if-eqz p0, :cond_76

    .line 4116
    sget-object p1, Lorg/vekendian/nexus/modules/NexusHost;->parallelSearcher:Ljava/lang/Object;

    if-eq p0, p1, :cond_28

    goto :goto_76

    :cond_28
    const-string p1, "F"

    .line 4119
    invoke-static {p0, p1, v0}, Lorg/vekendian/nexus/modules/NexusHost;->readIntField(Ljava/lang/Object;Ljava/lang/String;I)I

    move-result p1

    if-eqz p1, :cond_31

    return v1

    .line 4124
    :cond_31
    sget-object p1, Lorg/vekendian/nexus/modules/NexusHost;->fleetCache:Ljava/util/List;

    if-eqz p1, :cond_45

    .line 4126
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    sget-wide v5, Lorg/vekendian/nexus/modules/NexusHost;->fleetCacheMs:J

    sub-long/2addr v3, v5

    const-wide/32 v5, 0xea60

    cmp-long v0, v3, v5

    if-gez v0, :cond_45

    const/4 v0, 0x1

    goto :goto_46

    :cond_45
    const/4 v0, 0x0

    :goto_46
    if-eqz v0, :cond_6d

    .line 4127
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_6d

    .line 4130
    sget-object p0, Lorg/vekendian/nexus/modules/NexusHost;->searchRootView:Landroid/view/View;

    if-eqz p0, :cond_59

    .line 4131
    sget-object p0, Lorg/vekendian/nexus/modules/NexusHost;->searchRootView:Landroid/view/View;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p0

    goto :goto_5b

    :cond_59
    sget-object p0, Lorg/vekendian/nexus/modules/NexusHost;->app:Landroid/content/Context;

    :goto_5b
    if-eqz p0, :cond_69

    const-string p1, "nexus_str_search_no_workers_single"

    const-string v0, "No workers attached \u2014 running single search"

    .line 4133
    invoke-static {p0, p1, v0}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x2

    invoke-static {p0, p1, v0}, Lorg/vekendian/nexus/modules/NexusToast;->show(Landroid/content/Context;Ljava/lang/String;I)V

    .line 4138
    :cond_69
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->refreshWorkersSummary()V

    return v1

    :cond_6d
    if-nez v0, :cond_72

    .line 4142
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->refreshWorkersSummary()V

    .line 4144
    :cond_72
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->startParallelSearch(Ljava/lang/Object;)V
    :try_end_75
    .catchall {:try_start_4 .. :try_end_75} :catchall_77

    return v2

    :cond_76
    :goto_76
    return v1

    :catchall_77
    move-exception p0

    .line 4147
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "tryRunParallelSearch failed: "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_90
    :goto_90
    return v1
.end method

.method static uiModePref(Landroid/content/Context;)I
    .registers 3

    const-string v0, "ui_mode"

    const/4 v1, 0x0

    .line 3478
    invoke-static {p0, v0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->readPrefInt(Landroid/content/Context;Ljava/lang/String;I)I

    move-result p0

    return p0
.end method

.method private static updateModeButtons()V
    .registers 4

    .line 4090
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->searchSingleButton:Landroid/view/View;

    const/high16 v1, 0x3f800000    # 1.0f

    const v2, 0x3f0ccccd    # 0.55f

    if-eqz v0, :cond_21

    .line 4091
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->searchSingleButton:Landroid/view/View;

    sget-boolean v3, Lorg/vekendian/nexus/modules/NexusHost;->searchParallelOn:Z

    xor-int/lit8 v3, v3, 0x1

    invoke-virtual {v0, v3}, Landroid/view/View;->setSelected(Z)V

    .line 4092
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->searchSingleButton:Landroid/view/View;

    sget-boolean v3, Lorg/vekendian/nexus/modules/NexusHost;->searchParallelOn:Z

    if-eqz v3, :cond_1c

    const v3, 0x3f0ccccd    # 0.55f

    goto :goto_1e

    :cond_1c
    const/high16 v3, 0x3f800000    # 1.0f

    :goto_1e
    invoke-virtual {v0, v3}, Landroid/view/View;->setAlpha(F)V

    .line 4094
    :cond_21
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->searchParallelButton:Landroid/view/View;

    if-eqz v0, :cond_39

    .line 4095
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->searchParallelButton:Landroid/view/View;

    sget-boolean v3, Lorg/vekendian/nexus/modules/NexusHost;->searchParallelOn:Z

    invoke-virtual {v0, v3}, Landroid/view/View;->setSelected(Z)V

    .line 4096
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

.method public static wrapUiMode(Landroid/content/Context;)Landroid/content/Context;
    .registers 5

    if-nez p0, :cond_4

    const/4 p0, 0x0

    return-object p0

    .line 3496
    :cond_4
    :try_start_4
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->uiModePref(Landroid/content/Context;)I

    move-result v0

    .line 3497
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->syncLaBConfig(I)V

    if-nez v0, :cond_e

    return-object p0

    .line 3501
    :cond_e
    new-instance v1, Landroid/content/res/Configuration;

    .line 3503
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v2

    invoke-direct {v1, v2}, Landroid/content/res/Configuration;-><init>(Landroid/content/res/Configuration;)V

    .line 3505
    iget v2, v1, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v2, v2, -0x31

    const/4 v3, 0x2

    if-ne v0, v3, :cond_25

    const/16 v0, 0x20

    goto :goto_27

    :cond_25
    const/16 v0, 0x10

    :goto_27
    or-int/2addr v0, v2

    .line 3507
    iput v0, v1, Landroid/content/res/Configuration;->uiMode:I

    .line 3508
    invoke-virtual {p0, v1}, Landroid/content/Context;->createConfigurationContext(Landroid/content/res/Configuration;)Landroid/content/Context;

    move-result-object p0
    :try_end_2e
    .catchall {:try_start_4 .. :try_end_2e} :catchall_2f

    return-object p0

    :catchall_2f
    move-exception v0

    .line 3510
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "wrapUiMode failed: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    return-object p0
.end method

.method private static writePrefInt(Landroid/content/Context;Ljava/lang/String;I)V
    .registers 12

    .line 2166
    :try_start_0
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->accentContext(Landroid/content/Context;)Landroid/content/Context;

    move-result-object v0

    if-nez v0, :cond_7

    return-void

    .line 2170
    :cond_7
    const-class v1, Lorg/vekendian/nexus/modules/NexusHost;

    monitor-enter v1
    :try_end_a
    .catchall {:try_start_0 .. :try_end_a} :catchall_f2

    .line 2171
    :try_start_a
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->prefFile(Landroid/content/Context;)Ljava/util/Map;

    move-result-object p0

    .line 2172
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {p0, p1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2173
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->prefStateFile(Landroid/content/Context;)Ljava/io/File;

    move-result-object v2

    .line 2174
    new-instance v3, Ljava/io/File;

    .line 2175
    invoke-virtual {v2}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, ".tmp"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v3, v4, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 2176
    new-instance v4, Ljava/io/BufferedWriter;

    new-instance v5, Ljava/io/FileWriter;

    invoke-direct {v5, v3}, Ljava/io/FileWriter;-><init>(Ljava/io/File;)V

    invoke-direct {v4, v5}, Ljava/io/BufferedWriter;-><init>(Ljava/io/Writer;)V

    .line 2178
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_49
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_7c

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/Map$Entry;

    .line 2179
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v8, "="

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v6, "\n"

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Ljava/io/BufferedWriter;->write(Ljava/lang/String;)V

    goto :goto_49

    .line 2181
    :cond_7c
    invoke-virtual {v4}, Ljava/io/BufferedWriter;->close()V

    .line 2182
    invoke-virtual {v3, v2}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    move-result v4

    if-nez v4, :cond_d0

    .line 2185
    new-instance v4, Ljava/io/BufferedWriter;

    new-instance v5, Ljava/io/FileWriter;

    invoke-direct {v5, v2}, Ljava/io/FileWriter;-><init>(Ljava/io/File;)V

    invoke-direct {v4, v5}, Ljava/io/BufferedWriter;-><init>(Ljava/io/Writer;)V

    .line 2187
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_97
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_ca

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    .line 2188
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, "="

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, "\n"

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v4, v2}, Ljava/io/BufferedWriter;->write(Ljava/lang/String;)V

    goto :goto_97

    .line 2190
    :cond_ca
    invoke-virtual {v4}, Ljava/io/BufferedWriter;->close()V

    .line 2191
    invoke-virtual {v3}, Ljava/io/File;->delete()Z

    .line 2193
    :cond_d0
    monitor-exit v1
    :try_end_d1
    .catchall {:try_start_a .. :try_end_d1} :catchall_ef

    :try_start_d1
    const-string p0, "nexus_ui"

    const/4 v1, 0x0

    .line 2195
    invoke-virtual {v0, p0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    .line 2196
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0, p1, p2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    const-string p0, "ui_mode"

    .line 2197
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_10b

    .line 2198
    invoke-static {p2}, Lorg/vekendian/nexus/modules/NexusHost;->syncLaBConfig(I)V
    :try_end_ee
    .catchall {:try_start_d1 .. :try_end_ee} :catchall_f2

    goto :goto_10b

    :catchall_ef
    move-exception p0

    .line 2193
    :try_start_f0
    monitor-exit v1
    :try_end_f1
    .catchall {:try_start_f0 .. :try_end_f1} :catchall_ef

    :try_start_f1
    throw p0
    :try_end_f2
    .catchall {:try_start_f1 .. :try_end_f2} :catchall_f2

    :catchall_f2
    move-exception p0

    .line 2201
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p2, "writePrefInt failed: "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_10b
    :goto_10b
    return-void
.end method

.method public static x64Color()I
    .registers 3

    .line 760
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->app:Landroid/content/Context;

    if-eqz v0, :cond_5

    goto :goto_7

    :cond_5
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->activity:Landroid/app/Activity;

    :goto_7
    const/16 v1, -0x388d

    if-nez v0, :cond_c

    goto :goto_16

    .line 762
    :cond_c
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->wrapUiMode(Landroid/content/Context;)Landroid/content/Context;

    move-result-object v0

    const-string v2, "nexus_x64"

    invoke-static {v0, v2, v1}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v1

    :goto_16
    return v1
.end method

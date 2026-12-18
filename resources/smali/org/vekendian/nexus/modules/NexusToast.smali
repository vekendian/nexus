.class public final Lorg/vekendian/nexus/modules/NexusToast;
.super Ljava/lang/Object;
.source "NexusToast.java"


# static fields
.field public static final ERROR:I = 0x2

.field private static final LONG_MS:J = 0xa28L

.field public static final NEUTRAL:I = 0x0

.field public static final OK:I = 0x1

.field private static final SHORT_MS:J = 0x640L

.field private static current:Landroid/view/View;

.field private static currentDismiss:Ljava/lang/Runnable;

.field private static currentHandler:Landroid/os/Handler;


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 51
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic access$000(Landroid/content/Context;Ljava/lang/String;IJ)V
    .registers 5

    .line 32
    invoke-static {p0, p1, p2, p3, p4}, Lorg/vekendian/nexus/modules/NexusToast;->present(Landroid/content/Context;Ljava/lang/String;IJ)V

    return-void
.end method

.method static synthetic access$100(Landroid/view/View;Landroid/view/WindowManager;)V
    .registers 2

    .line 32
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusToast;->dismissWithAnimation(Landroid/view/View;Landroid/view/WindowManager;)V

    return-void
.end method

.method static synthetic access$200()Landroid/view/View;
    .registers 1

    .line 32
    sget-object v0, Lorg/vekendian/nexus/modules/NexusToast;->current:Landroid/view/View;

    return-object v0
.end method

.method static synthetic access$202(Landroid/view/View;)Landroid/view/View;
    .registers 1

    .line 32
    sput-object p0, Lorg/vekendian/nexus/modules/NexusToast;->current:Landroid/view/View;

    return-object p0
.end method

.method static synthetic access$302(Landroid/os/Handler;)Landroid/os/Handler;
    .registers 1

    .line 32
    sput-object p0, Lorg/vekendian/nexus/modules/NexusToast;->currentHandler:Landroid/os/Handler;

    return-object p0
.end method

.method static synthetic access$402(Ljava/lang/Runnable;)Ljava/lang/Runnable;
    .registers 1

    .line 32
    sput-object p0, Lorg/vekendian/nexus/modules/NexusToast;->currentDismiss:Ljava/lang/Runnable;

    return-object p0
.end method

.method private static build(Landroid/content/Context;Ljava/lang/String;I)Landroid/view/View;
    .registers 9

    .line 185
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v1, 0x0

    .line 186
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v1, 0x10

    .line 187
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    const-string v2, "nexus_bg_toast"

    const-string v3, "drawable"

    .line 188
    invoke-static {p0, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v2

    if-eqz v2, :cond_1b

    .line 190
    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setBackgroundResource(I)V

    .line 192
    :cond_1b
    invoke-static {p0, v1}, Lorg/vekendian/nexus/modules/NexusToast;->dp(Landroid/content/Context;I)I

    move-result v1

    const/16 v2, 0xc

    invoke-static {p0, v2}, Lorg/vekendian/nexus/modules/NexusToast;->dp(Landroid/content/Context;I)I

    move-result v3

    const/16 v4, 0x14

    invoke-static {p0, v4}, Lorg/vekendian/nexus/modules/NexusToast;->dp(Landroid/content/Context;I)I

    move-result v4

    .line 193
    invoke-static {p0, v2}, Lorg/vekendian/nexus/modules/NexusToast;->dp(Landroid/content/Context;I)I

    move-result v5

    .line 192
    invoke-virtual {v0, v1, v3, v4, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 195
    new-instance v1, Landroid/view/View;

    invoke-direct {v1, p0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 196
    new-instance v3, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v3}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    const/4 v4, 0x1

    .line 197
    invoke-virtual {v3, v4}, Landroid/graphics/drawable/GradientDrawable;->setShape(I)V

    .line 198
    invoke-static {p0, p2}, Lorg/vekendian/nexus/modules/NexusToast;->dotColor(Landroid/content/Context;I)I

    move-result p2

    invoke-virtual {v3, p2}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 199
    invoke-virtual {v1, v3}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 200
    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v3, 0x8

    .line 201
    invoke-static {p0, v3}, Lorg/vekendian/nexus/modules/NexusToast;->dp(Landroid/content/Context;I)I

    move-result v4

    invoke-static {p0, v3}, Lorg/vekendian/nexus/modules/NexusToast;->dp(Landroid/content/Context;I)I

    move-result v3

    invoke-direct {p2, v4, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 202
    invoke-static {p0, v2}, Lorg/vekendian/nexus/modules/NexusToast;->dp(Landroid/content/Context;I)I

    move-result v2

    iput v2, p2, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 203
    invoke-virtual {v0, v1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 205
    new-instance p2, Landroid/widget/TextView;

    invoke-direct {p2, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 206
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string p1, "nexus_text"

    const-string v1, "color"

    .line 209
    invoke-static {p0, p1, v1}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    const/4 v1, -0x1

    if-eqz p1, :cond_7d

    .line 213
    :try_start_75
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, p1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1
    :try_end_7d
    .catchall {:try_start_75 .. :try_end_7d} :catchall_7d

    .line 218
    :catchall_7d
    :cond_7d
    invoke-virtual {p2, v1}, Landroid/widget/TextView;->setTextColor(I)V

    const/high16 p1, 0x41600000    # 14.0f

    .line 219
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setTextSize(F)V

    const/16 p1, 0x118

    .line 220
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusToast;->dp(Landroid/content/Context;I)I

    move-result p1

    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setMaxWidth(I)V

    .line 221
    invoke-virtual {v0, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 223
    new-instance p1, Landroid/widget/FrameLayout;

    invoke-direct {p1, p0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 224
    invoke-virtual {p1, v0}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    return-object p1
.end method

.method private static dismissCurrent(Landroid/view/WindowManager;)V
    .registers 3

    .line 149
    sget-object v0, Lorg/vekendian/nexus/modules/NexusToast;->currentHandler:Landroid/os/Handler;

    if-eqz v0, :cond_b

    sget-object v1, Lorg/vekendian/nexus/modules/NexusToast;->currentDismiss:Ljava/lang/Runnable;

    if-eqz v1, :cond_b

    .line 150
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 152
    :cond_b
    sget-object v0, Lorg/vekendian/nexus/modules/NexusToast;->current:Landroid/view/View;

    if-eqz v0, :cond_12

    .line 154
    :try_start_f
    invoke-interface {p0, v0}, Landroid/view/WindowManager;->removeView(Landroid/view/View;)V
    :try_end_12
    .catchall {:try_start_f .. :try_end_12} :catchall_12

    :catchall_12
    :cond_12
    const/4 p0, 0x0

    .line 157
    sput-object p0, Lorg/vekendian/nexus/modules/NexusToast;->current:Landroid/view/View;

    .line 158
    sput-object p0, Lorg/vekendian/nexus/modules/NexusToast;->currentHandler:Landroid/os/Handler;

    .line 159
    sput-object p0, Lorg/vekendian/nexus/modules/NexusToast;->currentDismiss:Ljava/lang/Runnable;

    return-void
.end method

.method private static dismissWithAnimation(Landroid/view/View;Landroid/view/WindowManager;)V
    .registers 5

    if-eqz p0, :cond_40

    if-nez p1, :cond_5

    goto :goto_40

    .line 164
    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    .line 165
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const/16 v2, 0x64

    invoke-static {v1, v2}, Lorg/vekendian/nexus/modules/NexusToast;->dp(Landroid/content/Context;I)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    const/4 v1, 0x0

    .line 166
    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    .line 167
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const/16 v2, 0x96

    invoke-static {v1, v2}, Lorg/vekendian/nexus/modules/NexusAnim;->durationMs(Landroid/content/Context;I)J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    new-instance v1, Landroid/view/animation/AccelerateInterpolator;

    invoke-direct {v1}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    .line 168
    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    new-instance v1, Lorg/vekendian/nexus/modules/NexusToast$3;

    invoke-direct {v1, p1, p0}, Lorg/vekendian/nexus/modules/NexusToast$3;-><init>(Landroid/view/WindowManager;Landroid/view/View;)V

    .line 169
    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->withEndAction(Ljava/lang/Runnable;)Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    .line 181
    invoke-virtual {p0}, Landroid/view/ViewPropertyAnimator;->start()V

    :cond_40
    :goto_40
    return-void
.end method

.method private static dotColor(Landroid/content/Context;I)I
    .registers 6

    const/4 v0, 0x2

    const/4 v1, 0x1

    if-eq p1, v1, :cond_b

    if-eq p1, v0, :cond_b

    .line 236
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->accentColor(Landroid/content/Context;)I

    move-result p0

    return p0

    :cond_b
    if-ne p1, v1, :cond_10

    const-string v2, "nexus_ok"

    goto :goto_12

    :cond_10
    const-string v2, "nexus_bad"

    :goto_12
    const-string v3, "color"

    .line 239
    invoke-static {p0, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v2

    if-eqz v2, :cond_24

    .line 242
    :try_start_1a
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result p0
    :try_end_22
    .catchall {:try_start_1a .. :try_end_22} :catchall_23

    return p0

    :catchall_23
    nop

    :cond_24
    if-ne p1, v1, :cond_2a

    const p0, -0xb52180

    goto :goto_33

    :cond_2a
    if-ne p1, v0, :cond_30

    const p0, -0xa3a4

    goto :goto_33

    :cond_30
    const p0, -0x8600

    :goto_33
    return p0
.end method

.method private static dp(Landroid/content/Context;I)I
    .registers 2

    int-to-float p1, p1

    .line 258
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

.method private static overlayType()I
    .registers 2

    .line 251
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_9

    const/16 v0, 0x7f6

    return v0

    :cond_9
    const/16 v0, 0x7d2

    return v0
.end method

.method private static present(Landroid/content/Context;Ljava/lang/String;IJ)V
    .registers 12

    .line 96
    :try_start_0
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->wrapUiMode(Landroid/content/Context;)Landroid/content/Context;

    move-result-object p0

    if-nez p0, :cond_7

    return-void

    :cond_7
    const-string v0, "window"

    .line 100
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/WindowManager;

    if-nez v0, :cond_12

    return-void

    .line 105
    :cond_12
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusToast;->dismissCurrent(Landroid/view/WindowManager;)V

    .line 106
    invoke-static {p0, p1, p2}, Lorg/vekendian/nexus/modules/NexusToast;->build(Landroid/content/Context;Ljava/lang/String;I)Landroid/view/View;

    move-result-object p1

    .line 107
    new-instance p2, Landroid/view/WindowManager$LayoutParams;

    const/4 v2, -0x2

    const/4 v3, -0x2

    .line 110
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusToast;->overlayType()I

    move-result v4

    const/16 v5, 0x18

    const/4 v6, -0x3

    move-object v1, p2

    invoke-direct/range {v1 .. v6}, Landroid/view/WindowManager$LayoutParams;-><init>(IIIII)V

    const/16 v1, 0x51

    .line 114
    iput v1, p2, Landroid/view/WindowManager$LayoutParams;->gravity:I

    const/16 v1, 0x68

    .line 115
    invoke-static {p0, v1}, Lorg/vekendian/nexus/modules/NexusToast;->dp(Landroid/content/Context;I)I

    move-result v1

    neg-int v1, v1

    iput v1, p2, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 116
    invoke-interface {v0, p1, p2}, Landroid/view/WindowManager;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    const/16 p2, 0x64

    .line 119
    invoke-static {p0, p2}, Lorg/vekendian/nexus/modules/NexusToast;->dp(Landroid/content/Context;I)I

    move-result p2

    int-to-float p2, p2

    invoke-virtual {p1, p2}, Landroid/view/View;->setTranslationY(F)V

    const/4 p2, 0x0

    .line 120
    invoke-virtual {p1, p2}, Landroid/view/View;->setAlpha(F)V

    .line 121
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    .line 122
    invoke-virtual {v1, p2}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p2

    const/high16 v1, 0x3f800000    # 1.0f

    .line 123
    invoke-virtual {p2, v1}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p2

    const/16 v1, 0xdc

    .line 124
    invoke-static {p0, v1}, Lorg/vekendian/nexus/modules/NexusAnim;->durationMs(Landroid/content/Context;I)J

    move-result-wide v1

    invoke-virtual {p2, v1, v2}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    .line 125
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusAnim;->emphasized()Landroid/view/animation/PathInterpolator;

    move-result-object p2

    invoke-virtual {p0, p2}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    .line 126
    invoke-virtual {p0}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 132
    new-instance p0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p2

    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 133
    new-instance p2, Lorg/vekendian/nexus/modules/NexusToast$2;

    invoke-direct {p2, p1, v0}, Lorg/vekendian/nexus/modules/NexusToast$2;-><init>(Landroid/view/View;Landroid/view/WindowManager;)V

    .line 138
    sput-object p1, Lorg/vekendian/nexus/modules/NexusToast;->current:Landroid/view/View;

    .line 139
    sput-object p0, Lorg/vekendian/nexus/modules/NexusToast;->currentHandler:Landroid/os/Handler;

    .line 140
    sput-object p2, Lorg/vekendian/nexus/modules/NexusToast;->currentDismiss:Ljava/lang/Runnable;

    .line 141
    invoke-virtual {p0, p2, p3, p4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_80
    .catchall {:try_start_0 .. :try_end_80} :catchall_81

    goto :goto_9a

    :catchall_81
    move-exception p0

    .line 143
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p2, "toast failed: "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :goto_9a
    return-void
.end method

.method public static show(Landroid/content/Context;Ljava/lang/String;I)V
    .registers 5

    if-eqz p0, :cond_15

    if-eqz p1, :cond_15

    .line 55
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_b

    goto :goto_15

    :cond_b
    if-nez p2, :cond_10

    const-wide/16 v0, 0x640

    goto :goto_12

    :cond_10
    const-wide/16 v0, 0xa28

    .line 58
    :goto_12
    invoke-static {p0, p1, p2, v0, v1}, Lorg/vekendian/nexus/modules/NexusToast;->showTimed(Landroid/content/Context;Ljava/lang/String;IJ)V

    :cond_15
    :goto_15
    return-void
.end method

.method public static showText(Landroid/content/Context;Ljava/lang/String;I)V
    .registers 6

    if-eqz p0, :cond_16

    if-eqz p1, :cond_16

    .line 68
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_b

    goto :goto_16

    :cond_b
    const/4 v0, 0x0

    if-eqz p2, :cond_11

    const-wide/16 v1, 0xa28

    goto :goto_13

    :cond_11
    const-wide/16 v1, 0x640

    .line 71
    :goto_13
    invoke-static {p0, p1, v0, v1, v2}, Lorg/vekendian/nexus/modules/NexusToast;->showTimed(Landroid/content/Context;Ljava/lang/String;IJ)V

    :cond_16
    :goto_16
    return-void
.end method

.method private static showTimed(Landroid/content/Context;Ljava/lang/String;IJ)V
    .registers 12

    if-eqz p0, :cond_2b

    if-eqz p1, :cond_2b

    .line 77
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_b

    goto :goto_2b

    .line 80
    :cond_b
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_15

    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object p0

    :cond_15
    move-object v1, p0

    .line 83
    new-instance p0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p0, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v6, Lorg/vekendian/nexus/modules/NexusToast$1;

    move-object v0, v6

    move-object v2, p1

    move v3, p2

    move-wide v4, p3

    invoke-direct/range {v0 .. v5}, Lorg/vekendian/nexus/modules/NexusToast$1;-><init>(Landroid/content/Context;Ljava/lang/String;IJ)V

    invoke-virtual {p0, v6}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_2b
    :goto_2b
    return-void
.end method

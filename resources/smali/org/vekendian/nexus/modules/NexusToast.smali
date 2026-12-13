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

.method static synthetic access$000(Landroid/content/Context;Ljava/lang/String;I)V
    .registers 3

    .line 32
    invoke-static {p0, p1, p2}, Lorg/vekendian/nexus/modules/NexusToast;->present(Landroid/content/Context;Ljava/lang/String;I)V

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

    .line 153
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v1, 0x0

    .line 154
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v1, 0x10

    .line 155
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 156
    const-string v2, "nexus_bg_toast"

    const-string v3, "drawable"

    invoke-static {p0, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v2

    if-eqz v2, :cond_1b

    .line 158
    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setBackgroundResource(I)V

    .line 160
    :cond_1b
    invoke-static {p0, v1}, Lorg/vekendian/nexus/modules/NexusToast;->dp(Landroid/content/Context;I)I

    move-result v1

    const/16 v2, 0xc

    invoke-static {p0, v2}, Lorg/vekendian/nexus/modules/NexusToast;->dp(Landroid/content/Context;I)I

    move-result v3

    const/16 v4, 0x14

    invoke-static {p0, v4}, Lorg/vekendian/nexus/modules/NexusToast;->dp(Landroid/content/Context;I)I

    move-result v4

    .line 161
    invoke-static {p0, v2}, Lorg/vekendian/nexus/modules/NexusToast;->dp(Landroid/content/Context;I)I

    move-result v5

    .line 160
    invoke-virtual {v0, v1, v3, v4, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 163
    new-instance v1, Landroid/view/View;

    invoke-direct {v1, p0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 164
    new-instance v3, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v3}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    const/4 v4, 0x1

    .line 165
    invoke-virtual {v3, v4}, Landroid/graphics/drawable/GradientDrawable;->setShape(I)V

    .line 166
    invoke-static {p0, p2}, Lorg/vekendian/nexus/modules/NexusToast;->dotColor(Landroid/content/Context;I)I

    move-result p2

    invoke-virtual {v3, p2}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 167
    invoke-virtual {v1, v3}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 168
    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v3, 0x8

    .line 169
    invoke-static {p0, v3}, Lorg/vekendian/nexus/modules/NexusToast;->dp(Landroid/content/Context;I)I

    move-result v4

    invoke-static {p0, v3}, Lorg/vekendian/nexus/modules/NexusToast;->dp(Landroid/content/Context;I)I

    move-result v3

    invoke-direct {p2, v4, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 170
    invoke-static {p0, v2}, Lorg/vekendian/nexus/modules/NexusToast;->dp(Landroid/content/Context;I)I

    move-result v2

    iput v2, p2, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 171
    invoke-virtual {v0, v1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 173
    new-instance p2, Landroid/widget/TextView;

    invoke-direct {p2, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 174
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 177
    const-string p1, "nexus_text"

    const-string v1, "color"

    invoke-static {p0, p1, v1}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-eqz p1, :cond_7d

    .line 181
    :try_start_74
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, p1}, Landroid/content/res/Resources;->getColor(I)I

    move-result p1
    :try_end_7c
    .catchall {:try_start_74 .. :try_end_7c} :catchall_7d

    goto :goto_7e

    :catchall_7d
    :cond_7d
    const/4 p1, -0x1

    .line 186
    :goto_7e
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setTextColor(I)V

    const/high16 p1, 0x41600000    # 14.0f

    .line 187
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setTextSize(F)V

    const/16 p1, 0x118

    .line 188
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusToast;->dp(Landroid/content/Context;I)I

    move-result p1

    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setMaxWidth(I)V

    .line 189
    invoke-virtual {v0, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 191
    new-instance p1, Landroid/widget/FrameLayout;

    invoke-direct {p1, p0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 192
    invoke-virtual {p1, v0}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    return-object p1
.end method

.method private static dismissCurrent(Landroid/view/WindowManager;)V
    .registers 3

    .line 117
    sget-object v0, Lorg/vekendian/nexus/modules/NexusToast;->currentHandler:Landroid/os/Handler;

    if-eqz v0, :cond_b

    sget-object v1, Lorg/vekendian/nexus/modules/NexusToast;->currentDismiss:Ljava/lang/Runnable;

    if-eqz v1, :cond_b

    .line 118
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 120
    :cond_b
    sget-object v0, Lorg/vekendian/nexus/modules/NexusToast;->current:Landroid/view/View;

    if-eqz v0, :cond_12

    .line 122
    :try_start_f
    invoke-interface {p0, v0}, Landroid/view/WindowManager;->removeView(Landroid/view/View;)V
    :try_end_12
    .catchall {:try_start_f .. :try_end_12} :catchall_12

    :catchall_12
    :cond_12
    const/4 p0, 0x0

    .line 125
    sput-object p0, Lorg/vekendian/nexus/modules/NexusToast;->current:Landroid/view/View;

    .line 126
    sput-object p0, Lorg/vekendian/nexus/modules/NexusToast;->currentHandler:Landroid/os/Handler;

    .line 127
    sput-object p0, Lorg/vekendian/nexus/modules/NexusToast;->currentDismiss:Ljava/lang/Runnable;

    return-void
.end method

.method private static dismissWithAnimation(Landroid/view/View;Landroid/view/WindowManager;)V
    .registers 5

    if-eqz p0, :cond_40

    if-nez p1, :cond_5

    goto :goto_40

    .line 132
    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    .line 133
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const/16 v2, 0x64

    invoke-static {v1, v2}, Lorg/vekendian/nexus/modules/NexusToast;->dp(Landroid/content/Context;I)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    const/4 v1, 0x0

    .line 134
    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    .line 135
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const/16 v2, 0x96

    invoke-static {v1, v2}, Lorg/vekendian/nexus/modules/NexusAnim;->durationMs(Landroid/content/Context;I)J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    new-instance v1, Landroid/view/animation/AccelerateInterpolator;

    invoke-direct {v1}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    .line 136
    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    new-instance v1, Lorg/vekendian/nexus/modules/NexusToast$3;

    invoke-direct {v1, p1, p0}, Lorg/vekendian/nexus/modules/NexusToast$3;-><init>(Landroid/view/WindowManager;Landroid/view/View;)V

    .line 137
    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->withEndAction(Ljava/lang/Runnable;)Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    .line 149
    invoke-virtual {p0}, Landroid/view/ViewPropertyAnimator;->start()V

    :cond_40
    :goto_40
    return-void
.end method

.method private static dotColor(Landroid/content/Context;I)I
    .registers 6

    const/4 v0, 0x2

    const/4 v1, 0x1

    if-ne p1, v1, :cond_7

    .line 203
    const-string v2, "nexus_ok"

    goto :goto_e

    :cond_7
    if-ne p1, v0, :cond_c

    const-string v2, "nexus_bad"

    goto :goto_e

    .line 204
    :cond_c
    const-string v2, "nexus_orange"

    .line 205
    :goto_e
    const-string v3, "color"

    invoke-static {p0, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v2

    if-eqz v2, :cond_20

    .line 208
    :try_start_16
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result p0
    :try_end_1e
    .catchall {:try_start_16 .. :try_end_1e} :catchall_1f

    return p0

    :catchall_1f
    nop

    :cond_20
    if-ne p1, v1, :cond_26

    const p0, -0xb52180

    goto :goto_2f

    :cond_26
    if-ne p1, v0, :cond_2c

    const p0, -0xa3a4

    goto :goto_2f

    :cond_2c
    const p0, -0x8600

    :goto_2f
    return p0
.end method

.method private static dp(Landroid/content/Context;I)I
    .registers 2

    int-to-float p1, p1

    .line 224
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

    .line 217
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_9

    const/16 v0, 0x7f6

    return v0

    :cond_9
    const/16 v0, 0x7d2

    return v0
.end method

.method private static present(Landroid/content/Context;Ljava/lang/String;I)V
    .registers 10

    .line 68
    :try_start_0
    const-string v0, "window"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/WindowManager;

    if-nez v0, :cond_b

    return-void

    .line 73
    :cond_b
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusToast;->dismissCurrent(Landroid/view/WindowManager;)V

    .line 74
    invoke-static {p0, p1, p2}, Lorg/vekendian/nexus/modules/NexusToast;->build(Landroid/content/Context;Ljava/lang/String;I)Landroid/view/View;

    move-result-object p1

    .line 75
    new-instance v1, Landroid/view/WindowManager$LayoutParams;

    .line 78
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusToast;->overlayType()I

    move-result v4

    const/16 v5, 0x18

    const/4 v6, -0x3

    const/4 v2, -0x2

    const/4 v3, -0x2

    invoke-direct/range {v1 .. v6}, Landroid/view/WindowManager$LayoutParams;-><init>(IIIII)V

    const/16 v2, 0x51

    .line 82
    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->gravity:I

    const/16 v2, 0x68

    .line 83
    invoke-static {p0, v2}, Lorg/vekendian/nexus/modules/NexusToast;->dp(Landroid/content/Context;I)I

    move-result v2

    neg-int v2, v2

    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 84
    invoke-interface {v0, p1, v1}, Landroid/view/WindowManager;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    const/16 v1, 0x64

    .line 87
    invoke-static {p0, v1}, Lorg/vekendian/nexus/modules/NexusToast;->dp(Landroid/content/Context;I)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p1, v1}, Landroid/view/View;->setTranslationY(F)V

    const/4 v1, 0x0

    .line 88
    invoke-virtual {p1, v1}, Landroid/view/View;->setAlpha(F)V

    .line 89
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    .line 90
    invoke-virtual {v2, v1}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    const/high16 v2, 0x3f800000    # 1.0f

    .line 91
    invoke-virtual {v1, v2}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    const/16 v2, 0xdc

    .line 92
    invoke-static {p0, v2}, Lorg/vekendian/nexus/modules/NexusAnim;->durationMs(Landroid/content/Context;I)J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    .line 93
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusAnim;->emphasized()Landroid/view/animation/PathInterpolator;

    move-result-object v1

    invoke-virtual {p0, v1}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    .line 94
    invoke-virtual {p0}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 100
    new-instance p0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {p0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 101
    new-instance v1, Lorg/vekendian/nexus/modules/NexusToast$2;

    invoke-direct {v1, p1, v0}, Lorg/vekendian/nexus/modules/NexusToast$2;-><init>(Landroid/view/View;Landroid/view/WindowManager;)V

    .line 106
    sput-object p1, Lorg/vekendian/nexus/modules/NexusToast;->current:Landroid/view/View;

    .line 107
    sput-object p0, Lorg/vekendian/nexus/modules/NexusToast;->currentHandler:Landroid/os/Handler;

    .line 108
    sput-object v1, Lorg/vekendian/nexus/modules/NexusToast;->currentDismiss:Ljava/lang/Runnable;

    if-nez p2, :cond_7a

    const-wide/16 p1, 0x640

    goto :goto_7c

    :cond_7a
    const-wide/16 p1, 0xa28

    .line 109
    :goto_7c
    invoke-virtual {p0, v1, p1, p2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_7f
    .catchall {:try_start_0 .. :try_end_7f} :catchall_80

    return-void

    :catchall_80
    move-exception v0

    move-object p0, v0

    .line 111
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "toast failed: "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    return-void
.end method

.method public static show(Landroid/content/Context;Ljava/lang/String;I)V
    .registers 5

    if-eqz p0, :cond_26

    if-eqz p1, :cond_26

    .line 55
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_b

    goto :goto_26

    .line 58
    :cond_b
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_15

    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object p0

    .line 59
    :cond_15
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v1, Lorg/vekendian/nexus/modules/NexusToast$1;

    invoke-direct {v1, p0, p1, p2}, Lorg/vekendian/nexus/modules/NexusToast$1;-><init>(Landroid/content/Context;Ljava/lang/String;I)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_26
    :goto_26
    return-void
.end method

.class public final Lorg/vekendian/nexus/modules/NexusAnim;
.super Ljava/lang/Object;
.source "NexusAnim.java"


# static fields
.field public static final MEDIUM_MS:I = 0xdc

.field public static final MICRO_MS:I = 0x50

.field public static final SHORT_MS:I = 0x96


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 28
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static durationMs(Landroid/content/Context;I)J
    .registers 4

    int-to-long v0, p1

    .line 61
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusAnim;->scaleOf(Landroid/content/Context;)F

    move-result p0

    invoke-static {v0, v1, p0}, Lorg/vekendian/nexus/modules/NexusAnim;->scaledDuration(JF)J

    move-result-wide p0

    return-wide p0
.end method

.method public static emphasized()Landroid/view/animation/PathInterpolator;
    .registers 4

    .line 33
    new-instance v0, Landroid/view/animation/PathInterpolator;

    const/4 v1, 0x0

    const/high16 v2, 0x3f800000    # 1.0f

    const v3, 0x3e4ccccd    # 0.2f

    invoke-direct {v0, v3, v1, v1, v2}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    return-object v0
.end method

.method public static fadeIn(Landroid/view/View;Landroid/content/Context;II)V
    .registers 10

    if-nez p0, :cond_3

    return-void

    .line 69
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 70
    invoke-static {p1, p2}, Lorg/vekendian/nexus/modules/NexusAnim;->durationMs(Landroid/content/Context;I)J

    move-result-wide v0

    const-wide/16 v2, 0x0

    const/high16 p2, 0x3f800000    # 1.0f

    const/4 v4, 0x0

    cmp-long v5, v0, v2

    if-gtz v5, :cond_1e

    .line 72
    invoke-virtual {p0, p2}, Landroid/view/View;->setAlpha(F)V

    .line 73
    invoke-virtual {p0, v4}, Landroid/view/View;->setTranslationY(F)V

    return-void

    :cond_1e
    int-to-float p3, p3

    .line 76
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    mul-float p3, p3, p1

    .line 77
    invoke-virtual {p0, v4}, Landroid/view/View;->setAlpha(F)V

    .line 78
    invoke-virtual {p0, p3}, Landroid/view/View;->setTranslationY(F)V

    .line 79
    invoke-virtual {p0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    .line 80
    invoke-virtual {p0, p2}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    .line 81
    invoke-virtual {p0, v4}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    .line 82
    invoke-virtual {p0, v0, v1}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    .line 83
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusAnim;->emphasized()Landroid/view/animation/PathInterpolator;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    .line 84
    invoke-virtual {p0}, Landroid/view/ViewPropertyAnimator;->start()V

    return-void
.end method

.method public static fadeOutHide(Landroid/view/View;Landroid/content/Context;I)V
    .registers 6

    if-nez p0, :cond_3

    return-void

    .line 92
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 93
    invoke-static {p1, p2}, Lorg/vekendian/nexus/modules/NexusAnim;->durationMs(Landroid/content/Context;I)J

    move-result-wide p1

    const-wide/16 v0, 0x0

    cmp-long v2, p1, v0

    if-gtz v2, :cond_1f

    const/high16 p1, 0x3f800000    # 1.0f

    .line 95
    invoke-virtual {p0, p1}, Landroid/view/View;->setAlpha(F)V

    const/16 p1, 0x8

    .line 96
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    return-void

    .line 99
    :cond_1f
    invoke-virtual {p0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    const/4 v1, 0x0

    .line 100
    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    .line 101
    invoke-virtual {v0, p1, p2}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    .line 102
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusAnim;->emphasized()Landroid/view/animation/PathInterpolator;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    new-instance p2, Lorg/vekendian/nexus/modules/NexusAnim$1;

    invoke-direct {p2, p0}, Lorg/vekendian/nexus/modules/NexusAnim$1;-><init>(Landroid/view/View;)V

    .line 103
    invoke-virtual {p1, p2}, Landroid/view/ViewPropertyAnimator;->withEndAction(Ljava/lang/Runnable;)Landroid/view/ViewPropertyAnimator;

    move-result-object p0

    .line 109
    invoke-virtual {p0}, Landroid/view/ViewPropertyAnimator;->start()V

    return-void
.end method

.method public static scaleOf(Landroid/content/Context;)F
    .registers 3

    const/high16 v0, 0x3f800000    # 1.0f

    .line 52
    :try_start_2
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p0

    const-string v1, "animator_duration_scale"

    invoke-static {p0, v1, v0}, Landroid/provider/Settings$Global;->getFloat(Landroid/content/ContentResolver;Ljava/lang/String;F)F

    move-result p0
    :try_end_c
    .catchall {:try_start_2 .. :try_end_c} :catchall_d

    return p0

    :catchall_d
    return v0
.end method

.method public static scaledDuration(JF)J
    .registers 6

    const-wide/16 v0, 0x0

    cmp-long v2, p0, v0

    if-lez v2, :cond_1b

    const/4 v2, 0x0

    cmpg-float v2, p2, v2

    if-gtz v2, :cond_c

    goto :goto_1b

    :cond_c
    long-to-float p0, p0

    mul-float p0, p0, p2

    .line 45
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    move-result p0

    int-to-long p0, p0

    const-wide/16 v0, 0x258

    .line 46
    invoke-static {p0, p1, v0, v1}, Ljava/lang/Math;->min(JJ)J

    move-result-wide p0

    return-wide p0

    :cond_1b
    :goto_1b
    return-wide v0
.end method

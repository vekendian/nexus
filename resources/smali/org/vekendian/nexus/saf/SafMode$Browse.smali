.class final Lorg/vekendian/nexus/saf/SafMode$Browse;
.super Ljava/lang/Object;
.source "SafMode.java"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/vekendian/nexus/saf/SafMode;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "Browse"
.end annotation


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 513
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Lorg/vekendian/nexus/saf/SafMode$1;)V
    .registers 2

    .line 513
    invoke-direct {p0}, Lorg/vekendian/nexus/saf/SafMode$Browse;-><init>()V

    return-void
.end method


# virtual methods
.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .registers 6

    .line 515
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->access$300()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_8

    return v1

    .line 518
    :cond_8
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result p2

    const/4 v0, 0x1

    if-nez p2, :cond_13

    .line 520
    invoke-virtual {p1, v0}, Landroid/view/View;->setPressed(Z)V

    return v0

    :cond_13
    if-ne p2, v0, :cond_1c

    .line 524
    invoke-virtual {p1, v1}, Landroid/view/View;->setPressed(Z)V

    .line 525
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->access$400()V

    return v0

    :cond_1c
    const/4 v2, 0x3

    if-ne p2, v2, :cond_22

    .line 529
    invoke-virtual {p1, v1}, Landroid/view/View;->setPressed(Z)V

    :cond_22
    return v0
.end method

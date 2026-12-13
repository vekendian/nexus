.class final Lorg/vekendian/nexus/saf/Bold;
.super Ljava/lang/Object;
.source "Bold.java"


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 22
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static apply(Landroid/view/View;)V
    .registers 1

    .line 26
    invoke-static {p0}, Lorg/vekendian/nexus/saf/Bold;->walk(Landroid/view/View;)V

    return-void
.end method

.method private static walk(Landroid/view/View;)V
    .registers 4

    if-nez p0, :cond_3

    goto :goto_29

    .line 33
    :cond_3
    instance-of v0, p0, Landroid/widget/TextView;

    if-eqz v0, :cond_12

    .line 34
    move-object v0, p0

    check-cast v0, Landroid/widget/TextView;

    .line 35
    invoke-virtual {v0}, Landroid/widget/TextView;->getTypeface()Landroid/graphics/Typeface;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 37
    :cond_12
    instance-of v0, p0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_29

    .line 38
    check-cast p0, Landroid/view/ViewGroup;

    const/4 v0, 0x0

    .line 39
    :goto_19
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v1

    if-ge v0, v1, :cond_29

    .line 40
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    invoke-static {v1}, Lorg/vekendian/nexus/saf/Bold;->walk(Landroid/view/View;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_19

    :cond_29
    :goto_29
    return-void
.end method

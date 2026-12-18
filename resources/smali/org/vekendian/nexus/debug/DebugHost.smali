.class public final Lorg/vekendian/nexus/debug/DebugHost;
.super Ljava/lang/Object;
.source "DebugHost.java"


# static fields
.field private static currentContext:Landroid/content/Context;

.field private static currentPanel:Landroid/view/ViewGroup;


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 28
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static buildPanel(Landroid/view/ViewGroup;Landroid/content/Context;)V
    .registers 8

    .line 74
    invoke-virtual {p0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 75
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v1, 0x1

    .line 76
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 77
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    const/16 v2, 0x10

    .line 78
    invoke-static {p1, v2}, Lorg/vekendian/nexus/debug/DebugHost;->dp(Landroid/content/Context;I)I

    move-result v2

    .line 79
    invoke-virtual {v0, v2, v2, v2, v2}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 84
    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->wrapUiMode(Landroid/content/Context;)Landroid/content/Context;

    move-result-object v2

    .line 85
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v3

    iget v3, v3, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v3, v3, 0x30

    const/4 v4, 0x0

    const/16 v5, 0x20

    if-ne v3, v5, :cond_2e

    goto :goto_2f

    :cond_2e
    const/4 v1, 0x0

    :goto_2f
    if-eqz v1, :cond_35

    const v1, -0x575750

    goto :goto_38

    :cond_35
    const v1, -0xa3a19a

    :goto_38
    const-string v3, "nexus_text2"

    .line 88
    invoke-static {v2, v3, v1}, Lorg/vekendian/nexus/debug/DebugHost;->tok(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v1

    const-string v2, "nexus_str_debug_wip"

    const-string v3, "Work in progress \u2014 hardware watchpoints are not usable yet."

    .line 93
    invoke-static {p1, v2, v3}, Lorg/vekendian/nexus/debug/DebugHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/16 v3, 0xd

    invoke-static {p1, v2, v3, v1, v4}, Lorg/vekendian/nexus/debug/DebugHost;->infoLine(Landroid/content/Context;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 97
    new-instance v1, Landroid/widget/ScrollView;

    invoke-direct {v1, p1}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 98
    invoke-virtual {v1, v0}, Landroid/widget/ScrollView;->addView(Landroid/view/View;)V

    .line 99
    new-instance p1, Landroid/view/ViewGroup$LayoutParams;

    const/4 v0, -0x1

    invoke-direct {p1, v0, v0}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {p0, v1, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method private static dp(Landroid/content/Context;I)I
    .registers 2

    int-to-float p1, p1

    .line 122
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

.method private static infoLine(Landroid/content/Context;Ljava/lang/String;IIZ)Landroid/widget/TextView;
    .registers 6

    .line 106
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    if-nez p1, :cond_9

    const-string p1, ""

    .line 107
    :cond_9
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    int-to-float p1, p2

    .line 108
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 109
    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setTextColor(I)V

    const/16 p1, 0x11

    .line 110
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setGravity(I)V

    .line 111
    new-instance p1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 p2, -0x1

    const/4 p3, -0x2

    invoke-direct {p1, p2, p3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    if-eqz p4, :cond_29

    .line 115
    sget-object p1, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    :cond_29
    const/4 p1, 0x2

    .line 117
    invoke-static {p0, p1}, Lorg/vekendian/nexus/debug/DebugHost;->dp(Landroid/content/Context;I)I

    move-result p2

    invoke-static {p0, p1}, Lorg/vekendian/nexus/debug/DebugHost;->dp(Landroid/content/Context;I)I

    move-result p0

    const/4 p1, 0x0

    invoke-virtual {v0, p1, p2, p1, p0}, Landroid/widget/TextView;->setPadding(IIII)V

    return-object v0
.end method

.method public static onTabHidden()V
    .registers 0

    return-void
.end method

.method public static onTabShown(Landroid/view/View;)V
    .registers 4

    if-nez p0, :cond_3

    return-void

    .line 36
    :cond_3
    :try_start_3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    sput-object v0, Lorg/vekendian/nexus/debug/DebugHost;->currentContext:Landroid/content/Context;

    .line 37
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->applyAccentToTree(Landroid/view/View;)V

    .line 38
    sget-object v0, Lorg/vekendian/nexus/debug/DebugHost;->currentContext:Landroid/content/Context;

    const-string v1, "nexus_panel_debug"

    const-string v2, "id"

    invoke-static {v0, v1, v2}, Lorg/vekendian/nexus/debug/DebugHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    if-nez v0, :cond_1a

    const/4 p0, 0x0

    goto :goto_1e

    .line 39
    :cond_1a
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    .line 40
    :goto_1e
    instance-of v0, p0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_34

    .line 41
    check-cast p0, Landroid/view/ViewGroup;

    sput-object p0, Lorg/vekendian/nexus/debug/DebugHost;->currentPanel:Landroid/view/ViewGroup;

    .line 42
    sget-object v0, Lorg/vekendian/nexus/debug/DebugHost;->currentContext:Landroid/content/Context;

    invoke-static {p0, v0}, Lorg/vekendian/nexus/debug/DebugHost;->buildPanel(Landroid/view/ViewGroup;Landroid/content/Context;)V
    :try_end_2b
    .catchall {:try_start_3 .. :try_end_2b} :catchall_2c

    goto :goto_34

    :catchall_2c
    move-exception p0

    const-string v0, "NexusDebug"

    const-string v1, "onTabShown failed"

    .line 45
    invoke-static {v0, v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_34
    :goto_34
    return-void
.end method

.method private static resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I
    .registers 4

    .line 127
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    .line 128
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    .line 127
    invoke-virtual {v0, p1, p2, p0}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result p0
    :try_end_c
    .catchall {:try_start_0 .. :try_end_c} :catchall_d

    return p0

    :catchall_d
    const/4 p0, 0x0

    return p0
.end method

.method private static text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .registers 4

    const-string v0, "string"

    .line 135
    invoke-static {p0, p1, v0}, Lorg/vekendian/nexus/debug/DebugHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_9

    return-object p2

    .line 140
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

.method private static tok(Landroid/content/Context;Ljava/lang/String;I)I
    .registers 4

    const-string v0, "color"

    .line 62
    invoke-static {p0, p1, v0}, Lorg/vekendian/nexus/debug/DebugHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_9

    return p2

    .line 67
    :cond_9
    :try_start_9
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getColor(I)I

    move-result p0
    :try_end_11
    .catchall {:try_start_9 .. :try_end_11} :catchall_12

    return p0

    :catchall_12
    return p2
.end method

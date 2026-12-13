.class public final Lorg/vekendian/nexus/debug/DebugHost;
.super Ljava/lang/Object;
.source "DebugHost.java"


# static fields
.field private static currentContext:Landroid/content/Context;

.field private static currentPanel:Landroid/view/ViewGroup;


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 43
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic access$000()Landroid/content/Context;
    .registers 1

    .line 38
    sget-object v0, Lorg/vekendian/nexus/debug/DebugHost;->currentContext:Landroid/content/Context;

    return-object v0
.end method

.method static synthetic access$100()Landroid/view/ViewGroup;
    .registers 1

    .line 38
    sget-object v0, Lorg/vekendian/nexus/debug/DebugHost;->currentPanel:Landroid/view/ViewGroup;

    return-object v0
.end method

.method static synthetic access$200(Landroid/view/ViewGroup;Landroid/content/Context;)V
    .registers 2

    .line 38
    invoke-static {p0, p1}, Lorg/vekendian/nexus/debug/DebugHost;->buildPanel(Landroid/view/ViewGroup;Landroid/content/Context;)V

    return-void
.end method

.method static synthetic access$300(Landroid/content/Context;)V
    .registers 1

    .line 38
    invoke-static {p0}, Lorg/vekendian/nexus/debug/DebugHost;->showScanDialog(Landroid/content/Context;)V

    return-void
.end method

.method static synthetic access$400(Landroid/content/Context;)V
    .registers 1

    .line 38
    invoke-static {p0}, Lorg/vekendian/nexus/debug/DebugHost;->showAddDialog(Landroid/content/Context;)V

    return-void
.end method

.method static synthetic access$500(Ljava/lang/String;)J
    .registers 3

    .line 38
    invoke-static {p0}, Lorg/vekendian/nexus/debug/DebugHost;->parseHex(Ljava/lang/String;)J

    move-result-wide v0

    return-wide v0
.end method

.method private static actionButton(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/Button;
    .registers 5

    .line 415
    new-instance v0, Landroid/widget/Button;

    invoke-direct {v0, p0}, Landroid/widget/Button;-><init>(Landroid/content/Context;)V

    .line 416
    invoke-virtual {v0, p1}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    const/4 p1, 0x0

    .line 417
    invoke-virtual {v0, p1}, Landroid/widget/Button;->setAllCaps(Z)V

    const/16 v1, 0x11

    .line 418
    invoke-virtual {v0, v1}, Landroid/widget/Button;->setGravity(I)V

    const/16 v1, 0x30

    .line 419
    invoke-static {p0, v1}, Lorg/vekendian/nexus/debug/DebugHost;->dp(Landroid/content/Context;I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setMinimumHeight(I)V

    const/16 v1, 0xe

    .line 420
    invoke-static {p0, v1}, Lorg/vekendian/nexus/debug/DebugHost;->dp(Landroid/content/Context;I)I

    move-result v2

    invoke-static {p0, v1}, Lorg/vekendian/nexus/debug/DebugHost;->dp(Landroid/content/Context;I)I

    move-result v1

    invoke-virtual {v0, v2, p1, v1, p1}, Landroid/widget/Button;->setPadding(IIII)V

    .line 421
    const-string p1, "nexus_bg_button"

    const-string v1, "drawable"

    invoke-static {p0, p1, v1}, Lorg/vekendian/nexus/debug/DebugHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-eqz p1, :cond_38

    .line 423
    invoke-virtual {v0, p1}, Landroid/widget/Button;->setBackgroundResource(I)V

    const/4 p1, 0x0

    .line 424
    invoke-virtual {v0, p1}, Landroid/widget/Button;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V

    .line 426
    :cond_38
    const-string p1, "nexus_on_orange"

    const v1, -0xe5e5e4

    invoke-static {p0, p1, v1}, Lorg/vekendian/nexus/debug/DebugHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result p0

    invoke-virtual {v0, p0}, Landroid/widget/Button;->setTextColor(I)V

    return-object v0
.end method

.method private static buildPanel(Landroid/view/ViewGroup;Landroid/content/Context;)V
    .registers 13

    .line 71
    invoke-virtual {p0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 72
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v1, 0x1

    .line 73
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v1, 0x10

    .line 74
    invoke-static {p1, v1}, Lorg/vekendian/nexus/debug/DebugHost;->dp(Landroid/content/Context;I)I

    move-result v1

    .line 75
    invoke-virtual {v0, v1, v1, v1, v1}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 77
    const-string v1, "nexus_str_tab_debug"

    const-string v2, "Debug"

    invoke-static {p1, v1, v2}, Lorg/vekendian/nexus/debug/DebugHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const/4 v7, -0x1

    const/4 v8, 0x0

    const/16 v5, 0x12

    const-string v6, "nexus_text"

    move-object v3, p1

    invoke-static/range {v3 .. v8}, Lorg/vekendian/nexus/debug/DebugHost;->line(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;IZ)Landroid/widget/TextView;

    move-result-object p1

    move-object v1, v3

    .line 79
    sget-object v2, Landroid/graphics/Typeface;->DEFAULT_BOLD:Landroid/graphics/Typeface;

    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 80
    invoke-virtual {v0, p1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 82
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->engineAvailable()Z

    move-result p1

    if-eqz p1, :cond_3a

    .line 84
    const-string v2, "pwatch engine: ready"

    goto :goto_42

    .line 85
    :cond_3a
    const-string v2, "nexus_str_debug_unavailable"

    const-string v3, "Watchpoint engine unavailable"

    invoke-static {v1, v2, v3}, Lorg/vekendian/nexus/debug/DebugHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    :goto_42
    if-eqz p1, :cond_47

    .line 88
    const-string v3, "nexus_ok"

    goto :goto_49

    :cond_47
    const-string v3, "nexus_bad"

    :goto_49
    move-object v4, v3

    if-eqz p1, :cond_53

    const v3, -0xb52180

    const v5, -0xb52180

    goto :goto_59

    :cond_53
    const v3, -0xa3a4

    const v5, -0xa3a4

    :goto_59
    const/4 v6, 0x0

    const/16 v3, 0xd

    .line 87
    invoke-static/range {v1 .. v6}, Lorg/vekendian/nexus/debug/DebugHost;->line(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;IZ)Landroid/widget/TextView;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    if-nez p1, :cond_76

    const v5, -0x575750

    const/4 v6, 0x0

    .line 91
    const-string v2, "No sidecar binary on this device yet. Hardware watchpoints need a rooted device and the native engine (build-native.sh)."

    const/16 v3, 0xc

    const-string v4, "nexus_text2"

    invoke-static/range {v1 .. v6}, Lorg/vekendian/nexus/debug/DebugHost;->line(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;IZ)Landroid/widget/TextView;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 98
    :cond_76
    invoke-static {}, Lorg/vekendian/nexus/debug/DebugHost;->targetLine()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_8b

    const v5, -0x575750

    const/4 v6, 0x1

    const/16 v3, 0xc

    .line 100
    const-string v4, "nexus_text2"

    invoke-static/range {v1 .. v6}, Lorg/vekendian/nexus/debug/DebugHost;->line(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;IZ)Landroid/widget/TextView;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 103
    :cond_8b
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->get()Lorg/vekendian/nexus/modules/WatchHost;

    move-result-object p1

    .line 104
    invoke-virtual {p1}, Lorg/vekendian/nexus/modules/WatchHost;->list()Ljava/util/List;

    move-result-object v7

    .line 105
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_b0

    .line 106
    const-string v2, "nexus_str_debug_no_watches"

    const-string v3, "No watches yet"

    invoke-static {v1, v2, v3}, Lorg/vekendian/nexus/debug/DebugHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const v5, -0x575750

    const/4 v6, 0x0

    const/16 v3, 0xd

    const-string v4, "nexus_text2"

    invoke-static/range {v1 .. v6}, Lorg/vekendian/nexus/debug/DebugHost;->line(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;IZ)Landroid/widget/TextView;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 109
    :cond_b0
    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_b4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_c8

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lorg/vekendian/nexus/modules/WatchHost$Spec;

    .line 110
    invoke-static {v1, v3, p1}, Lorg/vekendian/nexus/debug/DebugHost;->watchRow(Landroid/content/Context;Lorg/vekendian/nexus/modules/WatchHost$Spec;Lorg/vekendian/nexus/modules/WatchHost;)Landroid/view/View;

    move-result-object v3

    invoke-virtual {v0, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    goto :goto_b4

    .line 114
    :cond_c8
    const-string p1, "nexus_str_debug_scans"

    const-string v2, "Scans"

    invoke-static {v1, p1, v2}, Lorg/vekendian/nexus/debug/DebugHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v5, -0x1

    const/4 v6, 0x0

    const/16 v3, 0xf

    const-string v4, "nexus_text"

    invoke-static/range {v1 .. v6}, Lorg/vekendian/nexus/debug/DebugHost;->line(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;IZ)Landroid/widget/TextView;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 117
    invoke-static {}, Lorg/vekendian/nexus/modules/ScanHost;->get()Lorg/vekendian/nexus/modules/ScanHost;

    move-result-object p1

    .line 118
    invoke-virtual {p1}, Lorg/vekendian/nexus/modules/ScanHost;->list()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_e9
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const/4 v9, 0x0

    if-eqz v2, :cond_1fa

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v10, v2

    check-cast v10, Lorg/vekendian/nexus/modules/ScanHost$Job;

    .line 119
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "#"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v3, v10, Lorg/vekendian/nexus/modules/ScanHost$Job;->id:I

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, "  "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, v10, Lorg/vekendian/nexus/modules/ScanHost$Job;->type:Ljava/lang/String;

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, v10, Lorg/vekendian/nexus/modules/ScanHost$Job;->lo:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    iget-object v3, v10, Lorg/vekendian/nexus/modules/ScanHost$Job;->hi:Ljava/lang/String;

    iget-object v4, v10, Lorg/vekendian/nexus/modules/ScanHost$Job;->lo:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    const-string v4, ""

    if-eqz v3, :cond_123

    move-object v3, v4

    goto :goto_133

    :cond_123
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v5, ".."

    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v5, v10, Lorg/vekendian/nexus/modules/ScanHost$Job;->hi:Ljava/lang/String;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    :goto_133
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "  \u00b7  "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, v10, Lorg/vekendian/nexus/modules/ScanHost$Job;->status:Ljava/lang/String;

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "  \u00b7  hits "

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    invoke-virtual {v10}, Lorg/vekendian/nexus/modules/ScanHost$Job;->hitCount()I

    move-result v5

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 122
    iget v5, v10, Lorg/vekendian/nexus/modules/ScanHost$Job;->progressTotal:I

    if-lez v5, :cond_168

    .line 123
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v3, v10, Lorg/vekendian/nexus/modules/ScanHost$Job;->progressDone:I

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, "/"

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v3, v10, Lorg/vekendian/nexus/modules/ScanHost$Job;->progressTotal:I

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    .line 124
    :cond_168
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const v5, -0x575750

    const/4 v6, 0x1

    const/16 v3, 0xc

    .line 125
    const-string v4, "nexus_text2"

    invoke-static/range {v1 .. v6}, Lorg/vekendian/nexus/debug/DebugHost;->line(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;IZ)Landroid/widget/TextView;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 126
    iget-object v2, v10, Lorg/vekendian/nexus/modules/ScanHost$Job;->error:Ljava/lang/String;

    if-eqz v2, :cond_19b

    iget-object v2, v10, Lorg/vekendian/nexus/modules/ScanHost$Job;->error:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_19b

    .line 127
    iget-object v2, v10, Lorg/vekendian/nexus/modules/ScanHost$Job;->error:Ljava/lang/String;

    const v5, -0xa3a4

    const/4 v6, 0x0

    const/16 v3, 0xc

    const-string v4, "nexus_bad"

    invoke-static/range {v1 .. v6}, Lorg/vekendian/nexus/debug/DebugHost;->line(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;IZ)Landroid/widget/TextView;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 129
    :cond_19b
    new-instance v2, Landroid/widget/LinearLayout;

    invoke-direct {v2, v1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 130
    invoke-virtual {v2, v9}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/4 v3, 0x4

    .line 131
    invoke-static {v1, v3}, Lorg/vekendian/nexus/debug/DebugHost;->dp(Landroid/content/Context;I)I

    move-result v4

    invoke-static {v1, v3}, Lorg/vekendian/nexus/debug/DebugHost;->dp(Landroid/content/Context;I)I

    move-result v3

    invoke-virtual {v2, v9, v4, v9, v3}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 132
    invoke-virtual {v10}, Lorg/vekendian/nexus/modules/ScanHost$Job;->hitCount()I

    move-result v3

    if-lez v3, :cond_1d0

    .line 133
    const-string v3, "nexus_str_debug_load_results"

    const-string v4, "Load results"

    .line 134
    invoke-static {v1, v3, v4}, Lorg/vekendian/nexus/debug/DebugHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 133
    invoke-static {v1, v3}, Lorg/vekendian/nexus/debug/DebugHost;->actionButton(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/Button;

    move-result-object v3

    .line 135
    new-instance v4, Lorg/vekendian/nexus/debug/DebugHost$1;

    invoke-direct {v4, p1, v10}, Lorg/vekendian/nexus/debug/DebugHost$1;-><init>(Lorg/vekendian/nexus/modules/ScanHost;Lorg/vekendian/nexus/modules/ScanHost$Job;)V

    invoke-virtual {v3, v4}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 143
    invoke-static {v1}, Lorg/vekendian/nexus/debug/DebugHost;->footerParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 145
    :cond_1d0
    const-string v3, "running"

    iget-object v4, v10, Lorg/vekendian/nexus/modules/ScanHost$Job;->status:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1f5

    .line 146
    const-string v3, "nexus_str_debug_clear"

    const-string v4, "Clear"

    .line 147
    invoke-static {v1, v3, v4}, Lorg/vekendian/nexus/debug/DebugHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 146
    invoke-static {v1, v3}, Lorg/vekendian/nexus/debug/DebugHost;->actionButton(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/Button;

    move-result-object v3

    .line 148
    new-instance v4, Lorg/vekendian/nexus/debug/DebugHost$2;

    invoke-direct {v4, p1, v10}, Lorg/vekendian/nexus/debug/DebugHost$2;-><init>(Lorg/vekendian/nexus/modules/ScanHost;Lorg/vekendian/nexus/modules/ScanHost$Job;)V

    invoke-virtual {v3, v4}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 156
    invoke-static {v1}, Lorg/vekendian/nexus/debug/DebugHost;->footerParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 158
    :cond_1f5
    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    goto/16 :goto_e9

    .line 160
    :cond_1fa
    const-string p1, "nexus_str_debug_new_scan"

    const-string v2, "New scan"

    invoke-static {v1, p1, v2}, Lorg/vekendian/nexus/debug/DebugHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Lorg/vekendian/nexus/debug/DebugHost;->actionButton(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/Button;

    move-result-object p1

    .line 162
    new-instance v2, Lorg/vekendian/nexus/debug/DebugHost$3;

    invoke-direct {v2, v1}, Lorg/vekendian/nexus/debug/DebugHost$3;-><init>(Landroid/content/Context;)V

    invoke-virtual {p1, v2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 167
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v8, -0x1

    const/4 v10, -0x2

    invoke-direct {v2, v8, v10}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/16 v3, 0x8

    .line 170
    invoke-static {v1, v3}, Lorg/vekendian/nexus/debug/DebugHost;->dp(Landroid/content/Context;I)I

    move-result v3

    iput v3, v2, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 171
    invoke-virtual {v0, p1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 174
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 175
    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_229
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_25c

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lorg/vekendian/nexus/modules/WatchHost$Spec;

    const-wide/16 v4, 0x0

    .line 176
    invoke-static {v3, v4, v5}, Lorg/vekendian/nexus/modules/WatchHost;->eventsSince(Lorg/vekendian/nexus/modules/WatchHost$Spec;J)Ljava/util/List;

    move-result-object v3

    .line 177
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v4

    add-int/lit8 v4, v4, -0x3

    invoke-static {v9, v4}, Ljava/lang/Math;->max(II)I

    move-result v4

    :goto_245
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v5

    if-ge v4, v5, :cond_229

    .line 178
    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "\n"

    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v4, v4, 0x1

    goto :goto_245

    .line 181
    :cond_25c
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v2

    if-lez v2, :cond_288

    const/4 v5, -0x1

    const/4 v6, 0x0

    .line 182
    const-string v2, "Latest hits"

    const/16 v3, 0xd

    const-string v4, "nexus_text"

    invoke-static/range {v1 .. v6}, Lorg/vekendian/nexus/debug/DebugHost;->line(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;IZ)Landroid/widget/TextView;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 184
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v2

    const v5, -0x575750

    const/4 v6, 0x1

    const/16 v3, 0xb

    const-string v4, "nexus_text2"

    invoke-static/range {v1 .. v6}, Lorg/vekendian/nexus/debug/DebugHost;->line(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;IZ)Landroid/widget/TextView;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 188
    :cond_288
    const-string p1, "nexus_str_debug_add"

    const-string v2, "Add watch"

    invoke-static {v1, p1, v2}, Lorg/vekendian/nexus/debug/DebugHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Lorg/vekendian/nexus/debug/DebugHost;->actionButton(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/Button;

    move-result-object p1

    .line 189
    new-instance v2, Lorg/vekendian/nexus/debug/DebugHost$4;

    invoke-direct {v2, v1}, Lorg/vekendian/nexus/debug/DebugHost$4;-><init>(Landroid/content/Context;)V

    invoke-virtual {p1, v2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 194
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v2, v8, v10}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/16 v3, 0xc

    .line 197
    invoke-static {v1, v3}, Lorg/vekendian/nexus/debug/DebugHost;->dp(Landroid/content/Context;I)I

    move-result v3

    iput v3, v2, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 198
    invoke-virtual {v0, p1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 200
    new-instance p1, Landroid/widget/ScrollView;

    invoke-direct {p1, v1}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 201
    invoke-virtual {p1, v0}, Landroid/widget/ScrollView;->addView(Landroid/view/View;)V

    .line 202
    new-instance v0, Landroid/view/ViewGroup$LayoutParams;

    invoke-direct {v0, v8, v8}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {p0, p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method private static colorValue(Landroid/content/Context;Ljava/lang/String;I)I
    .registers 4

    .line 530
    const-string v0, "color"

    invoke-static {p0, p1, v0}, Lorg/vekendian/nexus/debug/DebugHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_9

    goto :goto_12

    .line 535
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
    :goto_12
    return p2
.end method

.method private static cycleButton(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Runnable;)Landroid/widget/Button;
    .registers 3

    .line 431
    invoke-static {p0, p1}, Lorg/vekendian/nexus/debug/DebugHost;->actionButton(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/Button;

    move-result-object p0

    return-object p0
.end method

.method private static cycleClick(Landroid/widget/Button;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/view/View$OnClickListener;
    .registers 5

    .line 340
    new-instance v0, Lorg/vekendian/nexus/debug/DebugHost$10;

    invoke-direct {v0, p2, p1, p0, p3}, Lorg/vekendian/nexus/debug/DebugHost$10;-><init>([Ljava/lang/String;[Ljava/lang/String;Landroid/widget/Button;Ljava/lang/String;)V

    return-object v0
.end method

.method private static cycleRow(Landroid/content/Context;Landroid/view/View;)Landroid/widget/LinearLayout;
    .registers 5

    .line 356
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v1, 0x0

    .line 357
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/4 v2, 0x6

    .line 358
    invoke-static {p0, v2}, Lorg/vekendian/nexus/debug/DebugHost;->dp(Landroid/content/Context;I)I

    move-result p0

    invoke-virtual {v0, v1, p0, v1, v1}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 359
    new-instance p0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, -0x1

    const/4 v2, -0x2

    invoke-direct {p0, v1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, p1, p0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-object v0
.end method

.method private static dp(Landroid/content/Context;I)I
    .registers 2

    int-to-float p1, p1

    .line 504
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

.method private static field(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/EditText;
    .registers 4

    .line 366
    new-instance v0, Landroid/widget/EditText;

    invoke-direct {v0, p0}, Landroid/widget/EditText;-><init>(Landroid/content/Context;)V

    .line 367
    invoke-virtual {v0, p1}, Landroid/widget/EditText;->setHint(Ljava/lang/CharSequence;)V

    const/4 p1, 0x1

    .line 368
    invoke-virtual {v0, p1}, Landroid/widget/EditText;->setSingleLine(Z)V

    const/high16 p1, 0x41600000    # 14.0f

    .line 369
    invoke-virtual {v0, p1}, Landroid/widget/EditText;->setTextSize(F)V

    .line 370
    const-string p1, "nexus_text"

    const/4 v1, -0x1

    invoke-static {p0, p1, v1}, Lorg/vekendian/nexus/debug/DebugHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result p1

    invoke-virtual {v0, p1}, Landroid/widget/EditText;->setTextColor(I)V

    .line 371
    const-string p1, "nexus_text2"

    const v1, -0x575750

    invoke-static {p0, p1, v1}, Lorg/vekendian/nexus/debug/DebugHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result p1

    invoke-virtual {v0, p1}, Landroid/widget/EditText;->setHintTextColor(I)V

    const/16 p1, 0x30

    .line 372
    invoke-static {p0, p1}, Lorg/vekendian/nexus/debug/DebugHost;->dp(Landroid/content/Context;I)I

    move-result p0

    invoke-virtual {v0, p0}, Landroid/widget/EditText;->setMinimumHeight(I)V

    return-object v0
.end method

.method private static footerParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;
    .registers 5

    .line 408
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, -0x2

    const/high16 v2, 0x3f800000    # 1.0f

    const/4 v3, 0x0

    invoke-direct {v0, v3, v1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    const/4 v1, 0x4

    .line 410
    invoke-static {p0, v1}, Lorg/vekendian/nexus/debug/DebugHost;->dp(Landroid/content/Context;I)I

    move-result v2

    invoke-static {p0, v1}, Lorg/vekendian/nexus/debug/DebugHost;->dp(Landroid/content/Context;I)I

    move-result p0

    invoke-virtual {v0, v2, v3, p0, v3}, Landroid/widget/LinearLayout$LayoutParams;->setMargins(IIII)V

    return-object v0
.end method

.method private static line(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;IZ)Landroid/widget/TextView;
    .registers 7

    .line 396
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    if-nez p1, :cond_9

    .line 397
    const-string p1, ""

    :cond_9
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    int-to-float p1, p2

    .line 398
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 399
    invoke-static {p0, p3, p4}, Lorg/vekendian/nexus/debug/DebugHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result p1

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    if-eqz p5, :cond_1e

    .line 401
    sget-object p1, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    :cond_1e
    const/4 p1, 0x2

    .line 403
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

    goto :goto_26

    .line 51
    :cond_3
    :try_start_3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    sput-object v0, Lorg/vekendian/nexus/debug/DebugHost;->currentContext:Landroid/content/Context;

    .line 52
    const-string v1, "nexus_panel_debug"

    const-string v2, "id"

    invoke-static {v0, v1, v2}, Lorg/vekendian/nexus/debug/DebugHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    if-nez v0, :cond_15

    const/4 p0, 0x0

    goto :goto_19

    .line 53
    :cond_15
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    .line 54
    :goto_19
    instance-of v0, p0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_26

    .line 55
    check-cast p0, Landroid/view/ViewGroup;

    sput-object p0, Lorg/vekendian/nexus/debug/DebugHost;->currentPanel:Landroid/view/ViewGroup;

    .line 56
    sget-object v0, Lorg/vekendian/nexus/debug/DebugHost;->currentContext:Landroid/content/Context;

    invoke-static {p0, v0}, Lorg/vekendian/nexus/debug/DebugHost;->buildPanel(Landroid/view/ViewGroup;Landroid/content/Context;)V
    :try_end_26
    .catchall {:try_start_3 .. :try_end_26} :catchall_27

    :cond_26
    :goto_26
    return-void

    :catchall_27
    move-exception p0

    .line 59
    const-string v0, "NexusDebug"

    const-string v1, "onTabShown failed"

    invoke-static {v0, v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-void
.end method

.method private static parseHex(Ljava/lang/String;)J
    .registers 4

    const-wide/16 v0, 0x0

    if-nez p0, :cond_5

    return-wide v0

    .line 380
    :cond_5
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p0

    .line 381
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_10

    return-wide v0

    .line 386
    :cond_10
    :try_start_10
    const-string v2, "0x"

    invoke-virtual {p0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_20

    const-string v2, "0X"

    invoke-virtual {p0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_25

    :cond_20
    const/4 v2, 0x2

    invoke-virtual {p0, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    :cond_25
    const/16 v2, 0x10

    .line 385
    invoke-static {p0, v2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;I)J

    move-result-wide v0
    :try_end_2b
    .catch Ljava/lang/NumberFormatException; {:try_start_10 .. :try_end_2b} :catch_2b

    :catch_2b
    return-wide v0
.end method

.method private static resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I
    .registers 4

    .line 509
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    .line 510
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    .line 509
    invoke-virtual {v0, p1, p2, p0}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result p0
    :try_end_c
    .catchall {:try_start_0 .. :try_end_c} :catchall_d

    return p0

    :catchall_d
    const/4 p0, 0x0

    return p0
.end method

.method private static showAddDialog(Landroid/content/Context;)V
    .registers 21

    move-object/from16 v8, p0

    .line 256
    const-string v0, "Add watch"

    const-string v1, "nexus_str_debug_add"

    const-string v2, "sampled"

    const-string v3, "w"

    :try_start_a
    new-instance v4, Landroid/widget/LinearLayout;

    invoke-direct {v4, v8}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v5, 0x1

    .line 257
    invoke-virtual {v4, v5}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v6, 0x14

    .line 258
    invoke-static {v8, v6}, Lorg/vekendian/nexus/debug/DebugHost;->dp(Landroid/content/Context;I)I

    move-result v6

    const/16 v7, 0x8

    .line 259
    invoke-static {v8, v7}, Lorg/vekendian/nexus/debug/DebugHost;->dp(Landroid/content/Context;I)I

    move-result v7

    const/4 v9, 0x4

    invoke-static {v8, v9}, Lorg/vekendian/nexus/debug/DebugHost;->dp(Landroid/content/Context;I)I

    move-result v10

    invoke-virtual {v4, v6, v7, v6, v10}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 261
    const-string v6, "Address (0x\u2026)  or  module + offset below"

    invoke-static {v8, v6}, Lorg/vekendian/nexus/debug/DebugHost;->field(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/EditText;

    move-result-object v6

    .line 262
    const-string v7, "Module (libfoo.so)"

    invoke-static {v8, v7}, Lorg/vekendian/nexus/debug/DebugHost;->field(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/EditText;

    move-result-object v7

    .line 263
    const-string v10, "Offset (0x0)"

    invoke-static {v8, v10}, Lorg/vekendian/nexus/debug/DebugHost;->field(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/EditText;

    move-result-object v10

    .line 264
    invoke-virtual {v4, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 265
    invoke-virtual {v4, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 266
    invoke-virtual {v4, v10}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 268
    filled-new-array {v3}, [Ljava/lang/String;

    move-result-object v11

    .line 269
    filled-new-array {v9}, [I

    move-result-object v9

    move-object v12, v7

    .line 270
    filled-new-array {v2}, [Ljava/lang/String;

    move-result-object v7

    .line 271
    new-array v5, v5, [Z

    const/4 v13, 0x0

    aput-boolean v13, v5, v13

    .line 273
    const-string v13, "Type: w"

    new-instance v14, Lorg/vekendian/nexus/debug/DebugHost$6;

    invoke-direct {v14}, Lorg/vekendian/nexus/debug/DebugHost$6;-><init>()V

    invoke-static {v8, v13, v14}, Lorg/vekendian/nexus/debug/DebugHost;->cycleButton(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Runnable;)Landroid/widget/Button;

    move-result-object v13

    .line 278
    invoke-static {v8, v13}, Lorg/vekendian/nexus/debug/DebugHost;->cycleRow(Landroid/content/Context;Landroid/view/View;)Landroid/widget/LinearLayout;

    move-result-object v14

    invoke-virtual {v4, v14}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 279
    const-string v14, "Len: 4"

    invoke-static {v8, v14}, Lorg/vekendian/nexus/debug/DebugHost;->actionButton(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/Button;

    move-result-object v14

    .line 280
    invoke-static {v8, v14}, Lorg/vekendian/nexus/debug/DebugHost;->cycleRow(Landroid/content/Context;Landroid/view/View;)Landroid/widget/LinearLayout;

    move-result-object v15

    invoke-virtual {v4, v15}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 281
    const-string v15, "Mode: sampled"

    invoke-static {v8, v15}, Lorg/vekendian/nexus/debug/DebugHost;->actionButton(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/Button;

    move-result-object v15

    move-object/from16 v16, v6

    .line 282
    invoke-static {v8, v15}, Lorg/vekendian/nexus/debug/DebugHost;->cycleRow(Landroid/content/Context;Landroid/view/View;)Landroid/widget/LinearLayout;

    move-result-object v6

    invoke-virtual {v4, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 283
    const-string v6, "Backtrace: off"

    invoke-static {v8, v6}, Lorg/vekendian/nexus/debug/DebugHost;->actionButton(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/Button;

    move-result-object v6

    move-object/from16 v17, v10

    .line 284
    invoke-static {v8, v6}, Lorg/vekendian/nexus/debug/DebugHost;->cycleRow(Landroid/content/Context;Landroid/view/View;)Landroid/widget/LinearLayout;

    move-result-object v10

    invoke-virtual {v4, v10}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 286
    const-string v10, "r"

    move-object/from16 v18, v12

    const-string v12, "rw"

    move-object/from16 v19, v4

    const-string v4, "x"

    filled-new-array {v10, v3, v12, v4}, [Ljava/lang/String;

    move-result-object v3

    const-string v4, "Type: "

    invoke-static {v13, v11, v3, v4}, Lorg/vekendian/nexus/debug/DebugHost;->cycleClick(Landroid/widget/Button;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/view/View$OnClickListener;

    move-result-object v3

    invoke-virtual {v13, v3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 288
    new-instance v3, Lorg/vekendian/nexus/debug/DebugHost$7;

    invoke-direct {v3, v9, v14}, Lorg/vekendian/nexus/debug/DebugHost$7;-><init>([ILandroid/widget/Button;)V

    invoke-virtual {v14, v3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 294
    const-string v3, "count"

    const-string v4, "full"

    filled-new-array {v3, v2, v4}, [Ljava/lang/String;

    move-result-object v2

    const-string v3, "Mode: "

    invoke-static {v15, v7, v2, v3}, Lorg/vekendian/nexus/debug/DebugHost;->cycleClick(Landroid/widget/Button;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/view/View$OnClickListener;

    move-result-object v2

    invoke-virtual {v15, v2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 296
    new-instance v2, Lorg/vekendian/nexus/debug/DebugHost$8;

    invoke-direct {v2, v5, v6}, Lorg/vekendian/nexus/debug/DebugHost$8;-><init>([ZLandroid/widget/Button;)V

    invoke-virtual {v6, v2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 303
    invoke-static {v8}, Lorg/vekendian/nexus/modules/NexusHost;->dialogBuilder(Landroid/content/Context;)Landroid/app/AlertDialog$Builder;

    move-result-object v2

    .line 304
    invoke-static {v8, v1, v0}, Lorg/vekendian/nexus/debug/DebugHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v2

    move-object/from16 v3, v19

    .line 305
    invoke-virtual {v2, v3}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    move-result-object v10

    .line 306
    invoke-static {v8, v1, v0}, Lorg/vekendian/nexus/debug/DebugHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    new-instance v0, Lorg/vekendian/nexus/debug/DebugHost$9;

    move-object v6, v5

    move-object v5, v9

    move-object v4, v11

    move-object/from16 v1, v16

    move-object/from16 v2, v17

    move-object/from16 v3, v18

    invoke-direct/range {v0 .. v8}, Lorg/vekendian/nexus/debug/DebugHost$9;-><init>(Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;[Ljava/lang/String;[I[Z[Ljava/lang/String;Landroid/content/Context;)V

    invoke-virtual {v10, v12, v0}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const/high16 v1, 0x1040000

    const/4 v2, 0x0

    .line 329
    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 330
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v0

    .line 331
    invoke-static {v8, v0}, Lorg/vekendian/nexus/debug/DebugHost;->styleWindow(Landroid/content/Context;Landroid/app/AlertDialog;)V

    .line 332
    invoke-virtual {v0}, Landroid/app/AlertDialog;->show()V
    :try_end_102
    .catchall {:try_start_a .. :try_end_102} :catchall_103

    return-void

    :catchall_103
    move-exception v0

    .line 334
    const-string v1, "NexusDebug"

    const-string v2, "add dialog failed"

    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-void
.end method

.method private static showScanDialog(Landroid/content/Context;)V
    .registers 17

    move-object/from16 v6, p0

    .line 436
    const-string v0, "New scan"

    const-string v1, "nexus_str_debug_new_scan"

    :try_start_6
    new-instance v2, Landroid/widget/LinearLayout;

    invoke-direct {v2, v6}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v3, 0x1

    .line 437
    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v3, 0x14

    .line 438
    invoke-static {v6, v3}, Lorg/vekendian/nexus/debug/DebugHost;->dp(Landroid/content/Context;I)I

    move-result v3

    const/16 v4, 0x8

    .line 439
    invoke-static {v6, v4}, Lorg/vekendian/nexus/debug/DebugHost;->dp(Landroid/content/Context;I)I

    move-result v4

    const/4 v5, 0x4

    invoke-static {v6, v5}, Lorg/vekendian/nexus/debug/DebugHost;->dp(Landroid/content/Context;I)I

    move-result v5

    invoke-virtual {v2, v3, v4, v3, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 440
    const-string v3, "Value (0x\u2026 or decimal)"

    invoke-static {v6, v3}, Lorg/vekendian/nexus/debug/DebugHost;->field(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/EditText;

    move-result-object v3

    .line 441
    const-string v4, "High value (blank = same)"

    invoke-static {v6, v4}, Lorg/vekendian/nexus/debug/DebugHost;->field(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/EditText;

    move-result-object v4

    .line 442
    const-string v5, "From address (blank = all)"

    invoke-static {v6, v5}, Lorg/vekendian/nexus/debug/DebugHost;->field(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/EditText;

    move-result-object v5

    .line 443
    const-string v7, "To address (blank = all)"

    invoke-static {v6, v7}, Lorg/vekendian/nexus/debug/DebugHost;->field(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/EditText;

    move-result-object v7

    .line 444
    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 445
    invoke-virtual {v2, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 446
    invoke-virtual {v2, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 447
    invoke-virtual {v2, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 448
    const-string v8, "dword"

    filled-new-array {v8}, [Ljava/lang/String;

    move-result-object v8

    .line 449
    const-string v9, "Type: dword"

    invoke-static {v6, v9}, Lorg/vekendian/nexus/debug/DebugHost;->actionButton(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/Button;

    move-result-object v9

    .line 450
    const-string v10, "byte"

    const-string v11, "word"

    const-string v12, "dword"

    const-string v13, "qword"

    const-string v14, "float"

    const-string v15, "double"

    filled-new-array/range {v10 .. v15}, [Ljava/lang/String;

    move-result-object v10

    const-string v11, "Type: "

    invoke-static {v9, v8, v10, v11}, Lorg/vekendian/nexus/debug/DebugHost;->cycleClick(Landroid/widget/Button;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/view/View$OnClickListener;

    move-result-object v10

    invoke-virtual {v9, v10}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 453
    invoke-static {v6, v9}, Lorg/vekendian/nexus/debug/DebugHost;->cycleRow(Landroid/content/Context;Landroid/view/View;)Landroid/widget/LinearLayout;

    move-result-object v9

    invoke-virtual {v2, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 455
    invoke-static {v6}, Lorg/vekendian/nexus/modules/NexusHost;->dialogBuilder(Landroid/content/Context;)Landroid/app/AlertDialog$Builder;

    move-result-object v9

    .line 456
    invoke-static {v6, v1, v0}, Lorg/vekendian/nexus/debug/DebugHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v9, v10}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v9

    .line 457
    invoke-virtual {v9, v2}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    move-result-object v9

    .line 458
    invoke-static {v6, v1, v0}, Lorg/vekendian/nexus/debug/DebugHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    new-instance v0, Lorg/vekendian/nexus/debug/DebugHost$11;

    move-object v1, v3

    move-object v2, v4

    move-object v4, v5

    move-object v5, v7

    move-object v3, v8

    invoke-direct/range {v0 .. v6}, Lorg/vekendian/nexus/debug/DebugHost$11;-><init>(Landroid/widget/EditText;Landroid/widget/EditText;[Ljava/lang/String;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/content/Context;)V

    invoke-virtual {v9, v10, v0}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const/high16 v1, 0x1040000

    const/4 v2, 0x0

    .line 477
    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 478
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v0

    .line 479
    invoke-static {v6, v0}, Lorg/vekendian/nexus/debug/DebugHost;->styleWindow(Landroid/content/Context;Landroid/app/AlertDialog;)V

    .line 480
    invoke-virtual {v0}, Landroid/app/AlertDialog;->show()V
    :try_end_a6
    .catchall {:try_start_6 .. :try_end_a6} :catchall_a7

    return-void

    :catchall_a7
    move-exception v0

    .line 482
    const-string v1, "NexusDebug"

    const-string v2, "scan dialog failed"

    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-void
.end method

.method private static styleWindow(Landroid/content/Context;Landroid/app/AlertDialog;)V
    .registers 4

    .line 487
    invoke-virtual {p1}, Landroid/app/AlertDialog;->getWindow()Landroid/view/Window;

    move-result-object p1

    if-nez p1, :cond_7

    goto :goto_22

    .line 491
    :cond_7
    const-string v0, "nexus_bg_dialog"

    const-string v1, "drawable"

    invoke-static {p0, v0, v1}, Lorg/vekendian/nexus/debug/DebugHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p0

    if-eqz p0, :cond_14

    .line 493
    invoke-virtual {p1, p0}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    .line 496
    :cond_14
    :try_start_14
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1a

    if-lt p0, v0, :cond_1d

    const/16 p0, 0x7f6

    goto :goto_1f

    :cond_1d
    const/16 p0, 0x7d2

    :goto_1f
    invoke-virtual {p1, p0}, Landroid/view/Window;->setType(I)V
    :try_end_22
    .catchall {:try_start_14 .. :try_end_22} :catchall_22

    :catchall_22
    :goto_22
    return-void
.end method

.method private static targetLine()Ljava/lang/String;
    .registers 4

    .line 241
    const-string v0, "target: "

    const/4 v1, 0x0

    :try_start_3
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->busyLabel()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_c

    .line 243
    const-string v0, "target: (a script is running)"

    return-object v0

    .line 245
    :cond_c
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->targetPackage()Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_13

    return-object v1

    .line 246
    :cond_13
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_1f
    .catchall {:try_start_3 .. :try_end_1f} :catchall_20

    return-object v0

    :catchall_20
    return-object v1
.end method

.method private static text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .registers 4

    .line 517
    const-string v0, "string"

    invoke-static {p0, p1, v0}, Lorg/vekendian/nexus/debug/DebugHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_9

    return-object p2

    .line 522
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

.method private static watchRow(Landroid/content/Context;Lorg/vekendian/nexus/modules/WatchHost$Spec;Lorg/vekendian/nexus/modules/WatchHost;)Landroid/view/View;
    .registers 12

    .line 209
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v1, 0x1

    .line 210
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v1, 0xa

    .line 211
    invoke-static {p0, v1}, Lorg/vekendian/nexus/debug/DebugHost;->dp(Landroid/content/Context;I)I

    move-result v2

    invoke-static {p0, v1}, Lorg/vekendian/nexus/debug/DebugHost;->dp(Landroid/content/Context;I)I

    move-result v1

    const/4 v3, 0x0

    invoke-virtual {v0, v3, v2, v3, v1}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 212
    iget-object v1, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->module:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_3c

    .line 213
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->module:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "+0x"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v2, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->offset:J

    invoke-static {v2, v3}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_50

    .line 214
    :cond_3c
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "0x"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v2, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->address:J

    invoke-static {v2, v3}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 215
    :goto_50
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "#"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v3, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->id:J

    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v3, "  "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->type:Ljava/lang/String;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->len:I

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 217
    iget-boolean v1, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->backtrace:Z

    if-eqz v1, :cond_78

    const-string v1, "  bt"

    goto :goto_7a

    :cond_78
    const-string v1, ""

    :goto_7a
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    const/4 v7, -0x1

    const/4 v8, 0x1

    const/16 v5, 0xd

    .line 215
    const-string v6, "nexus_text"

    move-object v3, p0

    invoke-static/range {v3 .. v8}, Lorg/vekendian/nexus/debug/DebugHost;->line(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;IZ)Landroid/widget/TextView;

    move-result-object p0

    move-object v1, v3

    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 219
    iget-object p0, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    .line 220
    iget-object v2, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    if-eqz v2, :cond_b4

    iget-object v2, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_b4

    .line 221
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, ": "

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p0, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    .line 223
    :cond_b4
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "  \u00b7  hits "

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v3, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->hits:J

    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p0, "  \u00b7  lost "

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v3, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->lost:J

    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const v5, -0x575750

    const/4 v6, 0x0

    const/16 v3, 0xc

    const-string v4, "nexus_text2"

    invoke-static/range {v1 .. v6}, Lorg/vekendian/nexus/debug/DebugHost;->line(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;IZ)Landroid/widget/TextView;

    move-result-object p0

    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 225
    const-string p0, "nexus_str_debug_clear"

    const-string v2, "Clear"

    .line 226
    invoke-static {v1, p0, v2}, Lorg/vekendian/nexus/debug/DebugHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    .line 225
    invoke-static {v1, p0}, Lorg/vekendian/nexus/debug/DebugHost;->actionButton(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/Button;

    move-result-object p0

    .line 227
    new-instance v1, Lorg/vekendian/nexus/debug/DebugHost$5;

    invoke-direct {v1, p2, p1}, Lorg/vekendian/nexus/debug/DebugHost$5;-><init>(Lorg/vekendian/nexus/modules/WatchHost;Lorg/vekendian/nexus/modules/WatchHost$Spec;)V

    invoke-virtual {p0, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 235
    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    return-object v0
.end method

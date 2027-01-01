.class public final Lorg/vekendian/nexus/link/AgentHost;
.super Ljava/lang/Object;
.source "AgentHost.java"


# static fields
.field private static final TIME:Ljava/text/SimpleDateFormat;


# direct methods
.method static constructor <clinit>()V
    .registers 3

    .line 41
    new-instance v0, Ljava/text/SimpleDateFormat;

    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    const-string v2, "HH:mm:ss"

    invoke-direct {v0, v2, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    sput-object v0, Lorg/vekendian/nexus/link/AgentHost;->TIME:Ljava/text/SimpleDateFormat;

    return-void
.end method

.method private constructor <init>()V
    .registers 1

    .line 44
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic access$000(Landroid/view/ViewGroup;Landroid/content/Context;)V
    .registers 2

    .line 39
    invoke-static {p0, p1}, Lorg/vekendian/nexus/link/AgentHost;->buildPanel(Landroid/view/ViewGroup;Landroid/content/Context;)V

    return-void
.end method

.method static synthetic access$100(Landroid/content/Context;Ljava/lang/String;)V
    .registers 2

    .line 39
    invoke-static {p0, p1}, Lorg/vekendian/nexus/link/AgentHost;->copy(Landroid/content/Context;Ljava/lang/String;)V

    return-void
.end method

.method private static actionRow(Landroid/content/Context;)Landroid/widget/LinearLayout;
    .registers 5

    .line 437
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v1, 0x0

    .line 438
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 439
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x1

    const/4 v3, -0x2

    invoke-direct {v1, v2, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/4 v2, 0x4

    .line 442
    invoke-static {p0, v2}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result v2

    iput v2, v1, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    const/16 v2, 0x8

    .line 443
    invoke-static {p0, v2}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result p0

    iput p0, v1, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 444
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-object v0
.end method

.method private static buildPanel(Landroid/view/ViewGroup;Landroid/content/Context;)V
    .registers 26

    move-object/from16 v0, p0

    move-object/from16 v8, p1

    .line 66
    invoke-virtual/range {p0 .. p0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 69
    invoke-static/range {p1 .. p1}, Lorg/vekendian/nexus/modules/NexusHost;->wrapUiMode(Landroid/content/Context;)Landroid/content/Context;

    move-result-object v1

    const-string v2, "nexus_surface"

    const/4 v9, -0x1

    invoke-static {v1, v2, v9}, Lorg/vekendian/nexus/link/AgentHost;->tok(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->setBackgroundColor(I)V

    .line 71
    invoke-static/range {p1 .. p1}, Lorg/vekendian/nexus/modules/NexusHost;->wrapUiMode(Landroid/content/Context;)Landroid/content/Context;

    move-result-object v1

    .line 72
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v2

    iget v2, v2, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v2, v2, 0x30

    const/4 v3, 0x1

    const/4 v10, 0x0

    const/16 v4, 0x20

    if-ne v2, v4, :cond_2d

    const/4 v2, 0x1

    goto :goto_2e

    :cond_2d
    const/4 v2, 0x0

    :goto_2e
    if-eqz v2, :cond_32

    const/4 v4, -0x1

    goto :goto_35

    :cond_32
    const v4, -0xe8e8e6

    :goto_35
    const-string v5, "nexus_text"

    .line 75
    invoke-static {v1, v5, v4}, Lorg/vekendian/nexus/link/AgentHost;->tok(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v11

    if-eqz v2, :cond_41

    const v4, -0x575750

    goto :goto_44

    :cond_41
    const v4, -0xa3a19a

    :goto_44
    const-string v5, "nexus_text2"

    .line 76
    invoke-static {v1, v5, v4}, Lorg/vekendian/nexus/link/AgentHost;->tok(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v12

    if-eqz v2, :cond_50

    const v4, -0xb52180

    goto :goto_53

    :cond_50
    const v4, -0xe184cc

    :goto_53
    const-string v5, "nexus_ok"

    .line 77
    invoke-static {v1, v5, v4}, Lorg/vekendian/nexus/link/AgentHost;->tok(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v13

    if-eqz v2, :cond_5f

    const v2, -0xa3a4

    goto :goto_62

    :cond_5f
    const v2, -0x39d7d8

    :goto_62
    const-string v4, "nexus_bad"

    .line 78
    invoke-static {v1, v4, v2}, Lorg/vekendian/nexus/link/AgentHost;->tok(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v14

    .line 79
    invoke-static/range {p1 .. p1}, Lorg/vekendian/nexus/modules/NexusHost;->accentColor(Landroid/content/Context;)I

    move-result v15

    .line 81
    new-instance v7, Landroid/widget/LinearLayout;

    invoke-direct {v7, v8}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 82
    invoke-virtual {v7, v3}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v6, 0x10

    .line 83
    invoke-static {v8, v6}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result v1

    .line 84
    invoke-virtual {v7, v1, v1, v1, v1}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 87
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v8}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 88
    invoke-virtual {v1, v10}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 89
    invoke-virtual {v1, v6}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 90
    new-instance v2, Landroid/widget/ImageView;

    invoke-direct {v2, v8}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    const-string v4, "nexus_ic_agent"

    const-string v5, "drawable"

    .line 91
    invoke-static {v8, v4, v5}, Lorg/vekendian/nexus/link/AgentHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v4

    if-eqz v4, :cond_9a

    .line 93
    invoke-virtual {v2, v4}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 95
    :cond_9a
    invoke-static {v15}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v4

    invoke-virtual {v2, v4}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    const/16 v4, 0x1e

    .line 96
    invoke-static {v8, v4}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result v4

    .line 97
    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v6, v4, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v1, v2, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 98
    new-instance v2, Landroid/widget/LinearLayout;

    invoke-direct {v2, v8}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 99
    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const-string v4, "nexus_str_tab_agent"

    const-string v6, "Agent"

    .line 100
    invoke-static {v8, v4, v6}, Lorg/vekendian/nexus/link/AgentHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const/16 v6, 0x14

    invoke-static {v8, v4, v6, v11, v10}, Lorg/vekendian/nexus/link/AgentHost;->line(Landroid/content/Context;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object v4

    .line 102
    sget-object v6, Landroid/graphics/Typeface;->DEFAULT_BOLD:Landroid/graphics/Typeface;

    invoke-virtual {v4, v6}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 103
    invoke-virtual {v2, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    const-string v4, "nexus_str_link_section"

    const-string v6, "Nexus Link"

    .line 104
    invoke-static {v8, v4, v6}, Lorg/vekendian/nexus/link/AgentHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const/16 v6, 0xc

    invoke-static {v8, v4, v6, v12, v10}, Lorg/vekendian/nexus/link/AgentHost;->line(Landroid/content/Context;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object v4

    invoke-virtual {v2, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 106
    new-instance v4, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v10, -0x2

    invoke-direct {v4, v10, v10}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/16 v9, 0xa

    .line 109
    invoke-static {v8, v9}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result v10

    iput v10, v4, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 110
    invoke-virtual {v1, v2, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 111
    invoke-virtual {v7, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 114
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->running()Z

    move-result v1

    .line 115
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->problem()Ljava/lang/String;

    move-result-object v2

    .line 116
    new-instance v4, Landroid/widget/LinearLayout;

    invoke-direct {v4, v8}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 117
    invoke-virtual {v4, v3}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v10, 0xe

    .line 118
    invoke-static {v8, v10}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result v9

    invoke-static {v8, v6}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result v3

    move/from16 v19, v14

    invoke-static {v8, v10}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result v14

    invoke-static {v8, v6}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result v10

    invoke-virtual {v4, v9, v3, v14, v10}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    const-string v3, "nexus_bg_card"

    .line 119
    invoke-static {v8, v3, v5}, Lorg/vekendian/nexus/link/AgentHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v3

    if-eqz v3, :cond_124

    .line 121
    invoke-virtual {v4, v3}, Landroid/widget/LinearLayout;->setBackgroundResource(I)V

    .line 123
    :cond_124
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v5, -0x2

    const/4 v9, -0x1

    invoke-direct {v3, v9, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/16 v5, 0xe

    .line 126
    invoke-static {v8, v5}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result v9

    iput v9, v3, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 127
    invoke-virtual {v4, v3}, Landroid/widget/LinearLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 129
    new-instance v3, Landroid/widget/LinearLayout;

    invoke-direct {v3, v8}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v5, 0x0

    .line 130
    invoke-virtual {v3, v5}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v9, 0x10

    .line 131
    invoke-virtual {v3, v9}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 132
    new-instance v5, Landroid/view/View;

    invoke-direct {v5, v8}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 133
    new-instance v10, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v10}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    const/4 v14, 0x1

    .line 134
    invoke-virtual {v10, v14}, Landroid/graphics/drawable/GradientDrawable;->setShape(I)V

    if-eqz v1, :cond_156

    move v14, v13

    goto :goto_15c

    :cond_156
    if-eqz v2, :cond_15b

    move/from16 v14, v19

    goto :goto_15c

    :cond_15b
    move v14, v12

    .line 135
    :goto_15c
    invoke-virtual {v10, v14}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 136
    invoke-virtual {v5, v10}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 137
    new-instance v10, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v14, 0xa

    .line 138
    invoke-static {v8, v14}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result v9

    invoke-static {v8, v14}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result v6

    invoke-direct {v10, v9, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 139
    invoke-static {v8, v14}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result v6

    iput v6, v10, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 140
    invoke-virtual {v3, v5, v10}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    if-eqz v1, :cond_1aa

    const-string v2, "nexus_str_link_listening"

    const-string v5, "Listening on %1$s"

    .line 143
    invoke-static {v8, v2, v5}, Lorg/vekendian/nexus/link/AgentHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 144
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->address()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, ":"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->port()I

    move-result v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const-string v6, "%1$s"

    invoke-virtual {v2, v6, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v2

    :goto_1a6
    const/16 v5, 0xe

    const/4 v6, 0x0

    goto :goto_1d2

    :cond_1aa
    if-eqz v2, :cond_1c9

    .line 146
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "nexus_str_link_bind_failed"

    const-string v9, "Could not start"

    invoke-static {v8, v6, v9}, Lorg/vekendian/nexus/link/AgentHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, ": "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    goto :goto_1a6

    :cond_1c9
    const-string v2, "nexus_str_link_not_listening"

    const-string v5, "Not listening"

    .line 149
    invoke-static {v8, v2, v5}, Lorg/vekendian/nexus/link/AgentHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    goto :goto_1a6

    .line 151
    :goto_1d2
    invoke-static {v8, v2, v5, v11, v6}, Lorg/vekendian/nexus/link/AgentHost;->line(Landroid/content/Context;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object v2

    invoke-virtual {v3, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 152
    invoke-virtual {v4, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 154
    new-instance v2, Landroid/widget/Button;

    invoke-direct {v2, v8}, Landroid/widget/Button;-><init>(Landroid/content/Context;)V

    const-string v9, "nexus_str_link_turn_off"

    const-string v10, "nexus_str_link_turn_on"

    if-eqz v1, :cond_1e9

    move-object v3, v9

    goto :goto_1ea

    :cond_1e9
    move-object v3, v10

    :goto_1ea
    const-string v14, "Turn off"

    const-string v18, "Turn on"

    if-eqz v1, :cond_1f2

    move-object v5, v14

    goto :goto_1f4

    :cond_1f2
    move-object/from16 v5, v18

    .line 155
    :goto_1f4
    invoke-static {v8, v3, v5}, Lorg/vekendian/nexus/link/AgentHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    const/4 v3, 0x0

    .line 157
    invoke-virtual {v2, v3}, Landroid/widget/Button;->setAllCaps(Z)V

    if-eqz v1, :cond_205

    .line 159
    invoke-static {v8, v2, v11}, Lorg/vekendian/nexus/link/AgentHost;->styleQuiet(Landroid/content/Context;Landroid/widget/Button;I)V

    goto :goto_208

    .line 161
    :cond_205
    invoke-static {v8, v2, v15}, Lorg/vekendian/nexus/link/AgentHost;->stylePrimary(Landroid/content/Context;Landroid/widget/Button;I)V

    .line 163
    :goto_208
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v5, 0x2e

    .line 164
    invoke-static {v8, v5}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result v5

    const/4 v6, -0x1

    invoke-direct {v3, v6, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/16 v6, 0xc

    .line 165
    invoke-static {v8, v6}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result v5

    iput v5, v3, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 166
    invoke-virtual {v2, v3}, Landroid/widget/Button;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 167
    new-instance v3, Lorg/vekendian/nexus/link/AgentHost$1;

    invoke-direct {v3, v1, v8, v0}, Lorg/vekendian/nexus/link/AgentHost$1;-><init>(ZLandroid/content/Context;Landroid/view/ViewGroup;)V

    invoke-virtual {v2, v3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 177
    invoke-virtual {v4, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 178
    invoke-virtual {v7, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 181
    invoke-static/range {p1 .. p1}, Lorg/vekendian/nexus/link/AgentHost;->cardOf(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v5

    const-string v2, "nexus_str_agent_connection"

    const-string v3, "Connection"

    .line 183
    invoke-static {v8, v2, v3}, Lorg/vekendian/nexus/link/AgentHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 182
    invoke-static {v8, v2, v11}, Lorg/vekendian/nexus/link/AgentHost;->section(Landroid/content/Context;Ljava/lang/String;I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    .line 184
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v4, -0x2

    const/4 v6, -0x1

    invoke-direct {v3, v6, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    const/4 v3, 0x4

    .line 187
    invoke-static {v8, v3}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result v3

    const/4 v4, 0x0

    invoke-virtual {v2, v4, v4, v4, v3}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 188
    invoke-virtual {v5, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 189
    invoke-static/range {p1 .. p1}, Lorg/vekendian/nexus/link/LinkHost;->displayAddress(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v3

    if-eqz v1, :cond_260

    .line 191
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->port()I

    move-result v1

    goto :goto_264

    :cond_260
    invoke-static/range {p1 .. p1}, Lorg/vekendian/nexus/link/LinkHost;->rememberedPort(Landroid/content/Context;)I

    move-result v1

    .line 190
    :goto_264
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v6

    .line 192
    invoke-static/range {p1 .. p1}, Lorg/vekendian/nexus/link/LinkHost;->token(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v4

    const-string v1, "nexus_str_link_address"

    const-string v2, "Address"

    .line 193
    invoke-static {v8, v1, v2}, Lorg/vekendian/nexus/link/AgentHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    new-instance v1, Lorg/vekendian/nexus/link/AgentHost$2;

    invoke-direct {v1, v8, v3}, Lorg/vekendian/nexus/link/AgentHost$2;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    move-object/from16 v20, v1

    move-object/from16 v1, p1

    move-object/from16 v21, v9

    move-object v9, v4

    move v4, v11

    move-object/from16 v22, v10

    move-object v10, v5

    move v5, v12

    move-object/from16 v23, v14

    move/from16 v16, v15

    const/16 v15, 0x10

    move-object v14, v6

    move-object/from16 v6, v20

    invoke-static/range {v1 .. v6}, Lorg/vekendian/nexus/link/AgentHost;->detailRow(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;IILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v10, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    const-string v1, "nexus_str_link_port"

    const-string v2, "Port"

    .line 199
    invoke-static {v8, v1, v2}, Lorg/vekendian/nexus/link/AgentHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    new-instance v6, Lorg/vekendian/nexus/link/AgentHost$3;

    invoke-direct {v6, v8, v14}, Lorg/vekendian/nexus/link/AgentHost$3;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    move-object/from16 v1, p1

    move-object v3, v14

    invoke-static/range {v1 .. v6}, Lorg/vekendian/nexus/link/AgentHost;->detailRow(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;IILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v10, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 205
    invoke-static/range {p1 .. p1}, Lorg/vekendian/nexus/link/AgentHost;->actionRow(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    const-string v2, "nexus_str_link_port_new"

    const-string v3, "New port"

    .line 207
    invoke-static {v8, v2, v3}, Lorg/vekendian/nexus/link/AgentHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 206
    invoke-static {v8, v2, v11}, Lorg/vekendian/nexus/link/AgentHost;->quietButton(Landroid/content/Context;Ljava/lang/String;I)Landroid/widget/Button;

    move-result-object v2

    .line 208
    new-instance v3, Lorg/vekendian/nexus/link/AgentHost$4;

    invoke-direct {v3, v8, v0}, Lorg/vekendian/nexus/link/AgentHost$4;-><init>(Landroid/content/Context;Landroid/view/ViewGroup;)V

    invoke-virtual {v2, v3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 218
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 219
    invoke-virtual {v10, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    const-string v1, "nexus_str_link_token"

    const-string v2, "Token"

    .line 221
    invoke-static {v8, v1, v2}, Lorg/vekendian/nexus/link/AgentHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    new-instance v6, Lorg/vekendian/nexus/link/AgentHost$5;

    invoke-direct {v6, v8, v9}, Lorg/vekendian/nexus/link/AgentHost$5;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    move-object/from16 v1, p1

    move-object v3, v9

    invoke-static/range {v1 .. v6}, Lorg/vekendian/nexus/link/AgentHost;->detailRow(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;IILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v10, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 227
    invoke-static/range {p1 .. p1}, Lorg/vekendian/nexus/link/AgentHost;->actionRow(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    const-string v2, "nexus_str_link_rotate_token"

    const-string v3, "Rotate token"

    .line 229
    invoke-static {v8, v2, v3}, Lorg/vekendian/nexus/link/AgentHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 228
    invoke-static {v8, v2, v11}, Lorg/vekendian/nexus/link/AgentHost;->quietButton(Landroid/content/Context;Ljava/lang/String;I)Landroid/widget/Button;

    move-result-object v2

    .line 230
    new-instance v3, Lorg/vekendian/nexus/link/AgentHost$6;

    invoke-direct {v3, v8, v0}, Lorg/vekendian/nexus/link/AgentHost$6;-><init>(Landroid/content/Context;Landroid/view/ViewGroup;)V

    invoke-virtual {v2, v3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 236
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 237
    invoke-virtual {v10, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 243
    invoke-static/range {p1 .. p1}, Lorg/vekendian/nexus/link/LinkHost;->wireless(Landroid/content/Context;)Z

    move-result v9

    if-eqz v9, :cond_308

    const-string v1, "nexus_str_link_wireless_on"

    goto :goto_30a

    :cond_308
    const-string v1, "nexus_str_link_wireless_off"

    :goto_30a
    if-eqz v9, :cond_30f

    const-string v2, "Wireless on (encrypted Wi-Fi)"

    goto :goto_311

    :cond_30f
    const-string v2, "Wireless off (loopback only)"

    .line 244
    :goto_311
    invoke-static {v8, v1, v2}, Lorg/vekendian/nexus/link/AgentHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v1, "nexus_str_link_wireless"

    const-string v2, "Wireless (Wi-Fi)"

    .line 250
    invoke-static {v8, v1, v2}, Lorg/vekendian/nexus/link/AgentHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    new-instance v6, Lorg/vekendian/nexus/link/AgentHost$7;

    invoke-direct {v6, v8, v3}, Lorg/vekendian/nexus/link/AgentHost$7;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    move-object/from16 v1, p1

    move v4, v11

    move v5, v12

    .line 249
    invoke-static/range {v1 .. v6}, Lorg/vekendian/nexus/link/AgentHost;->detailRow(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;IILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v10, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 256
    invoke-static/range {p1 .. p1}, Lorg/vekendian/nexus/link/AgentHost;->actionRow(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v1

    if-eqz v9, :cond_336

    move-object/from16 v2, v21

    goto :goto_338

    :cond_336
    move-object/from16 v2, v22

    :goto_338
    if-eqz v9, :cond_33d

    move-object/from16 v14, v23

    goto :goto_33f

    :cond_33d
    move-object/from16 v14, v18

    .line 258
    :goto_33f
    invoke-static {v8, v2, v14}, Lorg/vekendian/nexus/link/AgentHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 257
    invoke-static {v8, v2, v11}, Lorg/vekendian/nexus/link/AgentHost;->quietButton(Landroid/content/Context;Ljava/lang/String;I)Landroid/widget/Button;

    move-result-object v2

    .line 261
    new-instance v3, Lorg/vekendian/nexus/link/AgentHost$8;

    invoke-direct {v3, v8, v0}, Lorg/vekendian/nexus/link/AgentHost$8;-><init>(Landroid/content/Context;Landroid/view/ViewGroup;)V

    invoke-virtual {v2, v3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 267
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 268
    invoke-virtual {v10, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 269
    invoke-static/range {p1 .. p1}, Lorg/vekendian/nexus/link/LinkHost;->fingerprint(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v3

    .line 270
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_377

    const-string v1, "nexus_str_link_fingerprint"

    const-string v2, "Certificate fingerprint"

    .line 272
    invoke-static {v8, v1, v2}, Lorg/vekendian/nexus/link/AgentHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    new-instance v6, Lorg/vekendian/nexus/link/AgentHost$9;

    invoke-direct {v6, v8, v3}, Lorg/vekendian/nexus/link/AgentHost$9;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    move-object/from16 v1, p1

    move v4, v11

    move v5, v12

    .line 271
    invoke-static/range {v1 .. v6}, Lorg/vekendian/nexus/link/AgentHost;->detailRow(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;IILandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v10, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 279
    :cond_377
    invoke-virtual {v7, v10}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 282
    invoke-static/range {p1 .. p1}, Lorg/vekendian/nexus/link/AgentHost;->cardOf(Landroid/content/Context;)Landroid/widget/LinearLayout;

    move-result-object v10

    .line 283
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v8}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v2, 0x0

    .line 284
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 285
    invoke-virtual {v1, v15}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 286
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v4, -0x2

    const/4 v5, -0x1

    invoke-direct {v3, v5, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 289
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    const-string v3, "nexus_str_link_activity"

    const-string v5, "Activity"

    .line 291
    invoke-static {v8, v3, v5}, Lorg/vekendian/nexus/link/AgentHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 290
    invoke-static {v8, v3, v15, v11, v2}, Lorg/vekendian/nexus/link/AgentHost;->line(Landroid/content/Context;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object v3

    .line 292
    sget-object v5, Landroid/graphics/Typeface;->DEFAULT_BOLD:Landroid/graphics/Typeface;

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 293
    new-instance v5, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-direct {v5, v2, v4, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 296
    invoke-virtual {v1, v3, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    const-string v2, "nexus_str_agent_all_activity"

    const-string v3, "All activity"

    .line 298
    invoke-static {v8, v2, v3}, Lorg/vekendian/nexus/link/AgentHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 297
    invoke-static {v8, v2, v11}, Lorg/vekendian/nexus/link/AgentHost;->quietButton(Landroid/content/Context;Ljava/lang/String;I)Landroid/widget/Button;

    move-result-object v2

    .line 299
    new-instance v3, Lorg/vekendian/nexus/link/AgentHost$10;

    invoke-direct {v3, v8}, Lorg/vekendian/nexus/link/AgentHost$10;-><init>(Landroid/content/Context;)V

    invoke-virtual {v2, v3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 304
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 305
    invoke-virtual {v10, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 307
    invoke-static {}, Lorg/vekendian/nexus/link/LinkActivity;->snapshot()Ljava/util/List;

    move-result-object v14

    .line 308
    invoke-interface {v14}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_3e5

    const-string v1, "nexus_str_link_activity_empty"

    const-string v2, "No agent activity yet"

    .line 309
    invoke-static {v8, v1, v2}, Lorg/vekendian/nexus/link/AgentHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/16 v2, 0xd

    const/4 v3, 0x0

    invoke-static {v8, v1, v2, v12, v3}, Lorg/vekendian/nexus/link/AgentHost;->line(Landroid/content/Context;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object v1

    invoke-virtual {v10, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    :cond_3e5
    const/16 v1, 0x8

    .line 312
    invoke-interface {v14}, Ljava/util/List;->size()I

    move-result v2

    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    move-result v6

    const/4 v5, 0x0

    :goto_3f0
    if-ge v5, v6, :cond_416

    .line 314
    invoke-interface {v14, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Lorg/vekendian/nexus/link/LinkActivity$Entry;

    move-object/from16 v1, p1

    move v3, v11

    move v4, v12

    move/from16 v17, v5

    move v5, v13

    move/from16 v18, v6

    move/from16 v6, v19

    move-object v15, v7

    move/from16 v7, v16

    invoke-static/range {v1 .. v7}, Lorg/vekendian/nexus/link/AgentHost;->entryRow(Landroid/content/Context;Lorg/vekendian/nexus/link/LinkActivity$Entry;IIIII)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v10, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    add-int/lit8 v5, v17, 0x1

    move-object v7, v15

    move/from16 v6, v18

    const/16 v15, 0x10

    goto :goto_3f0

    :cond_416
    move-object v15, v7

    .line 316
    invoke-virtual {v15, v10}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    if-eqz v9, :cond_41f

    const-string v1, "nexus_str_link_wireless_hint"

    goto :goto_421

    :cond_41f
    const-string v1, "nexus_str_link_hint"

    :goto_421
    if-eqz v9, :cond_426

    const-string v2, "Wireless exposes this server to your Wi-Fi network over encrypted HTTPS. Only connect clients you trust; scripts run with full GameGuardian access."

    goto :goto_428

    :cond_426
    const-string v2, ""

    .line 318
    :goto_428
    invoke-static {v8, v1, v2}, Lorg/vekendian/nexus/link/AgentHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/16 v2, 0xc

    const/4 v3, 0x0

    invoke-static {v8, v1, v2, v12, v3}, Lorg/vekendian/nexus/link/AgentHost;->line(Landroid/content/Context;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object v1

    .line 323
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x2

    const/4 v4, -0x1

    invoke-direct {v2, v4, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/16 v3, 0x10

    .line 326
    invoke-static {v8, v3}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result v3

    iput v3, v2, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 327
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 328
    invoke-virtual {v15, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 330
    new-instance v1, Landroid/widget/ScrollView;

    invoke-direct {v1, v8}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 331
    invoke-virtual {v1, v15}, Landroid/widget/ScrollView;->addView(Landroid/view/View;)V

    .line 332
    new-instance v2, Landroid/view/ViewGroup$LayoutParams;

    invoke-direct {v2, v4, v4}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v1, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method private static cardOf(Landroid/content/Context;)Landroid/widget/LinearLayout;
    .registers 7

    .line 339
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v1, 0x1

    .line 340
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v1, 0xe

    .line 341
    invoke-static {p0, v1}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result v2

    const/16 v3, 0xc

    invoke-static {p0, v3}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result v4

    invoke-static {p0, v1}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result v5

    invoke-static {p0, v3}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result v3

    invoke-virtual {v0, v2, v4, v5, v3}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    const-string v2, "nexus_bg_card"

    const-string v3, "drawable"

    .line 342
    invoke-static {p0, v2, v3}, Lorg/vekendian/nexus/link/AgentHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v2

    if-eqz v2, :cond_2d

    .line 344
    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setBackgroundResource(I)V

    .line 346
    :cond_2d
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x1

    const/4 v4, -0x2

    invoke-direct {v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 349
    invoke-static {p0, v1}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result p0

    iput p0, v2, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 350
    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-object v0
.end method

.method private static copy(Landroid/content/Context;Ljava/lang/String;)V
    .registers 4

    :try_start_0
    const-string v0, "clipboard"

    .line 525
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/ClipboardManager;

    if-eqz v0, :cond_13

    const-string v1, "Nexus Link"

    .line 527
    invoke-static {v1, p1}, Landroid/content/ClipData;->newPlainText(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/ClipData;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/content/ClipboardManager;->setPrimaryClip(Landroid/content/ClipData;)V

    :cond_13
    const-string p1, "nexus_str_link_copied"

    const-string v0, "Copied"

    .line 529
    invoke-static {p0, p1, v0}, Lorg/vekendian/nexus/link/AgentHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x1

    invoke-static {p0, p1, v0}, Lorg/vekendian/nexus/modules/NexusToast;->show(Landroid/content/Context;Ljava/lang/String;I)V
    :try_end_1f
    .catchall {:try_start_0 .. :try_end_1f} :catchall_1f

    :catchall_1f
    return-void
.end method

.method private static detailRow(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;IILandroid/view/View$OnClickListener;)Landroid/view/View;
    .registers 12

    .line 369
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v1, 0x0

    .line 370
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v2, 0x10

    .line 371
    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 372
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x1

    const/4 v4, -0x2

    invoke-direct {v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/4 v3, 0x5

    .line 375
    invoke-static {p0, v3}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result v5

    iput v5, v2, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 376
    invoke-static {p0, v3}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result v3

    iput v3, v2, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 377
    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    const/16 v2, 0xd

    .line 378
    invoke-static {p0, p1, v2, p4, v1}, Lorg/vekendian/nexus/link/AgentHost;->line(Landroid/content/Context;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object p1

    .line 379
    new-instance p4, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v3, 0x54

    .line 380
    invoke-static {p0, v3}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result v3

    invoke-direct {p4, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 381
    invoke-virtual {v0, p1, p4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    const/4 p1, 0x1

    .line 382
    invoke-static {p0, p2, v2, p3, p1}, Lorg/vekendian/nexus/link/AgentHost;->line(Landroid/content/Context;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object p2

    .line 383
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 384
    sget-object p1, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 385
    new-instance p1, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 p4, 0x3f800000    # 1.0f

    invoke-direct {p1, v1, v4, p4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 387
    invoke-virtual {v0, p2, p1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    const-string p1, "nexus_str_link_copy"

    const-string p2, "Copy"

    .line 388
    invoke-static {p0, p1, p2}, Lorg/vekendian/nexus/link/AgentHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1, p3}, Lorg/vekendian/nexus/link/AgentHost;->quietButton(Landroid/content/Context;Ljava/lang/String;I)Landroid/widget/Button;

    move-result-object p0

    .line 389
    invoke-virtual {p0, p5}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 390
    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    return-object v0
.end method

.method private static dp(Landroid/content/Context;I)I
    .registers 2

    int-to-float p1, p1

    .line 561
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

.method private static entryRow(Landroid/content/Context;Lorg/vekendian/nexus/link/LinkActivity$Entry;IIIII)Landroid/view/View;
    .registers 13

    .line 396
    new-instance p2, Landroid/widget/LinearLayout;

    invoke-direct {p2, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v0, 0x1

    .line 397
    invoke-virtual {p2, v0}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/4 v1, 0x6

    .line 398
    invoke-static {p0, v1}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result v2

    invoke-static {p0, v1}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result v1

    const/4 v3, 0x0

    invoke-virtual {p2, v3, v2, v3, v1}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 400
    iget-object v1, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->status:Ljava/lang/String;

    const-string v2, "ok"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_21

    goto :goto_3a

    .line 402
    :cond_21
    iget-object p4, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->status:Ljava/lang/String;

    const-string v1, "error"

    invoke-virtual {v1, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_2d

    move p4, p5

    goto :goto_3a

    .line 404
    :cond_2d
    iget-object p4, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->status:Ljava/lang/String;

    const-string p5, "interrupted"

    invoke-virtual {p5, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_39

    move p4, p6

    goto :goto_3a

    :cond_39
    move p4, p3

    .line 407
    :goto_3a
    new-instance p5, Ljava/lang/StringBuilder;

    invoke-direct {p5}, Ljava/lang/StringBuilder;-><init>()V

    sget-object p6, Lorg/vekendian/nexus/link/AgentHost;->TIME:Ljava/text/SimpleDateFormat;

    new-instance v1, Ljava/util/Date;

    iget-wide v4, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->time:J

    invoke-direct {v1, v4, v5}, Ljava/util/Date;-><init>(J)V

    invoke-virtual {p6, v1}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object p6

    invoke-virtual {p5, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p6, "  "

    invoke-virtual {p5, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 408
    iget-object p6, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->requestId:Ljava/lang/String;

    invoke-virtual {p6}, Ljava/lang/String;->length()I

    move-result p6

    const-string v1, " \u00b7 "

    if-lez p6, :cond_78

    .line 409
    new-instance p6, Ljava/lang/StringBuilder;

    invoke-direct {p6}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->kind:Ljava/lang/String;

    invoke-virtual {p6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->requestId:Ljava/lang/String;

    invoke-virtual {p6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p6

    goto :goto_89

    .line 410
    :cond_78
    new-instance p6, Ljava/lang/StringBuilder;

    invoke-direct {p6}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->kind:Ljava/lang/String;

    invoke-virtual {p6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p6

    :goto_89
    invoke-virtual {p5, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p6, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->status:Ljava/lang/String;

    invoke-virtual {p5, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->ms:J

    invoke-virtual {p5, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p6, " ms"

    invoke-virtual {p5, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p5

    const/16 p6, 0xc

    .line 412
    invoke-static {p0, p5, p6, p4, v0}, Lorg/vekendian/nexus/link/AgentHost;->line(Landroid/content/Context;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object p4

    .line 413
    invoke-virtual {p2, p4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 414
    iget-object p4, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->error:Ljava/lang/String;

    if-eqz p4, :cond_ba

    iget-object p4, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->error:Ljava/lang/String;

    invoke-virtual {p4}, Ljava/lang/String;->length()I

    move-result p4

    if-lez p4, :cond_ba

    .line 415
    iget-object p1, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->error:Ljava/lang/String;

    goto :goto_bc

    :cond_ba
    iget-object p1, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->input:Ljava/lang/String;

    .line 414
    :goto_bc
    invoke-static {p1}, Lorg/vekendian/nexus/link/AgentHost;->previewOf(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 416
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p4

    if-lez p4, :cond_cd

    .line 417
    invoke-static {p0, p1, p6, p3, v3}, Lorg/vekendian/nexus/link/AgentHost;->line(Landroid/content/Context;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object p0

    invoke-virtual {p2, p0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    :cond_cd
    return-object p2
.end method

.method private static lighten(I)I
    .registers 6

    .line 515
    invoke-static {p0}, Landroid/graphics/Color;->red(I)I

    move-result v0

    int-to-float v0, v0

    const v1, 0x3f970a3d    # 1.18f

    mul-float v0, v0, v1

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    const/16 v2, 0xff

    invoke-static {v2, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    .line 516
    invoke-static {p0}, Landroid/graphics/Color;->green(I)I

    move-result v3

    int-to-float v3, v3

    mul-float v3, v3, v1

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result v3

    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    move-result v3

    .line 517
    invoke-static {p0}, Landroid/graphics/Color;->blue(I)I

    move-result v4

    int-to-float v4, v4

    mul-float v4, v4, v1

    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    move-result v1

    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    move-result v1

    .line 519
    invoke-static {p0}, Landroid/graphics/Color;->alpha(I)I

    move-result p0

    .line 518
    invoke-static {p0, v0, v3, v1}, Landroid/graphics/Color;->argb(IIII)I

    move-result p0

    return p0
.end method

.method private static line(Landroid/content/Context;Ljava/lang/String;IIZ)Landroid/widget/TextView;
    .registers 6

    .line 537
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    if-nez p1, :cond_9

    const-string p1, ""

    .line 538
    :cond_9
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    int-to-float p1, p2

    .line 539
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 540
    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setTextColor(I)V

    if-eqz p4, :cond_1a

    .line 542
    sget-object p1, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    :cond_1a
    const/4 p1, 0x2

    .line 544
    invoke-static {p0, p1}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result p2

    invoke-static {p0, p1}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result p0

    const/4 p1, 0x0

    invoke-virtual {v0, p1, p2, p1, p0}, Landroid/widget/TextView;->setPadding(IIII)V

    return-object v0
.end method

.method public static onTabShown(Landroid/view/View;)V
    .registers 4

    if-nez p0, :cond_3

    return-void

    .line 52
    :cond_3
    :try_start_3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "nexus_panel_agent"

    const-string v2, "id"

    .line 53
    invoke-static {v0, v1, v2}, Lorg/vekendian/nexus/link/AgentHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    if-nez v1, :cond_13

    const/4 p0, 0x0

    goto :goto_17

    .line 54
    :cond_13
    invoke-virtual {p0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    .line 55
    :goto_17
    instance-of v1, p0, Landroid/view/ViewGroup;

    if-eqz v1, :cond_29

    .line 56
    check-cast p0, Landroid/view/ViewGroup;

    invoke-static {p0, v0}, Lorg/vekendian/nexus/link/AgentHost;->buildPanel(Landroid/view/ViewGroup;Landroid/content/Context;)V
    :try_end_20
    .catchall {:try_start_3 .. :try_end_20} :catchall_21

    goto :goto_29

    :catchall_21
    move-exception p0

    const-string v0, "NexusAgent"

    const-string v1, "onTabShown failed"

    .line 59
    invoke-static {v0, v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_29
    :goto_29
    return-void
.end method

.method private static previewOf(Ljava/lang/String;)Ljava/lang/String;
    .registers 7

    const-string v0, ""

    if-nez p0, :cond_5

    return-object v0

    :cond_5
    const-string v1, "\n"

    .line 426
    invoke-virtual {p0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p0

    array-length v1, p0

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_e
    if-ge v3, v1, :cond_3d

    aget-object v4, p0, v3

    .line 427
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v4

    .line 428
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v5

    if-lez v5, :cond_3a

    .line 429
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result p0

    const/16 v0, 0x48

    if-le p0, v0, :cond_39

    .line 430
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\u2026"

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    :cond_39
    return-object v4

    :cond_3a
    add-int/lit8 v3, v3, 0x1

    goto :goto_e

    :cond_3d
    return-object v0
.end method

.method private static primaryPill(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;
    .registers 3

    .line 479
    invoke-static {p1}, Lorg/vekendian/nexus/link/AgentHost;->lighten(I)I

    move-result v0

    invoke-static {p0, p1, v0}, Lorg/vekendian/nexus/link/AgentHost;->stateful(Landroid/content/Context;II)Landroid/graphics/drawable/Drawable;

    move-result-object p0

    return-object p0
.end method

.method private static quietButton(Landroid/content/Context;Ljava/lang/String;I)Landroid/widget/Button;
    .registers 4

    .line 470
    new-instance v0, Landroid/widget/Button;

    invoke-direct {v0, p0}, Landroid/widget/Button;-><init>(Landroid/content/Context;)V

    .line 471
    invoke-virtual {v0, p1}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    const/4 p1, 0x0

    .line 472
    invoke-virtual {v0, p1}, Landroid/widget/Button;->setAllCaps(Z)V

    const/16 p1, 0x28

    .line 473
    invoke-static {p0, p1}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result p1

    invoke-virtual {v0, p1}, Landroid/widget/Button;->setMinHeight(I)V

    .line 474
    invoke-static {p0, v0, p2}, Lorg/vekendian/nexus/link/AgentHost;->styleQuiet(Landroid/content/Context;Landroid/widget/Button;I)V

    return-object v0
.end method

.method private static quietPill(Landroid/content/Context;)Landroid/graphics/drawable/Drawable;
    .registers 3

    const-string v0, "nexus_divider"

    const v1, -0xc5c5c0

    .line 483
    invoke-static {p0, v0, v1}, Lorg/vekendian/nexus/link/AgentHost;->tok(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v0

    const/4 v1, 0x0

    .line 484
    invoke-static {p0, v1, v0}, Lorg/vekendian/nexus/link/AgentHost;->stateful(Landroid/content/Context;II)Landroid/graphics/drawable/Drawable;

    move-result-object p0

    return-object p0
.end method

.method private static resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I
    .registers 4

    .line 566
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    .line 567
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    .line 566
    invoke-virtual {v0, p1, p2, p0}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result p0
    :try_end_c
    .catchall {:try_start_0 .. :try_end_c} :catchall_d

    return p0

    :catchall_d
    const/4 p0, 0x0

    return p0
.end method

.method private static section(Landroid/content/Context;Ljava/lang/String;I)Landroid/view/View;
    .registers 5

    const/16 v0, 0x10

    const/4 v1, 0x0

    .line 355
    invoke-static {p0, p1, v0, p2, v1}, Lorg/vekendian/nexus/link/AgentHost;->line(Landroid/content/Context;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object p1

    .line 356
    sget-object p2, Landroid/graphics/Typeface;->DEFAULT_BOLD:Landroid/graphics/Typeface;

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 357
    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v0, -0x1

    const/4 v1, -0x2

    invoke-direct {p2, v0, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/16 v0, 0x12

    .line 360
    invoke-static {p0, v0}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result v0

    iput v0, p2, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    const/4 v0, 0x6

    .line 361
    invoke-static {p0, v0}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result p0

    iput p0, p2, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 362
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-object p1
.end method

.method private static shape(Landroid/content/Context;II)Landroid/graphics/drawable/GradientDrawable;
    .registers 5

    .line 502
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    const/4 v1, 0x0

    .line 503
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setShape(I)V

    const/16 v1, 0xa

    .line 504
    invoke-static {p0, v1}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    if-eqz p1, :cond_18

    .line 506
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    :cond_18
    if-eqz p2, :cond_22

    const/4 p1, 0x1

    .line 509
    invoke-static {p0, p1}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result p0

    invoke-virtual {v0, p0, p2}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    :cond_22
    return-object v0
.end method

.method private static stateful(Landroid/content/Context;II)Landroid/graphics/drawable/Drawable;
    .registers 8

    .line 489
    new-instance v0, Landroid/graphics/drawable/StateListDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/StateListDrawable;-><init>()V

    if-eqz p1, :cond_9

    move v1, p2

    goto :goto_a

    :cond_9
    move v1, p1

    :goto_a
    const/4 v2, 0x0

    if-eqz p1, :cond_f

    const/4 v3, 0x0

    goto :goto_10

    :cond_f
    move v3, p2

    .line 490
    :goto_10
    invoke-static {p0, v1, v3}, Lorg/vekendian/nexus/link/AgentHost;->shape(Landroid/content/Context;II)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    if-nez p1, :cond_23

    const v1, -0xd5d5d2

    const-string v3, "nexus_surface_high"

    .line 493
    invoke-static {p0, v3, v1}, Lorg/vekendian/nexus/link/AgentHost;->tok(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v1

    .line 494
    invoke-static {p0, v1, p2}, Lorg/vekendian/nexus/link/AgentHost;->shape(Landroid/content/Context;II)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    :cond_23
    const/4 v3, 0x1

    new-array v3, v3, [I

    const v4, 0x10100a7

    aput v4, v3, v2

    .line 496
    invoke-virtual {v0, v3, v1}, Landroid/graphics/drawable/StateListDrawable;->addState([ILandroid/graphics/drawable/Drawable;)V

    new-array v1, v2, [I

    if-eqz p1, :cond_33

    const/4 p2, 0x0

    .line 497
    :cond_33
    invoke-static {p0, p1, p2}, Lorg/vekendian/nexus/link/AgentHost;->shape(Landroid/content/Context;II)Landroid/graphics/drawable/GradientDrawable;

    move-result-object p0

    invoke-virtual {v0, v1, p0}, Landroid/graphics/drawable/StateListDrawable;->addState([ILandroid/graphics/drawable/Drawable;)V

    return-object v0
.end method

.method private static stylePrimary(Landroid/content/Context;Landroid/widget/Button;I)V
    .registers 5

    const-string v0, "nexus_accent_button"

    .line 449
    invoke-virtual {p1, v0}, Landroid/widget/Button;->setTag(Ljava/lang/Object;)V

    const-string v0, "nexus_bg_primary"

    const-string v1, "drawable"

    .line 450
    invoke-static {p0, v0, v1}, Lorg/vekendian/nexus/link/AgentHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    if-eqz v0, :cond_1f

    .line 453
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    .line 454
    invoke-virtual {v0, p2}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    goto :goto_20

    :cond_1f
    const/4 v0, 0x0

    :goto_20
    if-eqz v0, :cond_23

    goto :goto_27

    .line 456
    :cond_23
    invoke-static {p0, p2}, Lorg/vekendian/nexus/link/AgentHost;->primaryPill(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    :goto_27
    invoke-virtual {p1, v0}, Landroid/widget/Button;->setBackground(Landroid/graphics/drawable/Drawable;)V

    const-string p2, "nexus_on_orange"

    const-string v0, "color"

    .line 457
    invoke-static {p0, p2, v0}, Lorg/vekendian/nexus/link/AgentHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p2

    if-eqz p2, :cond_3d

    .line 458
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getColor(I)I

    move-result p2

    goto :goto_40

    :cond_3d
    const p2, -0xe5e5e4

    :goto_40
    invoke-virtual {p1, p2}, Landroid/widget/Button;->setTextColor(I)V

    const/16 p2, 0xe

    .line 459
    invoke-static {p0, p2}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result v0

    invoke-static {p0, p2}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result p0

    const/4 p2, 0x0

    invoke-virtual {p1, v0, p2, p0, p2}, Landroid/widget/Button;->setPadding(IIII)V

    return-void
.end method

.method private static styleQuiet(Landroid/content/Context;Landroid/widget/Button;I)V
    .registers 4

    const-string v0, "nexus_no_accent_tint"

    .line 463
    invoke-virtual {p1, v0}, Landroid/widget/Button;->setTag(Ljava/lang/Object;)V

    .line 464
    invoke-static {p0}, Lorg/vekendian/nexus/link/AgentHost;->quietPill(Landroid/content/Context;)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/Button;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 465
    invoke-virtual {p1, p2}, Landroid/widget/Button;->setTextColor(I)V

    const/16 p2, 0xe

    .line 466
    invoke-static {p0, p2}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result v0

    invoke-static {p0, p2}, Lorg/vekendian/nexus/link/AgentHost;->dp(Landroid/content/Context;I)I

    move-result p0

    const/4 p2, 0x0

    invoke-virtual {p1, v0, p2, p0, p2}, Landroid/widget/Button;->setPadding(IIII)V

    return-void
.end method

.method private static text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .registers 4

    const-string v0, "string"

    .line 574
    invoke-static {p0, p1, v0}, Lorg/vekendian/nexus/link/AgentHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_9

    return-object p2

    .line 579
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

    .line 549
    invoke-static {p0, p1, v0}, Lorg/vekendian/nexus/link/AgentHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_9

    return p2

    .line 554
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

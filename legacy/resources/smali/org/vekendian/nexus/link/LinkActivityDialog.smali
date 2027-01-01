.class final Lorg/vekendian/nexus/link/LinkActivityDialog;
.super Ljava/lang/Object;
.source "LinkActivityDialog.java"


# static fields
.field private static final DAY:Ljava/text/SimpleDateFormat;

.field private static final TIME:Ljava/text/SimpleDateFormat;


# instance fields
.field private final activity:Landroid/content/Context;

.field private dialog:Landroid/app/AlertDialog;

.field private list:Landroid/widget/LinearLayout;


# direct methods
.method static constructor <clinit>()V
    .registers 3

    .line 42
    new-instance v0, Ljava/text/SimpleDateFormat;

    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    const-string v2, "HH:mm:ss"

    invoke-direct {v0, v2, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    sput-object v0, Lorg/vekendian/nexus/link/LinkActivityDialog;->TIME:Ljava/text/SimpleDateFormat;

    .line 44
    new-instance v0, Ljava/text/SimpleDateFormat;

    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    const-string v2, "yyyy-MM-dd HH:mm:ss"

    invoke-direct {v0, v2, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    sput-object v0, Lorg/vekendian/nexus/link/LinkActivityDialog;->DAY:Ljava/text/SimpleDateFormat;

    return-void
.end method

.method constructor <init>(Landroid/content/Context;)V
    .registers 2

    .line 51
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 52
    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    return-void
.end method

.method static synthetic access$000(Lorg/vekendian/nexus/link/LinkActivityDialog;)V
    .registers 1

    .line 40
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkActivityDialog;->fillList()V

    return-void
.end method

.method static synthetic access$100(Lorg/vekendian/nexus/link/LinkActivityDialog;)Landroid/app/AlertDialog;
    .registers 1

    .line 40
    iget-object p0, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->dialog:Landroid/app/AlertDialog;

    return-object p0
.end method

.method static synthetic access$200(Lorg/vekendian/nexus/link/LinkActivityDialog;Lorg/vekendian/nexus/link/LinkActivity$Entry;)V
    .registers 2

    .line 40
    invoke-direct {p0, p1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->detail(Lorg/vekendian/nexus/link/LinkActivity$Entry;)V

    return-void
.end method

.method private build()Landroid/widget/LinearLayout;
    .registers 13

    .line 73
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    .line 74
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v2, 0x1

    .line 75
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v3, 0x14

    .line 76
    invoke-direct {p0, v3}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v3

    const/16 v4, 0x8

    .line 77
    invoke-direct {p0, v4}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v5

    const/4 v6, 0x4

    invoke-direct {p0, v6}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v6

    invoke-virtual {v1, v3, v5, v3, v6}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 79
    new-instance v3, Landroid/widget/LinearLayout;

    invoke-direct {v3, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    iput-object v3, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->list:Landroid/widget/LinearLayout;

    .line 80
    invoke-virtual {v3, v2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 81
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkActivityDialog;->fillList()V

    .line 83
    new-instance v2, Landroid/widget/ScrollView;

    invoke-direct {v2, v0}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 84
    iget-object v3, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->list:Landroid/widget/LinearLayout;

    invoke-virtual {v2, v3}, Landroid/widget/ScrollView;->addView(Landroid/view/View;)V

    .line 85
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v5, -0x1

    const/4 v6, 0x0

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-direct {v3, v5, v6, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 87
    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 89
    new-instance v2, Landroid/widget/LinearLayout;

    invoke-direct {v2, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 90
    invoke-virtual {v2, v6}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const v3, 0x800005

    .line 91
    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 92
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v7, -0x2

    invoke-direct {v3, v5, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 94
    invoke-direct {p0, v4}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v5

    iput v5, v3, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 95
    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 97
    new-instance v3, Landroid/widget/Button;

    invoke-direct {v3, v0}, Landroid/widget/Button;-><init>(Landroid/content/Context;)V

    const-string v5, "nexus_str_link_activity_clear"

    const-string v8, "Clear history"

    .line 98
    invoke-direct {p0, v5, v8}, Lorg/vekendian/nexus/link/LinkActivityDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 99
    invoke-virtual {v3, v6}, Landroid/widget/Button;->setAllCaps(Z)V

    const-string v5, "nexus_text2"

    const v8, -0x575750

    .line 100
    invoke-direct {p0, v5, v8}, Lorg/vekendian/nexus/link/LinkActivityDialog;->colorValue(Ljava/lang/String;I)I

    move-result v9

    invoke-virtual {v3, v9}, Landroid/widget/Button;->setTextColor(I)V

    .line 101
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkActivityDialog;->quietPill()Landroid/graphics/drawable/Drawable;

    move-result-object v9

    invoke-virtual {v3, v9}, Landroid/widget/Button;->setBackground(Landroid/graphics/drawable/Drawable;)V

    const/16 v9, 0xe

    .line 102
    invoke-direct {p0, v9}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v10

    invoke-direct {p0, v9}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v11

    invoke-virtual {v3, v10, v6, v11, v6}, Landroid/widget/Button;->setPadding(IIII)V

    const/16 v10, 0x30

    .line 103
    invoke-direct {p0, v10}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v11

    invoke-virtual {v3, v11}, Landroid/widget/Button;->setMinimumHeight(I)V

    .line 104
    new-instance v11, Lorg/vekendian/nexus/link/LinkActivityDialog$1;

    invoke-direct {v11, p0}, Lorg/vekendian/nexus/link/LinkActivityDialog$1;-><init>(Lorg/vekendian/nexus/link/LinkActivityDialog;)V

    invoke-virtual {v3, v11}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 110
    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 112
    new-instance v3, Landroid/widget/Button;

    invoke-direct {v3, v0}, Landroid/widget/Button;-><init>(Landroid/content/Context;)V

    const-string v0, "nexus_str_perm_close"

    const-string v11, "Close"

    .line 113
    invoke-direct {p0, v0, v11}, Lorg/vekendian/nexus/link/LinkActivityDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 114
    invoke-virtual {v3, v6}, Landroid/widget/Button;->setAllCaps(Z)V

    .line 115
    invoke-direct {p0, v5, v8}, Lorg/vekendian/nexus/link/LinkActivityDialog;->colorValue(Ljava/lang/String;I)I

    move-result v0

    invoke-virtual {v3, v0}, Landroid/widget/Button;->setTextColor(I)V

    .line 116
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkActivityDialog;->quietPill()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    invoke-virtual {v3, v0}, Landroid/widget/Button;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 117
    invoke-direct {p0, v9}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v0

    invoke-direct {p0, v9}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v5

    invoke-virtual {v3, v0, v6, v5, v6}, Landroid/widget/Button;->setPadding(IIII)V

    .line 118
    invoke-direct {p0, v10}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v0

    invoke-virtual {v3, v0}, Landroid/widget/Button;->setMinimumHeight(I)V

    .line 119
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v0, v7, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 121
    invoke-direct {p0, v4}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v4

    iput v4, v0, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 122
    invoke-virtual {v2, v3, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 123
    new-instance v0, Lorg/vekendian/nexus/link/LinkActivityDialog$2;

    invoke-direct {v0, p0}, Lorg/vekendian/nexus/link/LinkActivityDialog$2;-><init>(Lorg/vekendian/nexus/link/LinkActivityDialog;)V

    invoke-virtual {v3, v0}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-object v1
.end method

.method private codeBlock(Landroid/widget/LinearLayout;Ljava/lang/String;)V
    .registers 5

    .line 321
    new-instance v0, Landroid/widget/TextView;

    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    invoke-direct {v0, v1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    if-eqz p2, :cond_f

    .line 322
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_11

    :cond_f
    const-string p2, "-"

    :cond_11
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 p2, 0x41400000    # 12.0f

    .line 323
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTextSize(F)V

    .line 324
    sget-object p2, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    const p2, -0x171714

    const-string v1, "nexus_text"

    .line 325
    invoke-direct {p0, v1, p2}, Lorg/vekendian/nexus/link/LinkActivityDialog;->colorValue(Ljava/lang/String;I)I

    move-result p2

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTextColor(I)V

    const/4 p2, 0x1

    .line 326
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTextIsSelectable(Z)V

    .line 327
    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    return-void
.end method

.method private colorValue(Ljava/lang/String;I)I
    .registers 4

    const-string v0, "color"

    .line 466
    invoke-direct {p0, p1, v0}, Lorg/vekendian/nexus/link/LinkActivityDialog;->resourceId(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_9

    return p2

    .line 471
    :cond_9
    :try_start_9
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getColor(I)I

    move-result p1
    :try_end_13
    .catchall {:try_start_9 .. :try_end_13} :catchall_14

    return p1

    :catchall_14
    return p2
.end method

.method private detail(Lorg/vekendian/nexus/link/LinkActivity$Entry;)V
    .registers 14

    const-string v0, ")"

    const-string v1, " ("

    .line 219
    :try_start_4
    new-instance v2, Landroid/widget/LinearLayout;

    iget-object v3, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    invoke-direct {v2, v3}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v3, 0x1

    .line 220
    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v4, 0x14

    .line 221
    invoke-direct {p0, v4}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v4

    const/16 v5, 0x8

    .line 222
    invoke-direct {p0, v5}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v6

    const/4 v7, 0x4

    invoke-direct {p0, v7}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v7

    invoke-virtual {v2, v4, v6, v4, v7}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 224
    sget-object v6, Lorg/vekendian/nexus/link/LinkActivityDialog;->DAY:Ljava/text/SimpleDateFormat;

    new-instance v7, Ljava/util/Date;

    iget-wide v8, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->time:J

    invoke-direct {v7, v8, v9}, Ljava/util/Date;-><init>(J)V

    invoke-virtual {v6, v7}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v6

    invoke-direct {p0, v2, v6, v3}, Lorg/vekendian/nexus/link/LinkActivityDialog;->detailLine(Landroid/widget/LinearLayout;Ljava/lang/String;Z)V

    .line 225
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v7, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->status:Ljava/lang/String;

    invoke-direct {p0, v7}, Lorg/vekendian/nexus/link/LinkActivityDialog;->statusWord(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 226
    iget-wide v7, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->ms:J

    const-wide/16 v9, 0x0

    cmp-long v11, v7, v9

    if-lez v11, :cond_62

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, " \u00b7 "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v8, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->ms:J

    invoke-virtual {v7, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v8, " ms"

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    goto :goto_64

    :cond_62
    const-string v7, ""

    :goto_64
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    .line 227
    iget-object v7, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->requestId:Ljava/lang/String;

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v7

    if-lez v7, :cond_89

    .line 228
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, " \u00b7 #"

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v6, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->requestId:Ljava/lang/String;

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    :cond_89
    const/4 v7, 0x0

    .line 230
    invoke-direct {p0, v2, v6, v7}, Lorg/vekendian/nexus/link/LinkActivityDialog;->detailLine(Landroid/widget/LinearLayout;Ljava/lang/String;Z)V

    const-string v6, "run-file"

    .line 232
    iget-object v8, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->kind:Ljava/lang/String;

    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    .line 233
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    if-eqz v6, :cond_a5

    const-string v6, "nexus_str_link_activity_file"

    const-string v9, "Script file"

    .line 234
    invoke-direct {p0, v6, v9}, Lorg/vekendian/nexus/link/LinkActivityDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    goto :goto_ad

    :cond_a5
    const-string v6, "nexus_str_link_activity_input"

    const-string v9, "Sent code"

    .line 235
    invoke-direct {p0, v6, v9}, Lorg/vekendian/nexus/link/LinkActivityDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    :goto_ad
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v6, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->inputBytes:I

    .line 236
    invoke-static {v6}, Lorg/vekendian/nexus/link/LinkActivityDialog;->sizeText(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    .line 233
    invoke-direct {p0, v2, v6}, Lorg/vekendian/nexus/link/LinkActivityDialog;->section(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 237
    iget-object v6, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->input:Ljava/lang/String;

    invoke-direct {p0, v2, v6}, Lorg/vekendian/nexus/link/LinkActivityDialog;->codeBlock(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 239
    iget-object v6, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->error:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-lez v6, :cond_ff

    .line 240
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "nexus_str_link_activity_error"

    const-string v9, "Error"

    invoke-direct {p0, v8, v9}, Lorg/vekendian/nexus/link/LinkActivityDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->outputBytes:I

    .line 241
    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->sizeText(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 240
    invoke-direct {p0, v2, v0}, Lorg/vekendian/nexus/link/LinkActivityDialog;->section(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 242
    iget-object p1, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->error:Ljava/lang/String;

    invoke-direct {p0, v2, p1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->codeBlock(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    goto :goto_12a

    .line 244
    :cond_ff
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "nexus_str_link_activity_output"

    const-string v9, "Result"

    invoke-direct {p0, v8, v9}, Lorg/vekendian/nexus/link/LinkActivityDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->outputBytes:I

    .line 245
    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->sizeText(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 244
    invoke-direct {p0, v2, v0}, Lorg/vekendian/nexus/link/LinkActivityDialog;->section(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 246
    iget-object p1, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->output:Ljava/lang/String;

    invoke-direct {p0, v2, p1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->codeBlock(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 249
    :goto_12a
    new-instance p1, Landroid/widget/ScrollView;

    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    invoke-direct {p1, v0}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 250
    invoke-virtual {p1, v2}, Landroid/widget/ScrollView;->addView(Landroid/view/View;)V

    .line 252
    new-instance v0, Landroid/widget/LinearLayout;

    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    invoke-direct {v0, v1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 253
    invoke-virtual {v0, v3}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 254
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v2, 0x3f800000    # 1.0f

    const/4 v6, -0x1

    invoke-direct {v1, v6, v7, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v0, p1, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 257
    new-instance p1, Landroid/widget/LinearLayout;

    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    invoke-direct {p1, v1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 258
    invoke-virtual {p1, v7}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const v1, 0x800005

    .line 259
    invoke-virtual {p1, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 260
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x2

    invoke-direct {v1, v6, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 262
    invoke-direct {p0, v5}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v2

    iput v2, v1, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 263
    iput v4, v1, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 264
    iput v4, v1, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 265
    invoke-virtual {v0, p1, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 267
    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    invoke-static {v1}, Lorg/vekendian/nexus/modules/NexusHost;->dialogBuilder(Landroid/content/Context;)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    const-string v2, "nexus_str_link_activity"

    const-string v4, "Activity"

    .line 268
    invoke-direct {p0, v2, v4}, Lorg/vekendian/nexus/link/LinkActivityDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    .line 269
    invoke-virtual {v1, v0}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 270
    invoke-virtual {v0, v3}, Landroid/app/AlertDialog$Builder;->setCancelable(Z)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 271
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v0

    .line 273
    new-instance v1, Landroid/widget/Button;

    iget-object v2, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    invoke-direct {v1, v2}, Landroid/widget/Button;-><init>(Landroid/content/Context;)V

    const-string v2, "nexus_str_perm_close"

    const-string v3, "Close"

    .line 274
    invoke-direct {p0, v2, v3}, Lorg/vekendian/nexus/link/LinkActivityDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 275
    invoke-virtual {v1, v7}, Landroid/widget/Button;->setAllCaps(Z)V

    const-string v2, "nexus_text2"

    const v3, -0x575750

    .line 276
    invoke-direct {p0, v2, v3}, Lorg/vekendian/nexus/link/LinkActivityDialog;->colorValue(Ljava/lang/String;I)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/widget/Button;->setTextColor(I)V

    .line 277
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkActivityDialog;->quietPill()Landroid/graphics/drawable/Drawable;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/Button;->setBackground(Landroid/graphics/drawable/Drawable;)V

    const/16 v2, 0xe

    .line 278
    invoke-direct {p0, v2}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v3

    invoke-direct {p0, v2}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v2

    invoke-virtual {v1, v3, v7, v2, v7}, Landroid/widget/Button;->setPadding(IIII)V

    const/16 v2, 0x30

    .line 279
    invoke-direct {p0, v2}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/widget/Button;->setMinimumHeight(I)V

    .line 280
    invoke-virtual {p1, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 281
    new-instance p1, Lorg/vekendian/nexus/link/LinkActivityDialog$4;

    invoke-direct {p1, p0, v0}, Lorg/vekendian/nexus/link/LinkActivityDialog$4;-><init>(Lorg/vekendian/nexus/link/LinkActivityDialog;Landroid/app/AlertDialog;)V

    invoke-virtual {v1, p1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 287
    invoke-direct {p0, v0}, Lorg/vekendian/nexus/link/LinkActivityDialog;->styleWindow(Landroid/app/AlertDialog;)V

    .line 288
    invoke-virtual {v0}, Landroid/app/AlertDialog;->show()V
    :try_end_1d9
    .catchall {:try_start_4 .. :try_end_1d9} :catchall_1da

    goto :goto_1ef

    :catchall_1da
    move-exception p1

    .line 290
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Could not open the activity detail: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->toast(Ljava/lang/String;)V

    :goto_1ef
    return-void
.end method

.method private detailLine(Landroid/widget/LinearLayout;Ljava/lang/String;Z)V
    .registers 6

    .line 295
    new-instance v0, Landroid/widget/TextView;

    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    invoke-direct {v0, v1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 296
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    if-eqz p3, :cond_f

    const/high16 p2, 0x41600000    # 14.0f

    goto :goto_11

    :cond_f
    const/high16 p2, 0x41500000    # 13.0f

    .line 297
    :goto_11
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTextSize(F)V

    if-eqz p3, :cond_1b

    .line 299
    sget-object p2, Landroid/graphics/Typeface;->DEFAULT_BOLD:Landroid/graphics/Typeface;

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    :cond_1b
    const p2, -0x171714

    const-string p3, "nexus_text"

    .line 301
    invoke-direct {p0, p3, p2}, Lorg/vekendian/nexus/link/LinkActivityDialog;->colorValue(Ljava/lang/String;I)I

    move-result p2

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 302
    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 p3, -0x1

    const/4 v1, -0x2

    invoke-direct {p2, p3, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/4 p3, 0x4

    .line 304
    invoke-direct {p0, p3}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result p3

    iput p3, p2, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 305
    invoke-virtual {p1, v0, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method private dp(I)I
    .registers 3

    int-to-float p1, p1

    .line 440
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    mul-float p1, p1, v0

    const/high16 v0, 0x3f000000    # 0.5f

    add-float/2addr p1, v0

    float-to-int p1, p1

    return p1
.end method

.method private fillList()V
    .registers 7

    .line 134
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->list:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->removeAllViews()V

    .line 135
    invoke-static {}, Lorg/vekendian/nexus/link/LinkActivity;->snapshot()Ljava/util/List;

    move-result-object v0

    .line 136
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_46

    .line 137
    new-instance v0, Landroid/widget/TextView;

    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    invoke-direct {v0, v1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    const-string v1, "nexus_str_link_activity_empty"

    const-string v2, "No agent activity yet"

    .line 138
    invoke-direct {p0, v1, v2}, Lorg/vekendian/nexus/link/LinkActivityDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 v1, 0x41500000    # 13.0f

    .line 139
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextSize(F)V

    const v1, -0x575750

    const-string v2, "nexus_text2"

    .line 140
    invoke-direct {p0, v2, v1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->colorValue(Ljava/lang/String;I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    const/16 v1, 0xc

    .line 141
    invoke-direct {p0, v1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v2

    invoke-direct {p0, v1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v1

    const/4 v3, 0x0

    invoke-virtual {v0, v3, v2, v3, v1}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 142
    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->list:Landroid/widget/LinearLayout;

    invoke-virtual {v1, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    return-void

    .line 145
    :cond_46
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_4a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_7d

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lorg/vekendian/nexus/link/LinkActivity$Entry;

    .line 146
    iget-object v2, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->list:Landroid/widget/LinearLayout;

    invoke-direct {p0, v1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->row(Lorg/vekendian/nexus/link/LinkActivity$Entry;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v2, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 147
    new-instance v1, Landroid/view/View;

    iget-object v2, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    invoke-direct {v1, v2}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    const v2, 0x1fffffff

    .line 148
    invoke-virtual {v1, v2}, Landroid/view/View;->setBackgroundColor(I)V

    .line 149
    iget-object v2, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->list:Landroid/widget/LinearLayout;

    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v4, -0x1

    const/4 v5, 0x1

    .line 150
    invoke-direct {p0, v5}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v5

    invoke-direct {v3, v4, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 149
    invoke-virtual {v2, v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    goto :goto_4a

    :cond_7d
    return-void
.end method

.method private static previewOf(Ljava/lang/String;)Ljava/lang/String;
    .registers 7

    const-string v0, ""

    if-nez p0, :cond_5

    return-object v0

    :cond_5
    const-string v1, "\n"

    .line 366
    invoke-virtual {p0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p0

    array-length v1, p0

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_e
    if-ge v3, v1, :cond_3d

    aget-object v4, p0, v3

    .line 367
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v4

    .line 368
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v5

    if-lez v5, :cond_3a

    .line 369
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result p0

    const/16 v0, 0x3c

    if-le p0, v0, :cond_39

    .line 370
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

.method private quietPill()Landroid/graphics/drawable/Drawable;
    .registers 6

    .line 387
    new-instance v0, Landroid/graphics/drawable/StateListDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/StateListDrawable;-><init>()V

    const/4 v1, 0x1

    new-array v1, v1, [I

    const v2, 0x10100a7

    const/4 v3, 0x0

    aput v2, v1, v3

    const v2, 0x1fffffff

    const v4, 0x4dffffff    # 5.3687088E8f

    .line 389
    invoke-direct {p0, v2, v4}, Lorg/vekendian/nexus/link/LinkActivityDialog;->shape(II)Landroid/graphics/drawable/Drawable;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/graphics/drawable/StateListDrawable;->addState([ILandroid/graphics/drawable/Drawable;)V

    new-array v1, v3, [I

    .line 390
    invoke-direct {p0, v3, v4}, Lorg/vekendian/nexus/link/LinkActivityDialog;->shape(II)Landroid/graphics/drawable/Drawable;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/graphics/drawable/StateListDrawable;->addState([ILandroid/graphics/drawable/Drawable;)V

    return-object v0
.end method

.method private resourceId(Ljava/lang/String;Ljava/lang/String;)I
    .registers 5

    .line 445
    :try_start_0
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    .line 446
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    .line 445
    invoke-virtual {v0, p1, p2, v1}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1
    :try_end_10
    .catchall {:try_start_0 .. :try_end_10} :catchall_11

    return p1

    :catchall_11
    const/4 p1, 0x0

    return p1
.end method

.method private row(Lorg/vekendian/nexus/link/LinkActivity$Entry;)Landroid/view/View;
    .registers 15

    .line 156
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    .line 157
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v2, 0x0

    .line 158
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v3, 0x10

    .line 159
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->setGravity(I)V

    const/16 v3, 0x8

    .line 160
    invoke-direct {p0, v3}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v4

    invoke-direct {p0, v3}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v3

    invoke-virtual {v1, v2, v4, v2, v3}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    const/4 v3, 0x1

    .line 161
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->setClickable(Z)V

    .line 162
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->setFocusable(Z)V

    const-string v4, "nexus_bg_row"

    const-string v5, "drawable"

    .line 163
    invoke-direct {p0, v4, v5}, Lorg/vekendian/nexus/link/LinkActivityDialog;->resourceId(Ljava/lang/String;Ljava/lang/String;)I

    move-result v4

    if-eqz v4, :cond_31

    .line 165
    invoke-virtual {v1, v4}, Landroid/widget/LinearLayout;->setBackgroundResource(I)V

    .line 168
    :cond_31
    new-instance v4, Landroid/widget/TextView;

    invoke-direct {v4, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 169
    sget-object v5, Lorg/vekendian/nexus/link/LinkActivityDialog;->TIME:Ljava/text/SimpleDateFormat;

    new-instance v6, Ljava/util/Date;

    iget-wide v7, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->time:J

    invoke-direct {v6, v7, v8}, Ljava/util/Date;-><init>(J)V

    invoke-virtual {v5, v6}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 v5, 0x41400000    # 12.0f

    .line 170
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setTextSize(F)V

    .line 171
    sget-object v6, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {v4, v6}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    const-string v6, "nexus_text2"

    const v7, -0x575750

    .line 172
    invoke-direct {p0, v6, v7}, Lorg/vekendian/nexus/link/LinkActivityDialog;->colorValue(Ljava/lang/String;I)I

    move-result v8

    invoke-virtual {v4, v8}, Landroid/widget/TextView;->setTextColor(I)V

    .line 173
    new-instance v8, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v9, 0x3e

    invoke-direct {p0, v9}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v9

    const/4 v10, -0x2

    invoke-direct {v8, v9, v10}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v1, v4, v8}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 176
    new-instance v4, Landroid/widget/TextView;

    invoke-direct {v4, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 177
    iget-object v8, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->status:Ljava/lang/String;

    invoke-direct {p0, v8}, Lorg/vekendian/nexus/link/LinkActivityDialog;->statusWord(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v4, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 178
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setTextSize(F)V

    .line 179
    sget-object v8, Landroid/graphics/Typeface;->DEFAULT_BOLD:Landroid/graphics/Typeface;

    invoke-virtual {v4, v8}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 180
    iget-object v8, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->status:Ljava/lang/String;

    invoke-direct {p0, v8}, Lorg/vekendian/nexus/link/LinkActivityDialog;->statusColor(Ljava/lang/String;)I

    move-result v8

    invoke-virtual {v4, v8}, Landroid/widget/TextView;->setTextColor(I)V

    .line 181
    new-instance v8, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v9, 0x4e

    invoke-direct {p0, v9}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v9

    invoke-direct {v8, v9, v10}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v1, v4, v8}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 184
    new-instance v4, Landroid/widget/LinearLayout;

    invoke-direct {v4, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 185
    invoke-virtual {v4, v3}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 187
    new-instance v8, Landroid/widget/TextView;

    invoke-direct {v8, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 188
    iget-object v9, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->input:Ljava/lang/String;

    invoke-static {v9}, Lorg/vekendian/nexus/link/LinkActivityDialog;->previewOf(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 189
    invoke-virtual {v8, v5}, Landroid/widget/TextView;->setTextSize(F)V

    .line 190
    sget-object v5, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {v8, v5}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 191
    invoke-virtual {v8, v3}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 192
    sget-object v3, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    invoke-virtual {v8, v3}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    const v3, -0x171714

    const-string v5, "nexus_text"

    .line 193
    invoke-direct {p0, v5, v3}, Lorg/vekendian/nexus/link/LinkActivityDialog;->colorValue(Ljava/lang/String;I)I

    move-result v3

    invoke-virtual {v8, v3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 194
    invoke-virtual {v4, v8}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 196
    new-instance v3, Landroid/widget/TextView;

    invoke-direct {v3, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 197
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget v5, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->inputBytes:I

    invoke-static {v5}, Lorg/vekendian/nexus/link/LinkActivityDialog;->sizeText(I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, " in \u00b7 "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v5, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->outputBytes:I

    .line 198
    invoke-static {v5}, Lorg/vekendian/nexus/link/LinkActivityDialog;->sizeText(I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, " out"

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 199
    iget-wide v8, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->ms:J

    const-wide/16 v11, 0x0

    cmp-long v5, v8, v11

    if-lez v5, :cond_114

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, " \u00b7 "

    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v8, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->ms:J

    invoke-virtual {v5, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v8, " ms"

    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    goto :goto_116

    :cond_114
    const-string v5, ""

    :goto_116
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 197
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 v0, 0x41300000    # 11.0f

    .line 200
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 201
    invoke-direct {p0, v6, v7}, Lorg/vekendian/nexus/link/LinkActivityDialog;->colorValue(Ljava/lang/String;I)I

    move-result v0

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 202
    invoke-virtual {v4, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 204
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-direct {v0, v2, v10, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v1, v4, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 207
    new-instance v0, Lorg/vekendian/nexus/link/LinkActivityDialog$3;

    invoke-direct {v0, p0, p1}, Lorg/vekendian/nexus/link/LinkActivityDialog$3;-><init>(Lorg/vekendian/nexus/link/LinkActivityDialog;Lorg/vekendian/nexus/link/LinkActivity$Entry;)V

    invoke-virtual {v1, v0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-object v1
.end method

.method private section(Landroid/widget/LinearLayout;Ljava/lang/String;)V
    .registers 6

    .line 309
    new-instance v0, Landroid/widget/TextView;

    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    invoke-direct {v0, v1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 310
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 p2, 0x41500000    # 13.0f

    .line 311
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTextSize(F)V

    const-string p2, "nexus_text2"

    const v1, -0x575750

    .line 312
    invoke-direct {p0, p2, v1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->colorValue(Ljava/lang/String;I)I

    move-result p2

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 313
    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, -0x1

    const/4 v2, -0x2

    invoke-direct {p2, v1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/16 v1, 0xe

    .line 315
    invoke-direct {p0, v1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v1

    iput v1, p2, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    const/4 v1, 0x4

    .line 316
    invoke-direct {p0, v1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v1

    iput v1, p2, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 317
    invoke-virtual {p1, v0, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method private shape(II)Landroid/graphics/drawable/Drawable;
    .registers 5

    .line 395
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    const/4 v1, 0x0

    .line 396
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setShape(I)V

    const/16 v1, 0xa

    .line 397
    invoke-direct {p0, v1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    if-eqz p1, :cond_18

    .line 399
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    :cond_18
    if-eqz p2, :cond_22

    const/4 p1, 0x1

    .line 402
    invoke-direct {p0, p1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result p1

    invoke-virtual {v0, p1, p2}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    :cond_22
    return-object v0
.end method

.method private static sizeText(I)Ljava/lang/String;
    .registers 5

    const/16 v0, 0x400

    if-ge p0, v0, :cond_16

    .line 378
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, " B"

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_16
    const/high16 v0, 0x100000

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-ge p0, v0, :cond_31

    .line 381
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    new-array v2, v2, [Ljava/lang/Object;

    int-to-float p0, p0

    const/high16 v3, 0x44800000    # 1024.0f

    div-float/2addr p0, v3

    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    aput-object p0, v2, v1

    const-string p0, "%.1f KB"

    invoke-static {v0, p0, v2}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 383
    :cond_31
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    new-array v2, v2, [Ljava/lang/Object;

    int-to-float p0, p0

    const/high16 v3, 0x49800000    # 1048576.0f

    div-float/2addr p0, v3

    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    aput-object p0, v2, v1

    const-string p0, "%.1f MB"

    invoke-static {v0, p0, v2}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private statusColor(Ljava/lang/String;)I
    .registers 3

    const-string v0, "ok"

    .line 349
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_12

    const p1, -0xb52180

    const-string v0, "nexus_ok"

    .line 350
    invoke-direct {p0, v0, p1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->colorValue(Ljava/lang/String;I)I

    move-result p1

    return p1

    :cond_12
    const-string v0, "error"

    .line 352
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_24

    const p1, -0xa3a4

    const-string v0, "nexus_bad"

    .line 353
    invoke-direct {p0, v0, p1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->colorValue(Ljava/lang/String;I)I

    move-result p1

    return p1

    :cond_24
    const-string v0, "interrupted"

    .line 355
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_33

    .line 356
    iget-object p1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->accentColor(Landroid/content/Context;)I

    move-result p1

    return p1

    :cond_33
    const p1, -0x575750

    const-string v0, "nexus_text2"

    .line 358
    invoke-direct {p0, v0, p1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->colorValue(Ljava/lang/String;I)I

    move-result p1

    return p1
.end method

.method private statusWord(Ljava/lang/String;)Ljava/lang/String;
    .registers 3

    const-string v0, "ok"

    .line 333
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_b

    const-string p1, "OK"

    return-object p1

    :cond_b
    const-string v0, "interrupted"

    .line 336
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_16

    const-string p1, "Interrupted"

    return-object p1

    :cond_16
    const-string v0, "busy"

    .line 339
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_21

    const-string p1, "Busy"

    return-object p1

    :cond_21
    const-string v0, "stuck"

    .line 342
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2c

    const-string p1, "Stuck"

    return-object p1

    :cond_2c
    const-string p1, "Error"

    return-object p1
.end method

.method private styleWindow(Landroid/app/AlertDialog;)V
    .registers 4

    .line 409
    invoke-virtual {p1}, Landroid/app/AlertDialog;->getWindow()Landroid/view/Window;

    move-result-object p1

    if-nez p1, :cond_7

    return-void

    :cond_7
    const-string v0, "nexus_bg_dialog"

    const-string v1, "drawable"

    .line 413
    invoke-direct {p0, v0, v1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->resourceId(Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    if-eqz v0, :cond_14

    .line 415
    invoke-virtual {p1, v0}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    .line 418
    :cond_14
    :try_start_14
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_20

    const/16 v0, 0x7f6

    .line 419
    invoke-virtual {p1, v0}, Landroid/view/Window;->setType(I)V

    goto :goto_25

    :cond_20
    const/16 v0, 0x7d2

    .line 421
    invoke-virtual {p1, v0}, Landroid/view/Window;->setType(I)V
    :try_end_25
    .catchall {:try_start_14 .. :try_end_25} :catchall_25

    :catchall_25
    :goto_25
    return-void
.end method

.method private text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .registers 4

    const-string v0, "string"

    .line 453
    invoke-direct {p0, p1, v0}, Lorg/vekendian/nexus/link/LinkActivityDialog;->resourceId(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_9

    return-object p2

    .line 458
    :cond_9
    :try_start_9
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1
    :try_end_f
    .catchall {:try_start_9 .. :try_end_f} :catchall_10

    return-object p1

    :catchall_10
    return-object p2
.end method

.method private toast(Ljava/lang/String;)V
    .registers 4

    .line 432
    :try_start_0
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    const/4 v1, 0x2

    invoke-static {v0, p1, v1}, Lorg/vekendian/nexus/modules/NexusToast;->show(Landroid/content/Context;Ljava/lang/String;I)V
    :try_end_6
    .catchall {:try_start_0 .. :try_end_6} :catchall_6

    :catchall_6
    return-void
.end method


# virtual methods
.method show()V
    .registers 5

    .line 57
    :try_start_0
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkActivityDialog;->build()Landroid/widget/LinearLayout;

    move-result-object v0

    .line 58
    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    invoke-static {v1}, Lorg/vekendian/nexus/modules/NexusHost;->dialogBuilder(Landroid/content/Context;)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    const-string v2, "nexus_str_link_activity"

    const-string v3, "Activity"

    .line 59
    invoke-direct {p0, v2, v3}, Lorg/vekendian/nexus/link/LinkActivityDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    .line 60
    invoke-virtual {v1, v0}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const/4 v1, 0x1

    .line 61
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setCancelable(Z)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 62
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v0

    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->dialog:Landroid/app/AlertDialog;

    .line 63
    invoke-direct {p0, v0}, Lorg/vekendian/nexus/link/LinkActivityDialog;->styleWindow(Landroid/app/AlertDialog;)V

    .line 64
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->dialog:Landroid/app/AlertDialog;

    invoke-virtual {v0}, Landroid/app/AlertDialog;->show()V
    :try_end_2d
    .catchall {:try_start_0 .. :try_end_2d} :catchall_2e

    goto :goto_43

    :catchall_2e
    move-exception v0

    .line 66
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Could not open the activity dialog: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lorg/vekendian/nexus/link/LinkActivityDialog;->toast(Ljava/lang/String;)V

    :goto_43
    return-void
.end method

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

    .line 43
    new-instance v0, Ljava/text/SimpleDateFormat;

    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    const-string v2, "HH:mm:ss"

    invoke-direct {v0, v2, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    sput-object v0, Lorg/vekendian/nexus/link/LinkActivityDialog;->TIME:Ljava/text/SimpleDateFormat;

    .line 45
    new-instance v0, Ljava/text/SimpleDateFormat;

    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    const-string v2, "yyyy-MM-dd HH:mm:ss"

    invoke-direct {v0, v2, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    sput-object v0, Lorg/vekendian/nexus/link/LinkActivityDialog;->DAY:Ljava/text/SimpleDateFormat;

    return-void
.end method

.method constructor <init>(Landroid/content/Context;)V
    .registers 2

    .line 52
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 53
    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    return-void
.end method

.method static synthetic access$000(Lorg/vekendian/nexus/link/LinkActivityDialog;)V
    .registers 1

    .line 41
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkActivityDialog;->fillList()V

    return-void
.end method

.method static synthetic access$100(Lorg/vekendian/nexus/link/LinkActivityDialog;)Landroid/app/AlertDialog;
    .registers 1

    .line 41
    iget-object p0, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->dialog:Landroid/app/AlertDialog;

    return-object p0
.end method

.method static synthetic access$200(Lorg/vekendian/nexus/link/LinkActivityDialog;Lorg/vekendian/nexus/link/LinkActivity$Entry;)V
    .registers 2

    .line 41
    invoke-direct {p0, p1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->detail(Lorg/vekendian/nexus/link/LinkActivity$Entry;)V

    return-void
.end method

.method private build()Landroid/widget/LinearLayout;
    .registers 13

    .line 74
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    .line 75
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v2, 0x1

    .line 76
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v3, 0x14

    .line 77
    invoke-direct {p0, v3}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v3

    const/16 v4, 0x8

    .line 78
    invoke-direct {p0, v4}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v5

    const/4 v6, 0x4

    invoke-direct {p0, v6}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v6

    invoke-virtual {v1, v3, v5, v3, v6}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 80
    new-instance v3, Landroid/widget/LinearLayout;

    invoke-direct {v3, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    iput-object v3, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->list:Landroid/widget/LinearLayout;

    .line 81
    invoke-virtual {v3, v2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 82
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkActivityDialog;->fillList()V

    .line 84
    new-instance v2, Landroid/widget/ScrollView;

    invoke-direct {v2, v0}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 85
    iget-object v3, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->list:Landroid/widget/LinearLayout;

    invoke-virtual {v2, v3}, Landroid/widget/ScrollView;->addView(Landroid/view/View;)V

    .line 86
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v5, -0x1

    const/4 v6, 0x0

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-direct {v3, v5, v6, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 88
    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 90
    new-instance v2, Landroid/widget/LinearLayout;

    invoke-direct {v2, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 91
    invoke-virtual {v2, v6}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const v3, 0x800005

    .line 92
    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 93
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v7, -0x2

    invoke-direct {v3, v5, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 95
    invoke-direct {p0, v4}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v5

    iput v5, v3, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 96
    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 98
    new-instance v3, Landroid/widget/Button;

    invoke-direct {v3, v0}, Landroid/widget/Button;-><init>(Landroid/content/Context;)V

    const-string v5, "nexus_str_link_activity_clear"

    const-string v8, "Clear history"

    .line 99
    invoke-direct {p0, v5, v8}, Lorg/vekendian/nexus/link/LinkActivityDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 100
    invoke-virtual {v3, v6}, Landroid/widget/Button;->setAllCaps(Z)V

    const-string v5, "nexus_text2"

    const v8, -0x575750

    .line 101
    invoke-direct {p0, v5, v8}, Lorg/vekendian/nexus/link/LinkActivityDialog;->colorValue(Ljava/lang/String;I)I

    move-result v9

    invoke-virtual {v3, v9}, Landroid/widget/Button;->setTextColor(I)V

    .line 102
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkActivityDialog;->quietPill()Landroid/graphics/drawable/Drawable;

    move-result-object v9

    invoke-virtual {v3, v9}, Landroid/widget/Button;->setBackground(Landroid/graphics/drawable/Drawable;)V

    const/16 v9, 0xe

    .line 103
    invoke-direct {p0, v9}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v10

    invoke-direct {p0, v9}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v11

    invoke-virtual {v3, v10, v6, v11, v6}, Landroid/widget/Button;->setPadding(IIII)V

    .line 104
    new-instance v10, Lorg/vekendian/nexus/link/LinkActivityDialog$1;

    invoke-direct {v10, p0}, Lorg/vekendian/nexus/link/LinkActivityDialog$1;-><init>(Lorg/vekendian/nexus/link/LinkActivityDialog;)V

    invoke-virtual {v3, v10}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 110
    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 112
    new-instance v3, Landroid/widget/Button;

    invoke-direct {v3, v0}, Landroid/widget/Button;-><init>(Landroid/content/Context;)V

    const-string v0, "nexus_str_perm_close"

    const-string v10, "Close"

    .line 113
    invoke-direct {p0, v0, v10}, Lorg/vekendian/nexus/link/LinkActivityDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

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
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v0, v7, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 120
    invoke-direct {p0, v4}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v4

    iput v4, v0, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 121
    invoke-virtual {v2, v3, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 122
    new-instance v0, Lorg/vekendian/nexus/link/LinkActivityDialog$2;

    invoke-direct {v0, p0}, Lorg/vekendian/nexus/link/LinkActivityDialog$2;-><init>(Lorg/vekendian/nexus/link/LinkActivityDialog;)V

    invoke-virtual {v3, v0}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-object v1
.end method

.method private codeBlock(Landroid/widget/LinearLayout;Ljava/lang/String;)V
    .registers 5

    .line 306
    new-instance v0, Landroid/widget/TextView;

    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    invoke-direct {v0, v1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    if-eqz p2, :cond_f

    .line 307
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_11

    :cond_f
    const-string p2, "-"

    :cond_11
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 p2, 0x41400000    # 12.0f

    .line 308
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTextSize(F)V

    .line 309
    sget-object p2, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    const p2, -0x171714

    const-string v1, "nexus_text"

    .line 310
    invoke-direct {p0, v1, p2}, Lorg/vekendian/nexus/link/LinkActivityDialog;->colorValue(Ljava/lang/String;I)I

    move-result p2

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTextColor(I)V

    const/4 p2, 0x1

    .line 311
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTextIsSelectable(Z)V

    .line 312
    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    return-void
.end method

.method private colorValue(Ljava/lang/String;I)I
    .registers 4

    const-string v0, "color"

    .line 448
    invoke-direct {p0, p1, v0}, Lorg/vekendian/nexus/link/LinkActivityDialog;->resourceId(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_9

    return p2

    .line 453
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
    .registers 12

    const-string v0, ")"

    const-string v1, " ("

    .line 212
    :try_start_4
    new-instance v2, Landroid/widget/LinearLayout;

    iget-object v3, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    invoke-direct {v2, v3}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v3, 0x1

    .line 213
    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v4, 0x14

    .line 214
    invoke-direct {p0, v4}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v4

    const/16 v5, 0x8

    .line 215
    invoke-direct {p0, v5}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v6

    const/4 v7, 0x4

    invoke-direct {p0, v7}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v7

    invoke-virtual {v2, v4, v6, v4, v7}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 217
    sget-object v6, Lorg/vekendian/nexus/link/LinkActivityDialog;->DAY:Ljava/text/SimpleDateFormat;

    new-instance v7, Ljava/util/Date;

    iget-wide v8, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->time:J

    invoke-direct {v7, v8, v9}, Ljava/util/Date;-><init>(J)V

    invoke-virtual {v6, v7}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v6

    invoke-direct {p0, v2, v6, v3}, Lorg/vekendian/nexus/link/LinkActivityDialog;->detailLine(Landroid/widget/LinearLayout;Ljava/lang/String;Z)V

    .line 218
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v7, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->status:Ljava/lang/String;

    invoke-direct {p0, v7}, Lorg/vekendian/nexus/link/LinkActivityDialog;->statusWord(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, " \u00b7 "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v7, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->ms:J

    invoke-virtual {v6, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v7, " ms"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x0

    invoke-direct {p0, v2, v6, v7}, Lorg/vekendian/nexus/link/LinkActivityDialog;->detailLine(Landroid/widget/LinearLayout;Ljava/lang/String;Z)V

    .line 221
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "nexus_str_link_activity_input"

    const-string v9, "Sent code"

    invoke-direct {p0, v8, v9}, Lorg/vekendian/nexus/link/LinkActivityDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v8, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->inputBytes:I

    .line 222
    invoke-static {v8}, Lorg/vekendian/nexus/link/LinkActivityDialog;->sizeText(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    .line 221
    invoke-direct {p0, v2, v6}, Lorg/vekendian/nexus/link/LinkActivityDialog;->section(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 223
    iget-object v6, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->input:Ljava/lang/String;

    invoke-direct {p0, v2, v6}, Lorg/vekendian/nexus/link/LinkActivityDialog;->codeBlock(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 225
    iget-object v6, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->error:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-lez v6, :cond_b7

    .line 226
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "nexus_str_link_activity_error"

    const-string v9, "Error"

    invoke-direct {p0, v8, v9}, Lorg/vekendian/nexus/link/LinkActivityDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->outputBytes:I

    .line 227
    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->sizeText(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 226
    invoke-direct {p0, v2, v0}, Lorg/vekendian/nexus/link/LinkActivityDialog;->section(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 228
    iget-object p1, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->error:Ljava/lang/String;

    invoke-direct {p0, v2, p1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->codeBlock(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    goto :goto_e2

    .line 230
    :cond_b7
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "nexus_str_link_activity_output"

    const-string v9, "Result"

    invoke-direct {p0, v8, v9}, Lorg/vekendian/nexus/link/LinkActivityDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->outputBytes:I

    .line 231
    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->sizeText(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 230
    invoke-direct {p0, v2, v0}, Lorg/vekendian/nexus/link/LinkActivityDialog;->section(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 232
    iget-object p1, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->output:Ljava/lang/String;

    invoke-direct {p0, v2, p1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->codeBlock(Landroid/widget/LinearLayout;Ljava/lang/String;)V

    .line 235
    :goto_e2
    new-instance p1, Landroid/widget/ScrollView;

    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    invoke-direct {p1, v0}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 236
    invoke-virtual {p1, v2}, Landroid/widget/ScrollView;->addView(Landroid/view/View;)V

    .line 238
    new-instance v0, Landroid/widget/LinearLayout;

    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    invoke-direct {v0, v1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 239
    invoke-virtual {v0, v3}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 240
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v2, 0x3f800000    # 1.0f

    const/4 v6, -0x1

    invoke-direct {v1, v6, v7, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v0, p1, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 243
    new-instance p1, Landroid/widget/LinearLayout;

    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    invoke-direct {p1, v1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 244
    invoke-virtual {p1, v7}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const v1, 0x800005

    .line 245
    invoke-virtual {p1, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 246
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x2

    invoke-direct {v1, v6, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 248
    invoke-direct {p0, v5}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v2

    iput v2, v1, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 249
    iput v4, v1, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 250
    iput v4, v1, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 251
    invoke-virtual {v0, p1, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 253
    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    invoke-static {v1}, Lorg/vekendian/nexus/modules/NexusHost;->dialogBuilder(Landroid/content/Context;)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    const-string v2, "nexus_str_link_activity"

    const-string v4, "Activity"

    .line 254
    invoke-direct {p0, v2, v4}, Lorg/vekendian/nexus/link/LinkActivityDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    .line 255
    invoke-virtual {v1, v0}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 256
    invoke-virtual {v0, v3}, Landroid/app/AlertDialog$Builder;->setCancelable(Z)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 257
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v0

    .line 259
    new-instance v1, Landroid/widget/Button;

    iget-object v2, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    invoke-direct {v1, v2}, Landroid/widget/Button;-><init>(Landroid/content/Context;)V

    const-string v2, "nexus_str_perm_close"

    const-string v3, "Close"

    .line 260
    invoke-direct {p0, v2, v3}, Lorg/vekendian/nexus/link/LinkActivityDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 261
    invoke-virtual {v1, v7}, Landroid/widget/Button;->setAllCaps(Z)V

    const-string v2, "nexus_text2"

    const v3, -0x575750

    .line 262
    invoke-direct {p0, v2, v3}, Lorg/vekendian/nexus/link/LinkActivityDialog;->colorValue(Ljava/lang/String;I)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/widget/Button;->setTextColor(I)V

    .line 263
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkActivityDialog;->quietPill()Landroid/graphics/drawable/Drawable;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/Button;->setBackground(Landroid/graphics/drawable/Drawable;)V

    const/16 v2, 0xe

    .line 264
    invoke-direct {p0, v2}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v3

    invoke-direct {p0, v2}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v2

    invoke-virtual {v1, v3, v7, v2, v7}, Landroid/widget/Button;->setPadding(IIII)V

    .line 265
    invoke-virtual {p1, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 266
    new-instance p1, Lorg/vekendian/nexus/link/LinkActivityDialog$4;

    invoke-direct {p1, p0, v0}, Lorg/vekendian/nexus/link/LinkActivityDialog$4;-><init>(Lorg/vekendian/nexus/link/LinkActivityDialog;Landroid/app/AlertDialog;)V

    invoke-virtual {v1, p1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 272
    invoke-direct {p0, v0}, Lorg/vekendian/nexus/link/LinkActivityDialog;->styleWindow(Landroid/app/AlertDialog;)V

    .line 273
    invoke-virtual {v0}, Landroid/app/AlertDialog;->show()V
    :try_end_188
    .catchall {:try_start_4 .. :try_end_188} :catchall_189

    goto :goto_19e

    :catchall_189
    move-exception p1

    .line 275
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Could not open the activity detail: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->toast(Ljava/lang/String;)V

    :goto_19e
    return-void
.end method

.method private detailLine(Landroid/widget/LinearLayout;Ljava/lang/String;Z)V
    .registers 6

    .line 280
    new-instance v0, Landroid/widget/TextView;

    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    invoke-direct {v0, v1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 281
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    if-eqz p3, :cond_f

    const/high16 p2, 0x41600000    # 14.0f

    goto :goto_11

    :cond_f
    const/high16 p2, 0x41500000    # 13.0f

    .line 282
    :goto_11
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTextSize(F)V

    if-eqz p3, :cond_1b

    .line 284
    sget-object p2, Landroid/graphics/Typeface;->DEFAULT_BOLD:Landroid/graphics/Typeface;

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    :cond_1b
    const p2, -0x171714

    const-string p3, "nexus_text"

    .line 286
    invoke-direct {p0, p3, p2}, Lorg/vekendian/nexus/link/LinkActivityDialog;->colorValue(Ljava/lang/String;I)I

    move-result p2

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 287
    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 p3, -0x1

    const/4 v1, -0x2

    invoke-direct {p2, p3, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/4 p3, 0x4

    .line 289
    invoke-direct {p0, p3}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result p3

    iput p3, p2, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 290
    invoke-virtual {p1, v0, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method private dp(I)I
    .registers 3

    int-to-float p1, p1

    .line 422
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

    .line 133
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->list:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->removeAllViews()V

    .line 134
    invoke-static {}, Lorg/vekendian/nexus/link/LinkActivity;->snapshot()Ljava/util/List;

    move-result-object v0

    .line 135
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_46

    .line 136
    new-instance v0, Landroid/widget/TextView;

    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    invoke-direct {v0, v1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    const-string v1, "nexus_str_link_activity_empty"

    const-string v2, "No agent activity yet"

    .line 137
    invoke-direct {p0, v1, v2}, Lorg/vekendian/nexus/link/LinkActivityDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 v1, 0x41500000    # 13.0f

    .line 138
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextSize(F)V

    const v1, -0x575750

    const-string v2, "nexus_text2"

    .line 139
    invoke-direct {p0, v2, v1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->colorValue(Ljava/lang/String;I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    const/16 v1, 0xc

    .line 140
    invoke-direct {p0, v1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v2

    invoke-direct {p0, v1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v1

    const/4 v3, 0x0

    invoke-virtual {v0, v3, v2, v3, v1}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 141
    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->list:Landroid/widget/LinearLayout;

    invoke-virtual {v1, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    return-void

    .line 144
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

    .line 145
    iget-object v2, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->list:Landroid/widget/LinearLayout;

    invoke-direct {p0, v1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->row(Lorg/vekendian/nexus/link/LinkActivity$Entry;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v2, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 146
    new-instance v1, Landroid/view/View;

    iget-object v2, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    invoke-direct {v1, v2}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    const v2, 0x1fffffff

    .line 147
    invoke-virtual {v1, v2}, Landroid/view/View;->setBackgroundColor(I)V

    .line 148
    iget-object v2, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->list:Landroid/widget/LinearLayout;

    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v4, -0x1

    const/4 v5, 0x1

    .line 149
    invoke-direct {p0, v5}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v5

    invoke-direct {v3, v4, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 148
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

    .line 351
    invoke-virtual {p0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p0

    array-length v1, p0

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_e
    if-ge v3, v1, :cond_3d

    aget-object v4, p0, v3

    .line 352
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v4

    .line 353
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v5

    if-lez v5, :cond_3a

    .line 354
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result p0

    const/16 v0, 0x3c

    if-le p0, v0, :cond_39

    .line 355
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

    .line 372
    new-instance v0, Landroid/graphics/drawable/StateListDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/StateListDrawable;-><init>()V

    const/4 v1, 0x1

    new-array v1, v1, [I

    const v2, 0x10100a7

    const/4 v3, 0x0

    aput v2, v1, v3

    const v2, 0x1fffffff

    const v4, 0x4dffffff    # 5.3687088E8f

    .line 374
    invoke-direct {p0, v2, v4}, Lorg/vekendian/nexus/link/LinkActivityDialog;->shape(II)Landroid/graphics/drawable/Drawable;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/graphics/drawable/StateListDrawable;->addState([ILandroid/graphics/drawable/Drawable;)V

    new-array v1, v3, [I

    .line 375
    invoke-direct {p0, v3, v4}, Lorg/vekendian/nexus/link/LinkActivityDialog;->shape(II)Landroid/graphics/drawable/Drawable;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/graphics/drawable/StateListDrawable;->addState([ILandroid/graphics/drawable/Drawable;)V

    return-object v0
.end method

.method private resourceId(Ljava/lang/String;Ljava/lang/String;)I
    .registers 5

    .line 427
    :try_start_0
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    .line 428
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    .line 427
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
    .registers 13

    .line 155
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    .line 156
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v2, 0x0

    .line 157
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v3, 0x10

    .line 158
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->setGravity(I)V

    const/16 v3, 0x8

    .line 159
    invoke-direct {p0, v3}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v4

    invoke-direct {p0, v3}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v3

    invoke-virtual {v1, v2, v4, v2, v3}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    const/4 v3, 0x1

    .line 160
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->setClickable(Z)V

    .line 161
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->setFocusable(Z)V

    .line 163
    new-instance v4, Landroid/widget/TextView;

    invoke-direct {v4, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 164
    sget-object v5, Lorg/vekendian/nexus/link/LinkActivityDialog;->TIME:Ljava/text/SimpleDateFormat;

    new-instance v6, Ljava/util/Date;

    iget-wide v7, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->time:J

    invoke-direct {v6, v7, v8}, Ljava/util/Date;-><init>(J)V

    invoke-virtual {v5, v6}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 v5, 0x41400000    # 12.0f

    .line 165
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setTextSize(F)V

    .line 166
    sget-object v6, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {v4, v6}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    const-string v6, "nexus_text2"

    const v7, -0x575750

    .line 167
    invoke-direct {p0, v6, v7}, Lorg/vekendian/nexus/link/LinkActivityDialog;->colorValue(Ljava/lang/String;I)I

    move-result v8

    invoke-virtual {v4, v8}, Landroid/widget/TextView;->setTextColor(I)V

    .line 168
    new-instance v8, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v9, 0x3e

    invoke-direct {p0, v9}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v9

    const/4 v10, -0x2

    invoke-direct {v8, v9, v10}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v1, v4, v8}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 171
    new-instance v4, Landroid/widget/TextView;

    invoke-direct {v4, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 172
    iget-object v8, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->status:Ljava/lang/String;

    invoke-direct {p0, v8}, Lorg/vekendian/nexus/link/LinkActivityDialog;->statusWord(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v4, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 173
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setTextSize(F)V

    .line 174
    sget-object v8, Landroid/graphics/Typeface;->DEFAULT_BOLD:Landroid/graphics/Typeface;

    invoke-virtual {v4, v8}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 175
    iget-object v8, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->status:Ljava/lang/String;

    invoke-direct {p0, v8}, Lorg/vekendian/nexus/link/LinkActivityDialog;->statusColor(Ljava/lang/String;)I

    move-result v8

    invoke-virtual {v4, v8}, Landroid/widget/TextView;->setTextColor(I)V

    .line 176
    new-instance v8, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v9, 0x4e

    invoke-direct {p0, v9}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v9

    invoke-direct {v8, v9, v10}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v1, v4, v8}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 179
    new-instance v4, Landroid/widget/LinearLayout;

    invoke-direct {v4, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 180
    invoke-virtual {v4, v3}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 182
    new-instance v8, Landroid/widget/TextView;

    invoke-direct {v8, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 183
    iget-object v9, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->input:Ljava/lang/String;

    invoke-static {v9}, Lorg/vekendian/nexus/link/LinkActivityDialog;->previewOf(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 184
    invoke-virtual {v8, v5}, Landroid/widget/TextView;->setTextSize(F)V

    .line 185
    sget-object v5, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {v8, v5}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 186
    invoke-virtual {v8, v3}, Landroid/widget/TextView;->setSingleLine(Z)V

    const-string v3, "nexus_text"

    const v5, -0x171714

    .line 187
    invoke-direct {p0, v3, v5}, Lorg/vekendian/nexus/link/LinkActivityDialog;->colorValue(Ljava/lang/String;I)I

    move-result v3

    invoke-virtual {v8, v3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 188
    invoke-virtual {v4, v8}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 190
    new-instance v3, Landroid/widget/TextView;

    invoke-direct {v3, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 191
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget v5, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->inputBytes:I

    invoke-static {v5}, Lorg/vekendian/nexus/link/LinkActivityDialog;->sizeText(I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, " in \u00b7 "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v5, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->outputBytes:I

    .line 192
    invoke-static {v5}, Lorg/vekendian/nexus/link/LinkActivityDialog;->sizeText(I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, " out \u00b7 "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v8, p1, Lorg/vekendian/nexus/link/LinkActivity$Entry;->ms:J

    invoke-virtual {v0, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v5, " ms"

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 191
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 v0, 0x41300000    # 11.0f

    .line 193
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 194
    invoke-direct {p0, v6, v7}, Lorg/vekendian/nexus/link/LinkActivityDialog;->colorValue(Ljava/lang/String;I)I

    move-result v0

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 195
    invoke-virtual {v4, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 197
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-direct {v0, v2, v10, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v1, v4, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 200
    new-instance v0, Lorg/vekendian/nexus/link/LinkActivityDialog$3;

    invoke-direct {v0, p0, p1}, Lorg/vekendian/nexus/link/LinkActivityDialog$3;-><init>(Lorg/vekendian/nexus/link/LinkActivityDialog;Lorg/vekendian/nexus/link/LinkActivity$Entry;)V

    invoke-virtual {v1, v0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-object v1
.end method

.method private section(Landroid/widget/LinearLayout;Ljava/lang/String;)V
    .registers 6

    .line 294
    new-instance v0, Landroid/widget/TextView;

    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    invoke-direct {v0, v1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 295
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 p2, 0x41500000    # 13.0f

    .line 296
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTextSize(F)V

    const-string p2, "nexus_text2"

    const v1, -0x575750

    .line 297
    invoke-direct {p0, p2, v1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->colorValue(Ljava/lang/String;I)I

    move-result p2

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 298
    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, -0x1

    const/4 v2, -0x2

    invoke-direct {p2, v1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/16 v1, 0xe

    .line 300
    invoke-direct {p0, v1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v1

    iput v1, p2, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    const/4 v1, 0x4

    .line 301
    invoke-direct {p0, v1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v1

    iput v1, p2, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 302
    invoke-virtual {p1, v0, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method private shape(II)Landroid/graphics/drawable/Drawable;
    .registers 5

    .line 380
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    const/4 v1, 0x0

    .line 381
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setShape(I)V

    const/16 v1, 0xa

    .line 382
    invoke-direct {p0, v1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->dp(I)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    if-eqz p1, :cond_18

    .line 384
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    :cond_18
    if-eqz p2, :cond_22

    const/4 p1, 0x1

    .line 387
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

    .line 363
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

    .line 366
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

    .line 368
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

    .line 334
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_c

    const p1, -0xbc5fb9

    return p1

    :cond_c
    const-string v0, "error"

    .line 337
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_18

    const p1, -0x1ac6cb

    return p1

    :cond_18
    const-string v0, "interrupted"

    .line 340
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2a

    const p1, -0x85e6

    const-string v0, "nexus_orange"

    .line 341
    invoke-direct {p0, v0, p1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->colorValue(Ljava/lang/String;I)I

    move-result p1

    return p1

    :cond_2a
    const p1, -0x575750

    return p1
.end method

.method private statusWord(Ljava/lang/String;)Ljava/lang/String;
    .registers 3

    const-string v0, "ok"

    .line 318
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_b

    const-string p1, "OK"

    return-object p1

    :cond_b
    const-string v0, "interrupted"

    .line 321
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_16

    const-string p1, "Interrupted"

    return-object p1

    :cond_16
    const-string v0, "busy"

    .line 324
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_21

    const-string p1, "Busy"

    return-object p1

    :cond_21
    const-string v0, "stuck"

    .line 327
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

    .line 394
    invoke-virtual {p1}, Landroid/app/AlertDialog;->getWindow()Landroid/view/Window;

    move-result-object p1

    if-nez p1, :cond_7

    return-void

    :cond_7
    const-string v0, "nexus_bg_dialog"

    const-string v1, "drawable"

    .line 398
    invoke-direct {p0, v0, v1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->resourceId(Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    if-eqz v0, :cond_14

    .line 400
    invoke-virtual {p1, v0}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    .line 403
    :cond_14
    :try_start_14
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_20

    const/16 v0, 0x7f6

    .line 404
    invoke-virtual {p1, v0}, Landroid/view/Window;->setType(I)V

    goto :goto_25

    :cond_20
    const/16 v0, 0x7d2

    .line 406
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

    .line 435
    invoke-direct {p0, p1, v0}, Lorg/vekendian/nexus/link/LinkActivityDialog;->resourceId(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_9

    return-object p2

    .line 440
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

    .line 415
    :try_start_0
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    const/4 v1, 0x0

    invoke-static {v0, p1, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V
    :try_end_a
    .catchall {:try_start_0 .. :try_end_a} :catchall_a

    :catchall_a
    return-void
.end method


# virtual methods
.method show()V
    .registers 5

    .line 58
    :try_start_0
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkActivityDialog;->build()Landroid/widget/LinearLayout;

    move-result-object v0

    .line 59
    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->activity:Landroid/content/Context;

    invoke-static {v1}, Lorg/vekendian/nexus/modules/NexusHost;->dialogBuilder(Landroid/content/Context;)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    const-string v2, "nexus_str_link_activity"

    const-string v3, "Activity"

    .line 60
    invoke-direct {p0, v2, v3}, Lorg/vekendian/nexus/link/LinkActivityDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    .line 61
    invoke-virtual {v1, v0}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const/4 v1, 0x1

    .line 62
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setCancelable(Z)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 63
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v0

    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->dialog:Landroid/app/AlertDialog;

    .line 64
    invoke-direct {p0, v0}, Lorg/vekendian/nexus/link/LinkActivityDialog;->styleWindow(Landroid/app/AlertDialog;)V

    .line 65
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkActivityDialog;->dialog:Landroid/app/AlertDialog;

    invoke-virtual {v0}, Landroid/app/AlertDialog;->show()V
    :try_end_2d
    .catchall {:try_start_0 .. :try_end_2d} :catchall_2e

    goto :goto_43

    :catchall_2e
    move-exception v0

    .line 67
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

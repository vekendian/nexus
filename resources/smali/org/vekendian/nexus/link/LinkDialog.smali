.class final Lorg/vekendian/nexus/link/LinkDialog;
.super Ljava/lang/Object;
.source "LinkDialog.java"


# instance fields
.field private action:Landroid/widget/Button;

.field private final activity:Landroid/content/Context;

.field private addressValue:Landroid/widget/TextView;

.field private dialog:Landroid/app/AlertDialog;

.field private dot:Landroid/widget/TextView;

.field private feedback:Landroid/widget/TextView;

.field private final hideFeedback:Ljava/lang/Runnable;

.field private hint:Landroid/widget/TextView;

.field private portValue:Landroid/widget/TextView;

.field private promptBlock:Landroid/widget/LinearLayout;

.field private promptValue:Landroid/widget/TextView;

.field private status:Landroid/widget/TextView;

.field private tokenValue:Landroid/widget/TextView;

.field private final ui:Landroid/os/Handler;

.field private usageBlock:Landroid/widget/LinearLayout;

.field private usageValue:Landroid/widget/TextView;


# direct methods
.method constructor <init>(Landroid/content/Context;)V
    .registers 4

    .line 66
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 55
    new-instance v0, Landroid/os/Handler;

    .line 56
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->ui:Landroid/os/Handler;

    .line 57
    new-instance v0, Lorg/vekendian/nexus/link/LinkDialog$1;

    invoke-direct {v0, p0}, Lorg/vekendian/nexus/link/LinkDialog$1;-><init>(Lorg/vekendian/nexus/link/LinkDialog;)V

    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->hideFeedback:Ljava/lang/Runnable;

    .line 67
    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    return-void
.end method

.method static synthetic access$000(Lorg/vekendian/nexus/link/LinkDialog;)Landroid/widget/TextView;
    .registers 1

    .line 39
    iget-object p0, p0, Lorg/vekendian/nexus/link/LinkDialog;->feedback:Landroid/widget/TextView;

    return-object p0
.end method

.method static synthetic access$100(Lorg/vekendian/nexus/link/LinkDialog;)Landroid/content/Context;
    .registers 1

    .line 39
    iget-object p0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    return-object p0
.end method

.method static synthetic access$200(Lorg/vekendian/nexus/link/LinkDialog;)V
    .registers 1

    .line 39
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkDialog;->toggle()V

    return-void
.end method

.method static synthetic access$300(Lorg/vekendian/nexus/link/LinkDialog;)Landroid/widget/TextView;
    .registers 1

    .line 39
    iget-object p0, p0, Lorg/vekendian/nexus/link/LinkDialog;->addressValue:Landroid/widget/TextView;

    return-object p0
.end method

.method static synthetic access$400(Lorg/vekendian/nexus/link/LinkDialog;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .registers 4

    .line 39
    invoke-direct {p0, p1, p2, p3}, Lorg/vekendian/nexus/link/LinkDialog;->copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method static synthetic access$500(Lorg/vekendian/nexus/link/LinkDialog;)V
    .registers 1

    .line 39
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkDialog;->refresh()V

    return-void
.end method

.method static synthetic access$600(Lorg/vekendian/nexus/link/LinkDialog;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .registers 3

    .line 39
    invoke-direct {p0, p1, p2}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method static synthetic access$700(Lorg/vekendian/nexus/link/LinkDialog;Ljava/lang/String;)V
    .registers 2

    .line 39
    invoke-direct {p0, p1}, Lorg/vekendian/nexus/link/LinkDialog;->flash(Ljava/lang/String;)V

    return-void
.end method

.method static synthetic access$800(Lorg/vekendian/nexus/link/LinkDialog;)Landroid/app/AlertDialog;
    .registers 1

    .line 39
    iget-object p0, p0, Lorg/vekendian/nexus/link/LinkDialog;->dialog:Landroid/app/AlertDialog;

    return-object p0
.end method

.method static synthetic access$900(Lorg/vekendian/nexus/link/LinkDialog;Ljava/lang/String;)V
    .registers 2

    .line 39
    invoke-direct {p0, p1}, Lorg/vekendian/nexus/link/LinkDialog;->copy(Ljava/lang/String;)V

    return-void
.end method

.method private actionButton(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)Landroid/widget/Button;
    .registers 7

    .line 402
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    .line 403
    new-instance v1, Landroid/widget/Button;

    invoke-direct {v1, v0}, Landroid/widget/Button;-><init>(Landroid/content/Context;)V

    .line 404
    invoke-direct {p0, p1, p2}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    const/4 p1, 0x0

    .line 405
    invoke-virtual {v1, p1}, Landroid/widget/Button;->setAllCaps(Z)V

    const/high16 p2, 0x41400000    # 12.0f

    .line 406
    invoke-virtual {v1, p2}, Landroid/widget/Button;->setTextSize(F)V

    .line 407
    const-string p2, "nexus_orange"

    const v0, -0x8600

    invoke-direct {p0, p2, v0}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result p2

    invoke-virtual {v1, p2}, Landroid/widget/Button;->setTextColor(I)V

    .line 410
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkDialog;->actionPill()Landroid/graphics/drawable/Drawable;

    move-result-object p2

    invoke-virtual {v1, p2}, Landroid/widget/Button;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 411
    invoke-virtual {v1, p1}, Landroid/widget/Button;->setMinWidth(I)V

    .line 412
    invoke-virtual {v1, p1}, Landroid/widget/Button;->setMinimumWidth(I)V

    const/16 p1, 0x30

    .line 413
    invoke-direct {p0, p1}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result p1

    invoke-virtual {v1, p1}, Landroid/widget/Button;->setMinimumHeight(I)V

    const/16 p1, 0xc

    .line 414
    invoke-direct {p0, p1}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result p2

    const/4 v0, 0x2

    invoke-direct {p0, v0}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v2

    invoke-direct {p0, p1}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result p1

    invoke-direct {p0, v0}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v0

    invoke-virtual {v1, p2, v2, p1, v0}, Landroid/widget/Button;->setPadding(IIII)V

    .line 415
    new-instance p1, Lorg/vekendian/nexus/link/LinkDialog$10;

    invoke-direct {p1, p0, p3}, Lorg/vekendian/nexus/link/LinkDialog$10;-><init>(Lorg/vekendian/nexus/link/LinkDialog;Ljava/lang/Runnable;)V

    invoke-virtual {v1, p1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-object v1
.end method

.method private actionPill()Landroid/graphics/drawable/Drawable;
    .registers 4

    const v0, 0x66ff7a1a

    const v1, 0x33ff7a1a

    const/4 v2, 0x0

    .line 541
    invoke-direct {p0, v2, v0, v1}, Lorg/vekendian/nexus/link/LinkDialog;->stateful(III)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    return-object v0
.end method

.method private addPrompt(Landroid/widget/LinearLayout;)Landroid/widget/TextView;
    .registers 9

    .line 322
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    .line 324
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v2, 0x1

    .line 325
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v3, 0xc

    .line 326
    invoke-direct {p0, v3}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v3

    const/4 v4, 0x0

    invoke-virtual {v1, v4, v3, v4, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 328
    new-instance v3, Landroid/widget/TextView;

    invoke-direct {v3, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 329
    const-string v5, "nexus_str_link_prompt"

    const-string v6, "Agent prompt"

    invoke-direct {p0, v5, v6}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 v5, 0x41500000    # 13.0f

    .line 330
    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setTextSize(F)V

    .line 331
    const-string v5, "nexus_text2"

    const v6, -0x575750

    invoke-direct {p0, v5, v6}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v5

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setTextColor(I)V

    .line 332
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 334
    new-instance v3, Landroid/widget/LinearLayout;

    invoke-direct {v3, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 335
    invoke-virtual {v3, v4}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v5, 0x10

    .line 336
    invoke-virtual {v3, v5}, Landroid/widget/LinearLayout;->setGravity(I)V

    const/4 v5, 0x2

    .line 337
    invoke-direct {p0, v5}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v5

    invoke-virtual {v3, v4, v5, v4, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 339
    new-instance v5, Landroid/widget/TextView;

    invoke-direct {v5, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    const/high16 v0, 0x41300000    # 11.0f

    .line 340
    invoke-virtual {v5, v0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 341
    sget-object v0, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {v5, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 342
    const-string v0, "nexus_text"

    const v6, -0x171714

    invoke-direct {p0, v0, v6}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v0

    invoke-virtual {v5, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 343
    invoke-virtual {v5, v2}, Landroid/widget/TextView;->setTextIsSelectable(Z)V

    .line 344
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x2

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-direct {v0, v4, v2, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v3, v5, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 347
    new-instance v0, Lorg/vekendian/nexus/link/LinkDialog$8;

    invoke-direct {v0, p0, v5}, Lorg/vekendian/nexus/link/LinkDialog$8;-><init>(Lorg/vekendian/nexus/link/LinkDialog;Landroid/widget/TextView;)V

    const-string v2, "nexus_str_link_copy"

    const-string v4, "Copy"

    invoke-direct {p0, v2, v4, v0}, Lorg/vekendian/nexus/link/LinkDialog;->actionButton(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)Landroid/widget/Button;

    move-result-object v0

    invoke-virtual {v3, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 353
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 354
    invoke-virtual {p1, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 355
    iput-object v1, p0, Lorg/vekendian/nexus/link/LinkDialog;->promptBlock:Landroid/widget/LinearLayout;

    return-object v5
.end method

.method private addRow(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)Landroid/widget/TextView;
    .registers 13

    .line 237
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    .line 238
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v2, 0x0

    .line 239
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v3, 0x10

    .line 240
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->setGravity(I)V

    const/4 v3, 0x6

    .line 241
    invoke-direct {p0, v3}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v3

    invoke-virtual {v1, v2, v3, v2, v2}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 243
    new-instance v3, Landroid/widget/TextView;

    invoke-direct {v3, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 244
    invoke-direct {p0, p2, p3}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v3, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 p2, 0x41500000    # 13.0f

    .line 245
    invoke-virtual {v3, p2}, Landroid/widget/TextView;->setTextSize(F)V

    .line 246
    const-string p3, "nexus_text2"

    const v4, -0x575750

    invoke-direct {p0, p3, v4}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result p3

    invoke-virtual {v3, p3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 247
    new-instance p3, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v4, 0x4e

    invoke-direct {p0, v4}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v4

    const/4 v5, -0x2

    invoke-direct {p3, v4, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v1, v3, p3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 250
    new-instance p3, Landroid/widget/TextView;

    invoke-direct {p3, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 251
    invoke-virtual {p3, p2}, Landroid/widget/TextView;->setTextSize(F)V

    .line 252
    sget-object p2, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {p3, p2}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 253
    const-string p2, "nexus_text"

    const v0, -0x171714

    invoke-direct {p0, p2, v0}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result p2

    invoke-virtual {p3, p2}, Landroid/widget/TextView;->setTextColor(I)V

    const/4 p2, 0x1

    .line 254
    invoke-virtual {p3, p2}, Landroid/widget/TextView;->setTextIsSelectable(Z)V

    .line 255
    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-direct {p2, v2, v5, v0}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v1, p3, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    if-eqz p6, :cond_74

    .line 259
    invoke-direct {p0, p4, p5, p6}, Lorg/vekendian/nexus/link/LinkDialog;->actionButton(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)Landroid/widget/Button;

    move-result-object p2

    invoke-virtual {v1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 262
    :cond_74
    invoke-virtual {p1, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    return-object p3
.end method

.method private addToken(Landroid/widget/LinearLayout;)Landroid/widget/TextView;
    .registers 10

    .line 274
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    .line 276
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v2, 0x1

    .line 277
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v3, 0xa

    .line 278
    invoke-direct {p0, v3}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v3

    const/4 v4, 0x0

    invoke-virtual {v1, v4, v3, v4, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 280
    new-instance v3, Landroid/widget/TextView;

    invoke-direct {v3, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 281
    const-string v5, "nexus_str_link_token"

    const-string v6, "Token"

    invoke-direct {p0, v5, v6}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 v5, 0x41500000    # 13.0f

    .line 282
    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setTextSize(F)V

    .line 283
    const-string v6, "nexus_text2"

    const v7, -0x575750

    invoke-direct {p0, v6, v7}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v6

    invoke-virtual {v3, v6}, Landroid/widget/TextView;->setTextColor(I)V

    .line 284
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 286
    new-instance v3, Landroid/widget/LinearLayout;

    invoke-direct {v3, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 287
    invoke-virtual {v3, v4}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v6, 0x10

    .line 288
    invoke-virtual {v3, v6}, Landroid/widget/LinearLayout;->setGravity(I)V

    const/4 v6, 0x2

    .line 289
    invoke-direct {p0, v6}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v6

    invoke-virtual {v3, v4, v6, v4, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 291
    new-instance v6, Landroid/widget/TextView;

    invoke-direct {v6, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 292
    invoke-virtual {v6, v5}, Landroid/widget/TextView;->setTextSize(F)V

    .line 293
    sget-object v0, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {v6, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 294
    const-string v0, "nexus_text"

    const v5, -0x171714

    invoke-direct {p0, v0, v5}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v0

    invoke-virtual {v6, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 295
    invoke-virtual {v6, v2}, Landroid/widget/TextView;->setTextIsSelectable(Z)V

    .line 296
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x2

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-direct {v0, v4, v2, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v3, v6, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 299
    new-instance v0, Lorg/vekendian/nexus/link/LinkDialog$6;

    invoke-direct {v0, p0, v6}, Lorg/vekendian/nexus/link/LinkDialog$6;-><init>(Lorg/vekendian/nexus/link/LinkDialog;Landroid/widget/TextView;)V

    const-string v2, "nexus_str_link_copy"

    const-string v4, "Copy"

    invoke-direct {p0, v2, v4, v0}, Lorg/vekendian/nexus/link/LinkDialog;->actionButton(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)Landroid/widget/Button;

    move-result-object v0

    invoke-virtual {v3, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 304
    new-instance v0, Lorg/vekendian/nexus/link/LinkDialog$7;

    invoke-direct {v0, p0}, Lorg/vekendian/nexus/link/LinkDialog$7;-><init>(Lorg/vekendian/nexus/link/LinkDialog;)V

    const-string v2, "nexus_str_link_rotate_token"

    const-string v4, "Rotate token"

    invoke-direct {p0, v2, v4, v0}, Lorg/vekendian/nexus/link/LinkDialog;->actionButton(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)Landroid/widget/Button;

    move-result-object v0

    invoke-virtual {v3, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 312
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 313
    invoke-virtual {p1, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    return-object v6
.end method

.method private addUsagePrompt(Landroid/widget/LinearLayout;)Landroid/widget/TextView;
    .registers 9

    .line 364
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    .line 366
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v2, 0x1

    .line 367
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v3, 0xc

    .line 368
    invoke-direct {p0, v3}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v3

    const/4 v4, 0x0

    invoke-virtual {v1, v4, v3, v4, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 370
    new-instance v3, Landroid/widget/TextView;

    invoke-direct {v3, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 371
    const-string v5, "nexus_str_link_usage_prompt"

    const-string v6, "Usage prompt"

    invoke-direct {p0, v5, v6}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 v5, 0x41500000    # 13.0f

    .line 372
    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setTextSize(F)V

    .line 373
    const-string v5, "nexus_text2"

    const v6, -0x575750

    invoke-direct {p0, v5, v6}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v5

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setTextColor(I)V

    .line 374
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 376
    new-instance v3, Landroid/widget/LinearLayout;

    invoke-direct {v3, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 377
    invoke-virtual {v3, v4}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v5, 0x10

    .line 378
    invoke-virtual {v3, v5}, Landroid/widget/LinearLayout;->setGravity(I)V

    const/4 v5, 0x2

    .line 379
    invoke-direct {p0, v5}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v5

    invoke-virtual {v3, v4, v5, v4, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 381
    new-instance v5, Landroid/widget/TextView;

    invoke-direct {v5, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    const/high16 v0, 0x41300000    # 11.0f

    .line 382
    invoke-virtual {v5, v0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 383
    sget-object v0, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {v5, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 384
    const-string v0, "nexus_text"

    const v6, -0x171714

    invoke-direct {p0, v0, v6}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v0

    invoke-virtual {v5, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 385
    invoke-virtual {v5, v2}, Landroid/widget/TextView;->setTextIsSelectable(Z)V

    .line 386
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x2

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-direct {v0, v4, v2, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v3, v5, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 389
    new-instance v0, Lorg/vekendian/nexus/link/LinkDialog$9;

    invoke-direct {v0, p0, v5}, Lorg/vekendian/nexus/link/LinkDialog$9;-><init>(Lorg/vekendian/nexus/link/LinkDialog;Landroid/widget/TextView;)V

    const-string v2, "nexus_str_link_copy"

    const-string v4, "Copy"

    invoke-direct {p0, v2, v4, v0}, Lorg/vekendian/nexus/link/LinkDialog;->actionButton(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)Landroid/widget/Button;

    move-result-object v0

    invoke-virtual {v3, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 395
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 396
    invoke-virtual {p1, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 397
    iput-object v1, p0, Lorg/vekendian/nexus/link/LinkDialog;->usageBlock:Landroid/widget/LinearLayout;

    return-object v5
.end method

.method private build()Landroid/widget/LinearLayout;
    .registers 18

    move-object/from16 v0, p0

    .line 105
    iget-object v7, v0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    .line 106
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v7}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v8, 0x1

    .line 107
    invoke-virtual {v1, v8}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v2, 0x14

    .line 108
    invoke-direct {v0, v2}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v9

    const/16 v10, 0x8

    .line 109
    invoke-direct {v0, v10}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v2

    const/4 v11, 0x4

    invoke-direct {v0, v11}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v3

    invoke-virtual {v1, v9, v2, v9, v3}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 111
    new-instance v2, Landroid/widget/LinearLayout;

    invoke-direct {v2, v7}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v12, 0x0

    .line 112
    invoke-virtual {v2, v12}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v3, 0x10

    .line 113
    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 115
    new-instance v3, Landroid/widget/TextView;

    invoke-direct {v3, v7}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    iput-object v3, v0, Lorg/vekendian/nexus/link/LinkDialog;->dot:Landroid/widget/TextView;

    .line 116
    const-string v4, "\u25cf"

    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 117
    iget-object v3, v0, Lorg/vekendian/nexus/link/LinkDialog;->dot:Landroid/widget/TextView;

    const/high16 v4, 0x41800000    # 16.0f

    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setTextSize(F)V

    .line 118
    iget-object v3, v0, Lorg/vekendian/nexus/link/LinkDialog;->dot:Landroid/widget/TextView;

    invoke-virtual {v3, v11}, Landroid/widget/TextView;->setImportantForAccessibility(I)V

    .line 119
    iget-object v3, v0, Lorg/vekendian/nexus/link/LinkDialog;->dot:Landroid/widget/TextView;

    invoke-direct {v0, v10}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v4

    invoke-virtual {v3, v12, v12, v4, v12}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 120
    iget-object v3, v0, Lorg/vekendian/nexus/link/LinkDialog;->dot:Landroid/widget/TextView;

    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 122
    new-instance v3, Landroid/widget/TextView;

    invoke-direct {v3, v7}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    iput-object v3, v0, Lorg/vekendian/nexus/link/LinkDialog;->status:Landroid/widget/TextView;

    const/high16 v4, 0x41700000    # 15.0f

    .line 123
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setTextSize(F)V

    .line 124
    iget-object v3, v0, Lorg/vekendian/nexus/link/LinkDialog;->status:Landroid/widget/TextView;

    const-string v4, "nexus_text"

    const v5, -0x171714

    invoke-direct {v0, v4, v5}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v4

    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setTextColor(I)V

    .line 125
    iget-object v3, v0, Lorg/vekendian/nexus/link/LinkDialog;->status:Landroid/widget/TextView;

    new-instance v4, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v13, -0x2

    const/high16 v14, 0x3f800000    # 1.0f

    invoke-direct {v4, v12, v13, v14}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v2, v3, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 127
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 129
    new-instance v2, Landroid/widget/Button;

    invoke-direct {v2, v7}, Landroid/widget/Button;-><init>(Landroid/content/Context;)V

    iput-object v2, v0, Lorg/vekendian/nexus/link/LinkDialog;->action:Landroid/widget/Button;

    .line 130
    invoke-virtual {v2, v12}, Landroid/widget/Button;->setAllCaps(Z)V

    .line 131
    iget-object v2, v0, Lorg/vekendian/nexus/link/LinkDialog;->action:Landroid/widget/Button;

    const/16 v3, 0x11

    invoke-virtual {v2, v3}, Landroid/widget/Button;->setGravity(I)V

    .line 132
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v15, -0x1

    invoke-direct {v2, v15, v13}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/16 v3, 0xc

    .line 134
    invoke-direct {v0, v3}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v4

    iput v4, v2, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 135
    invoke-direct {v0, v11}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v4

    iput v4, v2, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 136
    iget-object v4, v0, Lorg/vekendian/nexus/link/LinkDialog;->action:Landroid/widget/Button;

    invoke-virtual {v1, v4, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 137
    iget-object v2, v0, Lorg/vekendian/nexus/link/LinkDialog;->action:Landroid/widget/Button;

    new-instance v4, Lorg/vekendian/nexus/link/LinkDialog$2;

    invoke-direct {v4, v0}, Lorg/vekendian/nexus/link/LinkDialog$2;-><init>(Lorg/vekendian/nexus/link/LinkDialog;)V

    invoke-virtual {v2, v4}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 143
    new-instance v6, Lorg/vekendian/nexus/link/LinkDialog$3;

    invoke-direct {v6, v0}, Lorg/vekendian/nexus/link/LinkDialog$3;-><init>(Lorg/vekendian/nexus/link/LinkDialog;)V

    const-string v2, "nexus_str_link_address"

    const/16 v4, 0xc

    const-string v3, "Address"

    const/16 v5, 0xc

    const-string v4, "nexus_str_link_copy"

    const/16 v16, 0xc

    const-string v5, "Copy"

    const/16 v11, 0xc

    invoke-direct/range {v0 .. v6}, Lorg/vekendian/nexus/link/LinkDialog;->addRow(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)Landroid/widget/TextView;

    move-result-object v2

    iput-object v2, v0, Lorg/vekendian/nexus/link/LinkDialog;->addressValue:Landroid/widget/TextView;

    .line 150
    new-instance v6, Lorg/vekendian/nexus/link/LinkDialog$4;

    invoke-direct {v6, v0}, Lorg/vekendian/nexus/link/LinkDialog$4;-><init>(Lorg/vekendian/nexus/link/LinkDialog;)V

    const-string v2, "nexus_str_link_port"

    const-string v3, "Port"

    const-string v4, "nexus_str_link_port_new"

    const-string v5, "New port"

    invoke-direct/range {v0 .. v6}, Lorg/vekendian/nexus/link/LinkDialog;->addRow(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)Landroid/widget/TextView;

    move-result-object v2

    iput-object v2, v0, Lorg/vekendian/nexus/link/LinkDialog;->portValue:Landroid/widget/TextView;

    .line 167
    invoke-direct {v0, v1}, Lorg/vekendian/nexus/link/LinkDialog;->addToken(Landroid/widget/LinearLayout;)Landroid/widget/TextView;

    move-result-object v2

    iput-object v2, v0, Lorg/vekendian/nexus/link/LinkDialog;->tokenValue:Landroid/widget/TextView;

    .line 169
    invoke-direct {v0, v1}, Lorg/vekendian/nexus/link/LinkDialog;->addPrompt(Landroid/widget/LinearLayout;)Landroid/widget/TextView;

    move-result-object v2

    iput-object v2, v0, Lorg/vekendian/nexus/link/LinkDialog;->promptValue:Landroid/widget/TextView;

    .line 170
    invoke-direct {v0, v1}, Lorg/vekendian/nexus/link/LinkDialog;->addUsagePrompt(Landroid/widget/LinearLayout;)Landroid/widget/TextView;

    move-result-object v2

    iput-object v2, v0, Lorg/vekendian/nexus/link/LinkDialog;->usageValue:Landroid/widget/TextView;

    .line 175
    new-instance v2, Landroid/widget/TextView;

    invoke-direct {v2, v7}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    iput-object v2, v0, Lorg/vekendian/nexus/link/LinkDialog;->feedback:Landroid/widget/TextView;

    const/high16 v3, 0x41400000    # 12.0f

    .line 176
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setTextSize(F)V

    .line 177
    iget-object v2, v0, Lorg/vekendian/nexus/link/LinkDialog;->feedback:Landroid/widget/TextView;

    const-string v4, "nexus_orange"

    const v5, -0x8600

    invoke-direct {v0, v4, v5}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v4

    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setTextColor(I)V

    .line 178
    iget-object v2, v0, Lorg/vekendian/nexus/link/LinkDialog;->feedback:Landroid/widget/TextView;

    invoke-virtual {v2, v10}, Landroid/widget/TextView;->setVisibility(I)V

    .line 179
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v2, v15, v13}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/16 v4, 0xa

    .line 181
    invoke-direct {v0, v4}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v4

    iput v4, v2, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 182
    iget-object v4, v0, Lorg/vekendian/nexus/link/LinkDialog;->feedback:Landroid/widget/TextView;

    invoke-virtual {v1, v4, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 184
    new-instance v2, Landroid/widget/TextView;

    invoke-direct {v2, v7}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    iput-object v2, v0, Lorg/vekendian/nexus/link/LinkDialog;->hint:Landroid/widget/TextView;

    .line 185
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setTextSize(F)V

    .line 186
    iget-object v2, v0, Lorg/vekendian/nexus/link/LinkDialog;->hint:Landroid/widget/TextView;

    const-string v3, "nexus_text2"

    const v4, -0x575750

    invoke-direct {v0, v3, v4}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v5

    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setTextColor(I)V

    .line 187
    iget-object v2, v0, Lorg/vekendian/nexus/link/LinkDialog;->hint:Landroid/widget/TextView;

    const-string v5, "nexus_str_link_hint"

    const-string v6, "Loopback only. Scripts run with full GameGuardian access."

    invoke-direct {v0, v5, v6}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 189
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v2, v15, v13}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 191
    invoke-direct {v0, v11}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v5

    iput v5, v2, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 192
    iget-object v5, v0, Lorg/vekendian/nexus/link/LinkDialog;->hint:Landroid/widget/TextView;

    invoke-virtual {v1, v5, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 197
    new-instance v2, Landroid/widget/ScrollView;

    invoke-direct {v2, v7}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 198
    invoke-virtual {v2, v1}, Landroid/widget/ScrollView;->addView(Landroid/view/View;)V

    .line 199
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v7}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 200
    invoke-virtual {v1, v8}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 201
    new-instance v5, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v5, v15, v12, v14}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v1, v2, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 205
    new-instance v2, Landroid/widget/LinearLayout;

    invoke-direct {v2, v7}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 206
    invoke-virtual {v2, v12}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const v5, 0x800005

    .line 207
    invoke-virtual {v2, v5}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 208
    new-instance v5, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v5, v15, v13}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 210
    invoke-direct {v0, v10}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v6

    iput v6, v5, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 211
    iput v9, v5, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 212
    iput v9, v5, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    const/4 v6, 0x4

    .line 213
    invoke-direct {v0, v6}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v6

    iput v6, v5, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 214
    invoke-virtual {v1, v2, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 216
    new-instance v5, Landroid/widget/Button;

    invoke-direct {v5, v7}, Landroid/widget/Button;-><init>(Landroid/content/Context;)V

    .line 217
    const-string v6, "nexus_str_perm_close"

    const-string v7, "Close"

    invoke-direct {v0, v6, v7}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 218
    invoke-virtual {v5, v12}, Landroid/widget/Button;->setAllCaps(Z)V

    .line 219
    invoke-direct {v0, v3, v4}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v3

    invoke-virtual {v5, v3}, Landroid/widget/Button;->setTextColor(I)V

    .line 220
    invoke-direct {v0}, Lorg/vekendian/nexus/link/LinkDialog;->quietPill()Landroid/graphics/drawable/Drawable;

    move-result-object v3

    invoke-virtual {v5, v3}, Landroid/widget/Button;->setBackground(Landroid/graphics/drawable/Drawable;)V

    const/16 v3, 0xe

    .line 221
    invoke-direct {v0, v3}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v4

    invoke-direct {v0, v3}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v3

    invoke-virtual {v5, v4, v12, v3, v12}, Landroid/widget/Button;->setPadding(IIII)V

    const/16 v3, 0x30

    .line 222
    invoke-direct {v0, v3}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v3

    invoke-virtual {v5, v3}, Landroid/widget/Button;->setMinimumHeight(I)V

    .line 223
    new-instance v3, Lorg/vekendian/nexus/link/LinkDialog$5;

    invoke-direct {v3, v0}, Lorg/vekendian/nexus/link/LinkDialog$5;-><init>(Lorg/vekendian/nexus/link/LinkDialog;)V

    invoke-virtual {v5, v3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 230
    invoke-virtual {v2, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    return-object v1
.end method

.method private colorValue(Ljava/lang/String;I)I
    .registers 4

    .line 614
    const-string v0, "color"

    invoke-direct {p0, p1, v0}, Lorg/vekendian/nexus/link/LinkDialog;->resourceId(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_9

    goto :goto_14

    .line 619
    :cond_9
    :try_start_9
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getColor(I)I

    move-result p1
    :try_end_13
    .catchall {:try_start_9 .. :try_end_13} :catchall_14

    return p1

    :catchall_14
    :goto_14
    return p2
.end method

.method private copy(Ljava/lang/String;)V
    .registers 4

    .line 545
    const-string v0, "nexus_str_link_copied"

    const-string v1, "Token copied"

    invoke-direct {p0, p1, v0, v1}, Lorg/vekendian/nexus/link/LinkDialog;->copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .registers 6

    if-eqz p1, :cond_3e

    .line 549
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-eqz v0, :cond_3e

    const-string v0, "-"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_11

    goto :goto_3e

    .line 553
    :cond_11
    :try_start_11
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    const-string v1, "clipboard"

    .line 554
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/ClipboardManager;

    .line 555
    const-string v1, "Nexus Link"

    invoke-static {v1, p1}, Landroid/content/ClipData;->newPlainText(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/ClipData;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/content/ClipboardManager;->setPrimaryClip(Landroid/content/ClipData;)V

    .line 556
    invoke-direct {p0, p2, p3}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lorg/vekendian/nexus/link/LinkDialog;->flash(Ljava/lang/String;)V
    :try_end_2b
    .catchall {:try_start_11 .. :try_end_2b} :catchall_2c

    return-void

    :catchall_2c
    move-exception p1

    .line 559
    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "Could not copy: "

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lorg/vekendian/nexus/link/LinkDialog;->flash(Ljava/lang/String;)V

    :cond_3e
    :goto_3e
    return-void
.end method

.method private dp(I)I
    .registers 3

    int-to-float p1, p1

    .line 588
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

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

.method private drawable(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;
    .registers 4

    .line 626
    const-string v0, "drawable"

    invoke-direct {p0, p1, v0}, Lorg/vekendian/nexus/link/LinkDialog;->resourceId(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    const/4 v0, 0x0

    if-nez p1, :cond_a

    return-object v0

    .line 631
    :cond_a
    :try_start_a
    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, p1}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p1
    :try_end_14
    .catchall {:try_start_a .. :try_end_14} :catchall_15

    return-object p1

    :catchall_15
    return-object v0
.end method

.method private flash(Ljava/lang/String;)V
    .registers 5

    .line 565
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->feedback:Landroid/widget/TextView;

    if-nez v0, :cond_5

    return-void

    .line 568
    :cond_5
    invoke-virtual {v0}, Landroid/widget/TextView;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 569
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->feedback:Landroid/widget/TextView;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setAlpha(F)V

    .line 570
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->feedback:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 571
    iget-object p1, p0, Lorg/vekendian/nexus/link/LinkDialog;->feedback:Landroid/widget/TextView;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setVisibility(I)V

    .line 572
    iget-object p1, p0, Lorg/vekendian/nexus/link/LinkDialog;->ui:Landroid/os/Handler;

    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->hideFeedback:Ljava/lang/Runnable;

    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 573
    iget-object p1, p0, Lorg/vekendian/nexus/link/LinkDialog;->ui:Landroid/os/Handler;

    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->hideFeedback:Ljava/lang/Runnable;

    const-wide/16 v1, 0xa28

    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method private primaryPill()Landroid/graphics/drawable/Drawable;
    .registers 4

    const/4 v0, 0x0

    const/16 v1, -0x5fb3

    const v2, -0x8600

    .line 532
    invoke-direct {p0, v2, v0, v1}, Lorg/vekendian/nexus/link/LinkDialog;->stateful(III)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    return-object v0
.end method

.method private quietPill()Landroid/graphics/drawable/Drawable;
    .registers 4

    const v0, 0x4dffffff    # 5.3687088E8f

    const v1, 0x1fffffff

    const/4 v2, 0x0

    .line 536
    invoke-direct {p0, v2, v0, v1}, Lorg/vekendian/nexus/link/LinkDialog;->stateful(III)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    return-object v0
.end method

.method private refresh()V
    .registers 15

    .line 444
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    .line 445
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->running()Z

    move-result v1

    .line 446
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->address()Ljava/lang/String;

    move-result-object v2

    .line 447
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->port()I

    move-result v3

    .line 448
    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkHost;->token(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v4

    .line 449
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->problem()Ljava/lang/String;

    move-result-object v5

    .line 451
    const-string v6, ":"

    const/4 v7, 0x0

    if-eqz v1, :cond_68

    .line 452
    iget-object v5, p0, Lorg/vekendian/nexus/link/LinkDialog;->dot:Landroid/widget/TextView;

    const-string v8, "nexus_ok"

    const v9, -0xb52180

    invoke-direct {p0, v8, v9}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v8

    invoke-virtual {v5, v8}, Landroid/widget/TextView;->setTextColor(I)V

    .line 453
    iget-object v5, p0, Lorg/vekendian/nexus/link/LinkDialog;->status:Landroid/widget/TextView;

    const-string v8, "nexus_str_link_listening"

    const-string v9, "Listening on %1$s"

    invoke-direct {p0, v8, v9}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    const/4 v10, 0x1

    new-array v10, v10, [Ljava/lang/Object;

    aput-object v9, v10, v7

    invoke-static {v8, v10}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v5, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 455
    iget-object v5, p0, Lorg/vekendian/nexus/link/LinkDialog;->action:Landroid/widget/Button;

    const-string v8, "nexus_str_link_turn_off"

    const-string v9, "Turn off"

    invoke-direct {p0, v8, v9}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v5, v8}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 456
    iget-object v5, p0, Lorg/vekendian/nexus/link/LinkDialog;->action:Landroid/widget/Button;

    invoke-direct {p0, v5}, Lorg/vekendian/nexus/link/LinkDialog;->styleQuiet(Landroid/widget/Button;)V

    goto :goto_d3

    .line 464
    :cond_68
    iget-object v8, p0, Lorg/vekendian/nexus/link/LinkDialog;->dot:Landroid/widget/TextView;

    .line 457
    const-string v9, "Turn on"

    const-string v10, "nexus_str_link_turn_on"

    if-eqz v5, :cond_ac

    .line 458
    const-string v11, "nexus_bad"

    const v12, -0xa3a4

    invoke-direct {p0, v11, v12}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v11

    invoke-virtual {v8, v11}, Landroid/widget/TextView;->setTextColor(I)V

    .line 459
    iget-object v8, p0, Lorg/vekendian/nexus/link/LinkDialog;->status:Landroid/widget/TextView;

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    const-string v12, "nexus_str_link_bind_failed"

    const-string v13, "Could not start"

    invoke-direct {p0, v12, v13}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v12, ": "

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v8, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 461
    iget-object v5, p0, Lorg/vekendian/nexus/link/LinkDialog;->action:Landroid/widget/Button;

    invoke-direct {p0, v10, v9}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v5, v8}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 462
    iget-object v5, p0, Lorg/vekendian/nexus/link/LinkDialog;->action:Landroid/widget/Button;

    invoke-direct {p0, v5}, Lorg/vekendian/nexus/link/LinkDialog;->stylePrimary(Landroid/widget/Button;)V

    goto :goto_d3

    .line 464
    :cond_ac
    const-string v5, "nexus_text2"

    const v11, -0x575750

    invoke-direct {p0, v5, v11}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v5

    invoke-virtual {v8, v5}, Landroid/widget/TextView;->setTextColor(I)V

    .line 465
    iget-object v5, p0, Lorg/vekendian/nexus/link/LinkDialog;->status:Landroid/widget/TextView;

    const-string v8, "nexus_str_link_not_listening"

    const-string v11, "Not listening"

    invoke-direct {p0, v8, v11}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v5, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 466
    iget-object v5, p0, Lorg/vekendian/nexus/link/LinkDialog;->action:Landroid/widget/Button;

    invoke-direct {p0, v10, v9}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v5, v8}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 467
    iget-object v5, p0, Lorg/vekendian/nexus/link/LinkDialog;->action:Landroid/widget/Button;

    invoke-direct {p0, v5}, Lorg/vekendian/nexus/link/LinkDialog;->stylePrimary(Landroid/widget/Button;)V

    :goto_d3
    if-eqz v1, :cond_d6

    goto :goto_da

    .line 474
    :cond_d6
    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkHost;->rememberedPort(Landroid/content/Context;)I

    move-result v3

    .line 475
    :goto_da
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->addressValue:Landroid/widget/TextView;

    const-string v1, "-"

    if-lez v3, :cond_f3

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    goto :goto_f4

    :cond_f3
    move-object v2, v1

    :goto_f4
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 476
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->portValue:Landroid/widget/TextView;

    if-lez v3, :cond_ff

    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    :cond_ff
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 477
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->tokenValue:Landroid/widget/TextView;

    invoke-virtual {v0, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 481
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->promptBlock:Landroid/widget/LinearLayout;

    const/16 v1, 0x8

    if-lez v3, :cond_10f

    const/4 v2, 0x0

    goto :goto_111

    :cond_10f
    const/16 v2, 0x8

    :goto_111
    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setVisibility(I)V

    .line 482
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->promptValue:Landroid/widget/TextView;

    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->address()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v3, v4}, Lorg/vekendian/nexus/link/LinkPrompt;->line(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 483
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->usageBlock:Landroid/widget/LinearLayout;

    if-lez v3, :cond_126

    goto :goto_128

    :cond_126
    const/16 v7, 0x8

    :goto_128
    invoke-virtual {v0, v7}, Landroid/widget/LinearLayout;->setVisibility(I)V

    .line 484
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->usageValue:Landroid/widget/TextView;

    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->address()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v3}, Lorg/vekendian/nexus/link/LinkPrompt;->usage(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method private resourceId(Ljava/lang/String;Ljava/lang/String;)I
    .registers 5

    .line 593
    :try_start_0
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    .line 594
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    .line 593
    invoke-virtual {v0, p1, p2, v1}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1
    :try_end_10
    .catchall {:try_start_0 .. :try_end_10} :catchall_11

    return p1

    :catchall_11
    const/4 p1, 0x0

    return p1
.end method

.method private shape(II)Landroid/graphics/drawable/Drawable;
    .registers 5

    .line 519
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    const/4 v1, 0x0

    .line 520
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setShape(I)V

    const/16 v1, 0xa

    .line 521
    invoke-direct {p0, v1}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    if-eqz p1, :cond_18

    .line 523
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    :cond_18
    if-eqz p2, :cond_22

    const/4 p1, 0x1

    .line 526
    invoke-direct {p0, p1}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result p1

    invoke-virtual {v0, p1, p2}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    :cond_22
    return-object v0
.end method

.method private stateful(III)Landroid/graphics/drawable/Drawable;
    .registers 6

    .line 510
    new-instance v0, Landroid/graphics/drawable/StateListDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/StateListDrawable;-><init>()V

    const v1, 0x10100a7

    .line 512
    filled-new-array {v1}, [I

    move-result-object v1

    .line 513
    invoke-direct {p0, p3, p2}, Lorg/vekendian/nexus/link/LinkDialog;->shape(II)Landroid/graphics/drawable/Drawable;

    move-result-object p3

    .line 512
    invoke-virtual {v0, v1, p3}, Landroid/graphics/drawable/StateListDrawable;->addState([ILandroid/graphics/drawable/Drawable;)V

    const/4 p3, 0x0

    .line 514
    new-array p3, p3, [I

    invoke-direct {p0, p1, p2}, Lorg/vekendian/nexus/link/LinkDialog;->shape(II)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-virtual {v0, p3, p1}, Landroid/graphics/drawable/StateListDrawable;->addState([ILandroid/graphics/drawable/Drawable;)V

    return-object v0
.end method

.method private stylePrimary(Landroid/widget/Button;)V
    .registers 5

    .line 488
    const-string v0, "nexus_bg_primary"

    invoke-direct {p0, v0}, Lorg/vekendian/nexus/link/LinkDialog;->drawable(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-eqz v0, :cond_9

    goto :goto_d

    .line 489
    :cond_9
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkDialog;->primaryPill()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    :goto_d
    invoke-virtual {p1, v0}, Landroid/widget/Button;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 490
    const-string v0, "nexus_on_orange"

    const v1, -0xe5e5e4

    invoke-direct {p0, v0, v1}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/Button;->setTextColor(I)V

    const/16 v0, 0xe

    .line 491
    invoke-direct {p0, v0}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v1

    invoke-direct {p0, v0}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v0

    const/4 v2, 0x0

    invoke-virtual {p1, v1, v2, v0, v2}, Landroid/widget/Button;->setPadding(IIII)V

    return-void
.end method

.method private styleQuiet(Landroid/widget/Button;)V
    .registers 5

    .line 497
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkDialog;->quietPill()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/Button;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 498
    const-string v0, "nexus_text"

    const/4 v1, -0x1

    invoke-direct {p0, v0, v1}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/Button;->setTextColor(I)V

    const/16 v0, 0xe

    .line 499
    invoke-direct {p0, v0}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v1

    const/4 v2, 0x0

    invoke-direct {p0, v0}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v0

    invoke-virtual {p1, v1, v2, v0, v2}, Landroid/widget/Button;->setPadding(IIII)V

    return-void
.end method

.method private text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .registers 4

    .line 601
    const-string v0, "string"

    invoke-direct {p0, p1, v0}, Lorg/vekendian/nexus/link/LinkDialog;->resourceId(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_9

    goto :goto_10

    .line 606
    :cond_9
    :try_start_9
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1
    :try_end_f
    .catchall {:try_start_9 .. :try_end_f} :catchall_10

    return-object p1

    :catchall_10
    :goto_10
    return-object p2
.end method

.method private toast(Ljava/lang/String;)V
    .registers 4

    .line 580
    :try_start_0
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    const/4 v1, 0x2

    invoke-static {v0, p1, v1}, Lorg/vekendian/nexus/modules/NexusToast;->show(Landroid/content/Context;Ljava/lang/String;I)V
    :try_end_6
    .catchall {:try_start_0 .. :try_end_6} :catchall_6

    :catchall_6
    return-void
.end method

.method private toggle()V
    .registers 5

    .line 426
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    .line 427
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->running()Z

    move-result v1

    if-eqz v1, :cond_1e

    .line 429
    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkHost;->disable(Landroid/content/Context;)V

    .line 430
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkDialog;->refresh()V

    .line 431
    const-string v0, "nexus_str_link_off"

    const-string v1, "Link is off"

    invoke-direct {p0, v0, v1}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lorg/vekendian/nexus/link/LinkDialog;->flash(Ljava/lang/String;)V

    return-void

    .line 433
    :cond_1e
    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkHost;->enable(Landroid/content/Context;)Z

    .line 434
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkDialog;->refresh()V

    .line 435
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->problem()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_33

    .line 437
    const-string v0, "nexus_str_link_on"

    const-string v1, "Link is on"

    invoke-direct {p0, v0, v1}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_4f

    .line 439
    :cond_33
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "nexus_str_link_bind_failed"

    const-string v3, "Could not start"

    .line 438
    invoke-direct {p0, v2, v3}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ": "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 436
    :goto_4f
    invoke-direct {p0, v0}, Lorg/vekendian/nexus/link/LinkDialog;->flash(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method show()V
    .registers 5

    .line 72
    :try_start_0
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkDialog;->build()Landroid/widget/LinearLayout;

    move-result-object v0

    .line 73
    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    invoke-static {v1}, Lorg/vekendian/nexus/modules/NexusHost;->dialogBuilder(Landroid/content/Context;)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    const-string v2, "nexus_str_link_server"

    const-string v3, "Server"

    .line 74
    invoke-direct {p0, v2, v3}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    .line 75
    invoke-virtual {v1, v0}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const/4 v1, 0x1

    .line 76
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setCancelable(Z)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 77
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v0

    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->dialog:Landroid/app/AlertDialog;

    .line 78
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkDialog;->refresh()V

    .line 79
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->dialog:Landroid/app/AlertDialog;

    invoke-virtual {v0}, Landroid/app/AlertDialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    if-eqz v0, :cond_4e

    .line 81
    const-string v1, "nexus_bg_dialog"

    const-string v2, "drawable"

    invoke-direct {p0, v1, v2}, Lorg/vekendian/nexus/link/LinkDialog;->resourceId(Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    if-eqz v1, :cond_3d

    .line 83
    invoke-virtual {v0, v1}, Landroid/view/Window;->setBackgroundDrawableResource(I)V
    :try_end_3d
    .catchall {:try_start_0 .. :try_end_3d} :catchall_54

    .line 86
    :cond_3d
    :try_start_3d
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1a

    if-lt v1, v2, :cond_49

    const/16 v1, 0x7f6

    .line 87
    invoke-virtual {v0, v1}, Landroid/view/Window;->setType(I)V

    goto :goto_4e

    :cond_49
    const/16 v1, 0x7d2

    .line 89
    invoke-virtual {v0, v1}, Landroid/view/Window;->setType(I)V
    :try_end_4e
    .catchall {:try_start_3d .. :try_end_4e} :catchall_4e

    .line 96
    :catchall_4e
    :cond_4e
    :goto_4e
    :try_start_4e
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->dialog:Landroid/app/AlertDialog;

    invoke-virtual {v0}, Landroid/app/AlertDialog;->show()V
    :try_end_53
    .catchall {:try_start_4e .. :try_end_53} :catchall_54

    goto :goto_66

    :catchall_54
    move-exception v0

    .line 98
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Could not open the server dialog: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lorg/vekendian/nexus/link/LinkDialog;->toast(Ljava/lang/String;)V

    :goto_66
    return-void
.end method

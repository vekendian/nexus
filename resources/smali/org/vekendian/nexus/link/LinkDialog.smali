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

.field private fingerprintBlock:Landroid/widget/LinearLayout;

.field private fingerprintValue:Landroid/widget/TextView;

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

.field private wirelessAction:Landroid/widget/Button;

.field private wirelessValue:Landroid/widget/TextView;


# direct methods
.method constructor <init>(Landroid/content/Context;)V
    .registers 4

    .line 70
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 59
    new-instance v0, Landroid/os/Handler;

    .line 60
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->ui:Landroid/os/Handler;

    .line 61
    new-instance v0, Lorg/vekendian/nexus/link/LinkDialog$1;

    invoke-direct {v0, p0}, Lorg/vekendian/nexus/link/LinkDialog$1;-><init>(Lorg/vekendian/nexus/link/LinkDialog;)V

    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->hideFeedback:Ljava/lang/Runnable;

    .line 71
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

    .line 500
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    .line 501
    new-instance v1, Landroid/widget/Button;

    invoke-direct {v1, v0}, Landroid/widget/Button;-><init>(Landroid/content/Context;)V

    .line 502
    invoke-direct {p0, p1, p2}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    const/4 p1, 0x0

    .line 503
    invoke-virtual {v1, p1}, Landroid/widget/Button;->setAllCaps(Z)V

    .line 508
    invoke-direct {p0, v1}, Lorg/vekendian/nexus/link/LinkDialog;->styleQuiet(Landroid/widget/Button;)V

    const/high16 p2, 0x41400000    # 12.0f

    .line 509
    invoke-virtual {v1, p2}, Landroid/widget/Button;->setTextSize(F)V

    .line 510
    invoke-virtual {v1, p1}, Landroid/widget/Button;->setMinWidth(I)V

    .line 511
    invoke-virtual {v1, p1}, Landroid/widget/Button;->setMinimumWidth(I)V

    const/16 p1, 0x30

    .line 512
    invoke-direct {p0, p1}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result p1

    invoke-virtual {v1, p1}, Landroid/widget/Button;->setMinimumHeight(I)V

    const/16 p1, 0xc

    .line 513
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

    .line 514
    new-instance p1, Lorg/vekendian/nexus/link/LinkDialog$12;

    invoke-direct {p1, p0, p3}, Lorg/vekendian/nexus/link/LinkDialog$12;-><init>(Lorg/vekendian/nexus/link/LinkDialog;Ljava/lang/Runnable;)V

    invoke-virtual {v1, p1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-object v1
.end method

.method private addFingerprint(Landroid/widget/LinearLayout;)Landroid/widget/TextView;
    .registers 9

    .line 379
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    .line 381
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v2, 0x1

    .line 382
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v3, 0xa

    .line 383
    invoke-direct {p0, v3}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v3

    const/4 v4, 0x0

    invoke-virtual {v1, v4, v3, v4, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 385
    new-instance v3, Landroid/widget/TextView;

    invoke-direct {v3, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    const-string v5, "nexus_str_link_fingerprint"

    const-string v6, "Certificate fingerprint"

    .line 386
    invoke-direct {p0, v5, v6}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 v5, 0x41500000    # 13.0f

    .line 387
    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setTextSize(F)V

    const-string v5, "nexus_text2"

    const v6, -0x575750

    .line 388
    invoke-direct {p0, v5, v6}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v5

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setTextColor(I)V

    .line 389
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 391
    new-instance v3, Landroid/widget/LinearLayout;

    invoke-direct {v3, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 392
    invoke-virtual {v3, v4}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v5, 0x10

    .line 393
    invoke-virtual {v3, v5}, Landroid/widget/LinearLayout;->setGravity(I)V

    const/4 v5, 0x2

    .line 394
    invoke-direct {p0, v5}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v5

    invoke-virtual {v3, v4, v5, v4, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 396
    new-instance v5, Landroid/widget/TextView;

    invoke-direct {v5, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    const/high16 v0, 0x41300000    # 11.0f

    .line 397
    invoke-virtual {v5, v0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 398
    sget-object v0, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {v5, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    const-string v0, "nexus_text"

    const v6, -0x171714

    .line 399
    invoke-direct {p0, v0, v6}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v0

    invoke-virtual {v5, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 400
    invoke-virtual {v5, v2}, Landroid/widget/TextView;->setTextIsSelectable(Z)V

    .line 401
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x2

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-direct {v0, v4, v2, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v3, v5, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 404
    new-instance v0, Lorg/vekendian/nexus/link/LinkDialog$9;

    invoke-direct {v0, p0, v5}, Lorg/vekendian/nexus/link/LinkDialog$9;-><init>(Lorg/vekendian/nexus/link/LinkDialog;Landroid/widget/TextView;)V

    const-string v2, "nexus_str_link_copy"

    const-string v4, "Copy"

    invoke-direct {p0, v2, v4, v0}, Lorg/vekendian/nexus/link/LinkDialog;->actionButton(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)Landroid/widget/Button;

    move-result-object v0

    invoke-virtual {v3, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 409
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 410
    invoke-virtual {p1, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 411
    iput-object v1, p0, Lorg/vekendian/nexus/link/LinkDialog;->fingerprintBlock:Landroid/widget/LinearLayout;

    return-object v5
.end method

.method private addPrompt(Landroid/widget/LinearLayout;)Landroid/widget/TextView;
    .registers 9

    .line 420
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    .line 422
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v2, 0x1

    .line 423
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v3, 0xc

    .line 424
    invoke-direct {p0, v3}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v3

    const/4 v4, 0x0

    invoke-virtual {v1, v4, v3, v4, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 426
    new-instance v3, Landroid/widget/TextView;

    invoke-direct {v3, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    const-string v5, "nexus_str_link_prompt"

    const-string v6, "Agent prompt"

    .line 427
    invoke-direct {p0, v5, v6}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 v5, 0x41500000    # 13.0f

    .line 428
    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setTextSize(F)V

    const-string v5, "nexus_text2"

    const v6, -0x575750

    .line 429
    invoke-direct {p0, v5, v6}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v5

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setTextColor(I)V

    .line 430
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 432
    new-instance v3, Landroid/widget/LinearLayout;

    invoke-direct {v3, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 433
    invoke-virtual {v3, v4}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v5, 0x10

    .line 434
    invoke-virtual {v3, v5}, Landroid/widget/LinearLayout;->setGravity(I)V

    const/4 v5, 0x2

    .line 435
    invoke-direct {p0, v5}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v5

    invoke-virtual {v3, v4, v5, v4, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 437
    new-instance v5, Landroid/widget/TextView;

    invoke-direct {v5, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    const/high16 v0, 0x41300000    # 11.0f

    .line 438
    invoke-virtual {v5, v0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 439
    sget-object v0, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {v5, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    const-string v0, "nexus_text"

    const v6, -0x171714

    .line 440
    invoke-direct {p0, v0, v6}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v0

    invoke-virtual {v5, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 441
    invoke-virtual {v5, v2}, Landroid/widget/TextView;->setTextIsSelectable(Z)V

    .line 442
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x2

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-direct {v0, v4, v2, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v3, v5, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 445
    new-instance v0, Lorg/vekendian/nexus/link/LinkDialog$10;

    invoke-direct {v0, p0, v5}, Lorg/vekendian/nexus/link/LinkDialog$10;-><init>(Lorg/vekendian/nexus/link/LinkDialog;Landroid/widget/TextView;)V

    const-string v2, "nexus_str_link_copy"

    const-string v4, "Copy"

    invoke-direct {p0, v2, v4, v0}, Lorg/vekendian/nexus/link/LinkDialog;->actionButton(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)Landroid/widget/Button;

    move-result-object v0

    invoke-virtual {v3, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 451
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 452
    invoke-virtual {p1, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 453
    iput-object v1, p0, Lorg/vekendian/nexus/link/LinkDialog;->promptBlock:Landroid/widget/LinearLayout;

    return-object v5
.end method

.method private addRow(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)Landroid/widget/TextView;
    .registers 13

    .line 241
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    .line 242
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v2, 0x0

    .line 243
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v3, 0x10

    .line 244
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->setGravity(I)V

    const/4 v3, 0x6

    .line 245
    invoke-direct {p0, v3}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v3

    invoke-virtual {v1, v2, v3, v2, v2}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 247
    new-instance v3, Landroid/widget/TextView;

    invoke-direct {v3, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 248
    invoke-direct {p0, p2, p3}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v3, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 p2, 0x41500000    # 13.0f

    .line 249
    invoke-virtual {v3, p2}, Landroid/widget/TextView;->setTextSize(F)V

    const-string p3, "nexus_text2"

    const v4, -0x575750

    .line 250
    invoke-direct {p0, p3, v4}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result p3

    invoke-virtual {v3, p3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 251
    new-instance p3, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v4, 0x4e

    invoke-direct {p0, v4}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v4

    const/4 v5, -0x2

    invoke-direct {p3, v4, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v1, v3, p3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 254
    new-instance p3, Landroid/widget/TextView;

    invoke-direct {p3, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 255
    invoke-virtual {p3, p2}, Landroid/widget/TextView;->setTextSize(F)V

    .line 256
    sget-object p2, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {p3, p2}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    const-string p2, "nexus_text"

    const v0, -0x171714

    .line 257
    invoke-direct {p0, p2, v0}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result p2

    invoke-virtual {p3, p2}, Landroid/widget/TextView;->setTextColor(I)V

    const/4 p2, 0x1

    .line 258
    invoke-virtual {p3, p2}, Landroid/widget/TextView;->setTextIsSelectable(Z)V

    .line 259
    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-direct {p2, v2, v5, v0}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v1, p3, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    if-eqz p6, :cond_74

    .line 263
    invoke-direct {p0, p4, p5, p6}, Lorg/vekendian/nexus/link/LinkDialog;->actionButton(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)Landroid/widget/Button;

    move-result-object p2

    invoke-virtual {v1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 266
    :cond_74
    invoke-virtual {p1, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    return-object p3
.end method

.method private addToken(Landroid/widget/LinearLayout;)Landroid/widget/TextView;
    .registers 10

    .line 278
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    .line 280
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v2, 0x1

    .line 281
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v3, 0xa

    .line 282
    invoke-direct {p0, v3}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v3

    const/4 v4, 0x0

    invoke-virtual {v1, v4, v3, v4, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 284
    new-instance v3, Landroid/widget/TextView;

    invoke-direct {v3, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    const-string v5, "nexus_str_link_token"

    const-string v6, "Token"

    .line 285
    invoke-direct {p0, v5, v6}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 v5, 0x41500000    # 13.0f

    .line 286
    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setTextSize(F)V

    const-string v6, "nexus_text2"

    const v7, -0x575750

    .line 287
    invoke-direct {p0, v6, v7}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v6

    invoke-virtual {v3, v6}, Landroid/widget/TextView;->setTextColor(I)V

    .line 288
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 290
    new-instance v3, Landroid/widget/LinearLayout;

    invoke-direct {v3, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 291
    invoke-virtual {v3, v4}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v6, 0x10

    .line 292
    invoke-virtual {v3, v6}, Landroid/widget/LinearLayout;->setGravity(I)V

    const/4 v6, 0x2

    .line 293
    invoke-direct {p0, v6}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v6

    invoke-virtual {v3, v4, v6, v4, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 295
    new-instance v6, Landroid/widget/TextView;

    invoke-direct {v6, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 296
    invoke-virtual {v6, v5}, Landroid/widget/TextView;->setTextSize(F)V

    .line 297
    sget-object v0, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {v6, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    const-string v0, "nexus_text"

    const v5, -0x171714

    .line 298
    invoke-direct {p0, v0, v5}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v0

    invoke-virtual {v6, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 299
    invoke-virtual {v6, v2}, Landroid/widget/TextView;->setTextIsSelectable(Z)V

    .line 300
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x2

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-direct {v0, v4, v2, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v3, v6, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 303
    new-instance v0, Lorg/vekendian/nexus/link/LinkDialog$6;

    invoke-direct {v0, p0, v6}, Lorg/vekendian/nexus/link/LinkDialog$6;-><init>(Lorg/vekendian/nexus/link/LinkDialog;Landroid/widget/TextView;)V

    const-string v2, "nexus_str_link_copy"

    const-string v4, "Copy"

    invoke-direct {p0, v2, v4, v0}, Lorg/vekendian/nexus/link/LinkDialog;->actionButton(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)Landroid/widget/Button;

    move-result-object v0

    invoke-virtual {v3, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 308
    new-instance v0, Lorg/vekendian/nexus/link/LinkDialog$7;

    invoke-direct {v0, p0}, Lorg/vekendian/nexus/link/LinkDialog$7;-><init>(Lorg/vekendian/nexus/link/LinkDialog;)V

    const-string v2, "nexus_str_link_rotate_token"

    const-string v4, "Rotate token"

    invoke-direct {p0, v2, v4, v0}, Lorg/vekendian/nexus/link/LinkDialog;->actionButton(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)Landroid/widget/Button;

    move-result-object v0

    invoke-virtual {v3, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 316
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 317
    invoke-virtual {p1, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    return-object v6
.end method

.method private addUsagePrompt(Landroid/widget/LinearLayout;)Landroid/widget/TextView;
    .registers 9

    .line 462
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    .line 464
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v2, 0x1

    .line 465
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v3, 0xc

    .line 466
    invoke-direct {p0, v3}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v3

    const/4 v4, 0x0

    invoke-virtual {v1, v4, v3, v4, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 468
    new-instance v3, Landroid/widget/TextView;

    invoke-direct {v3, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    const-string v5, "nexus_str_link_usage_prompt"

    const-string v6, "Usage prompt"

    .line 469
    invoke-direct {p0, v5, v6}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 v5, 0x41500000    # 13.0f

    .line 470
    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setTextSize(F)V

    const-string v5, "nexus_text2"

    const v6, -0x575750

    .line 471
    invoke-direct {p0, v5, v6}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v5

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setTextColor(I)V

    .line 472
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 474
    new-instance v3, Landroid/widget/LinearLayout;

    invoke-direct {v3, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 475
    invoke-virtual {v3, v4}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v5, 0x10

    .line 476
    invoke-virtual {v3, v5}, Landroid/widget/LinearLayout;->setGravity(I)V

    const/4 v5, 0x2

    .line 477
    invoke-direct {p0, v5}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v5

    invoke-virtual {v3, v4, v5, v4, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 479
    new-instance v5, Landroid/widget/TextView;

    invoke-direct {v5, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    const/high16 v0, 0x41300000    # 11.0f

    .line 480
    invoke-virtual {v5, v0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 481
    sget-object v0, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {v5, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    const-string v0, "nexus_text"

    const v6, -0x171714

    .line 482
    invoke-direct {p0, v0, v6}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v0

    invoke-virtual {v5, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 483
    invoke-virtual {v5, v2}, Landroid/widget/TextView;->setTextIsSelectable(Z)V

    .line 484
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x2

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-direct {v0, v4, v2, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v3, v5, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 487
    new-instance v0, Lorg/vekendian/nexus/link/LinkDialog$11;

    invoke-direct {v0, p0, v5}, Lorg/vekendian/nexus/link/LinkDialog$11;-><init>(Lorg/vekendian/nexus/link/LinkDialog;Landroid/widget/TextView;)V

    const-string v2, "nexus_str_link_copy"

    const-string v4, "Copy"

    invoke-direct {p0, v2, v4, v0}, Lorg/vekendian/nexus/link/LinkDialog;->actionButton(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)Landroid/widget/Button;

    move-result-object v0

    invoke-virtual {v3, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 493
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 494
    invoke-virtual {p1, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 495
    iput-object v1, p0, Lorg/vekendian/nexus/link/LinkDialog;->usageBlock:Landroid/widget/LinearLayout;

    return-object v5
.end method

.method private addWireless(Landroid/widget/LinearLayout;)Landroid/widget/TextView;
    .registers 11

    .line 329
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    .line 331
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v2, 0x1

    .line 332
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v2, 0xa

    .line 333
    invoke-direct {p0, v2}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v2

    const/4 v3, 0x0

    invoke-virtual {v1, v3, v2, v3, v3}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 335
    new-instance v2, Landroid/widget/TextView;

    invoke-direct {v2, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    const-string v4, "nexus_str_link_wireless"

    const-string v5, "Wireless (Wi-Fi)"

    .line 336
    invoke-direct {p0, v4, v5}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 v6, 0x41500000    # 13.0f

    .line 337
    invoke-virtual {v2, v6}, Landroid/widget/TextView;->setTextSize(F)V

    const-string v7, "nexus_text2"

    const v8, -0x575750

    .line 338
    invoke-direct {p0, v7, v8}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v7

    invoke-virtual {v2, v7}, Landroid/widget/TextView;->setTextColor(I)V

    .line 339
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 341
    new-instance v2, Landroid/widget/LinearLayout;

    invoke-direct {v2, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 342
    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v7, 0x10

    .line 343
    invoke-virtual {v2, v7}, Landroid/widget/LinearLayout;->setGravity(I)V

    const/4 v7, 0x2

    .line 344
    invoke-direct {p0, v7}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v7

    invoke-virtual {v2, v3, v7, v3, v3}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 346
    new-instance v7, Landroid/widget/TextView;

    invoke-direct {v7, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 347
    invoke-virtual {v7, v6}, Landroid/widget/TextView;->setTextSize(F)V

    const-string v0, "nexus_text"

    const v6, -0x171714

    .line 348
    invoke-direct {p0, v0, v6}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v0

    invoke-virtual {v7, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 349
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v6, -0x2

    const/high16 v8, 0x3f800000    # 1.0f

    invoke-direct {v0, v3, v6, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v2, v7, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 352
    new-instance v0, Lorg/vekendian/nexus/link/LinkDialog$8;

    invoke-direct {v0, p0}, Lorg/vekendian/nexus/link/LinkDialog$8;-><init>(Lorg/vekendian/nexus/link/LinkDialog;)V

    invoke-direct {p0, v4, v5, v0}, Lorg/vekendian/nexus/link/LinkDialog;->actionButton(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)Landroid/widget/Button;

    move-result-object v0

    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->wirelessAction:Landroid/widget/Button;

    .line 367
    invoke-virtual {v2, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 368
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 369
    invoke-virtual {p1, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    return-object v7
.end method

.method private build()Landroid/widget/LinearLayout;
    .registers 21

    move-object/from16 v7, p0

    .line 109
    iget-object v8, v7, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    .line 110
    new-instance v9, Landroid/widget/LinearLayout;

    invoke-direct {v9, v8}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v10, 0x1

    .line 111
    invoke-virtual {v9, v10}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v0, 0x14

    .line 112
    invoke-direct {v7, v0}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v11

    const/16 v12, 0x8

    .line 113
    invoke-direct {v7, v12}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v0

    const/4 v13, 0x4

    invoke-direct {v7, v13}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v1

    invoke-virtual {v9, v11, v0, v11, v1}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 115
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, v8}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v14, 0x0

    .line 116
    invoke-virtual {v0, v14}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v1, 0x10

    .line 117
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 119
    new-instance v1, Landroid/widget/TextView;

    invoke-direct {v1, v8}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    iput-object v1, v7, Lorg/vekendian/nexus/link/LinkDialog;->dot:Landroid/widget/TextView;

    const-string v2, "\u25cf"

    .line 120
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 121
    iget-object v1, v7, Lorg/vekendian/nexus/link/LinkDialog;->dot:Landroid/widget/TextView;

    const/high16 v2, 0x41800000    # 16.0f

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextSize(F)V

    .line 122
    iget-object v1, v7, Lorg/vekendian/nexus/link/LinkDialog;->dot:Landroid/widget/TextView;

    invoke-virtual {v1, v13}, Landroid/widget/TextView;->setImportantForAccessibility(I)V

    .line 123
    iget-object v1, v7, Lorg/vekendian/nexus/link/LinkDialog;->dot:Landroid/widget/TextView;

    invoke-direct {v7, v12}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v2

    invoke-virtual {v1, v14, v14, v2, v14}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 124
    iget-object v1, v7, Lorg/vekendian/nexus/link/LinkDialog;->dot:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 126
    new-instance v1, Landroid/widget/TextView;

    invoke-direct {v1, v8}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    iput-object v1, v7, Lorg/vekendian/nexus/link/LinkDialog;->status:Landroid/widget/TextView;

    const/high16 v2, 0x41700000    # 15.0f

    .line 127
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextSize(F)V

    .line 128
    iget-object v1, v7, Lorg/vekendian/nexus/link/LinkDialog;->status:Landroid/widget/TextView;

    const-string v2, "nexus_text"

    const v3, -0x171714

    invoke-direct {v7, v2, v3}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 129
    iget-object v1, v7, Lorg/vekendian/nexus/link/LinkDialog;->status:Landroid/widget/TextView;

    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v15, -0x2

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-direct {v2, v14, v15, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 131
    invoke-virtual {v9, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 133
    new-instance v0, Landroid/widget/Button;

    invoke-direct {v0, v8}, Landroid/widget/Button;-><init>(Landroid/content/Context;)V

    iput-object v0, v7, Lorg/vekendian/nexus/link/LinkDialog;->action:Landroid/widget/Button;

    .line 134
    invoke-virtual {v0, v14}, Landroid/widget/Button;->setAllCaps(Z)V

    .line 135
    iget-object v0, v7, Lorg/vekendian/nexus/link/LinkDialog;->action:Landroid/widget/Button;

    const/16 v1, 0x11

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setGravity(I)V

    .line 136
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v5, -0x1

    invoke-direct {v0, v5, v15}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/16 v4, 0xc

    .line 138
    invoke-direct {v7, v4}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v1

    iput v1, v0, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 139
    invoke-direct {v7, v13}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v1

    iput v1, v0, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 140
    iget-object v1, v7, Lorg/vekendian/nexus/link/LinkDialog;->action:Landroid/widget/Button;

    invoke-virtual {v9, v1, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 141
    iget-object v0, v7, Lorg/vekendian/nexus/link/LinkDialog;->action:Landroid/widget/Button;

    new-instance v1, Lorg/vekendian/nexus/link/LinkDialog$2;

    invoke-direct {v1, v7}, Lorg/vekendian/nexus/link/LinkDialog$2;-><init>(Lorg/vekendian/nexus/link/LinkDialog;)V

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 147
    new-instance v3, Lorg/vekendian/nexus/link/LinkDialog$3;

    invoke-direct {v3, v7}, Lorg/vekendian/nexus/link/LinkDialog$3;-><init>(Lorg/vekendian/nexus/link/LinkDialog;)V

    const-string v2, "nexus_str_link_address"

    const-string v16, "Address"

    const-string v17, "nexus_str_link_copy"

    const-string v18, "Copy"

    move-object/from16 v0, p0

    move-object v1, v9

    move-object/from16 v19, v3

    move-object/from16 v3, v16

    const/16 v13, 0xc

    move-object/from16 v4, v17

    const/4 v14, -0x1

    move-object/from16 v5, v18

    move-object/from16 v6, v19

    invoke-direct/range {v0 .. v6}, Lorg/vekendian/nexus/link/LinkDialog;->addRow(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)Landroid/widget/TextView;

    move-result-object v0

    iput-object v0, v7, Lorg/vekendian/nexus/link/LinkDialog;->addressValue:Landroid/widget/TextView;

    .line 154
    new-instance v6, Lorg/vekendian/nexus/link/LinkDialog$4;

    invoke-direct {v6, v7}, Lorg/vekendian/nexus/link/LinkDialog$4;-><init>(Lorg/vekendian/nexus/link/LinkDialog;)V

    const-string v2, "nexus_str_link_port"

    const-string v3, "Port"

    const-string v4, "nexus_str_link_port_new"

    const-string v5, "New port"

    move-object/from16 v0, p0

    invoke-direct/range {v0 .. v6}, Lorg/vekendian/nexus/link/LinkDialog;->addRow(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)Landroid/widget/TextView;

    move-result-object v0

    iput-object v0, v7, Lorg/vekendian/nexus/link/LinkDialog;->portValue:Landroid/widget/TextView;

    .line 171
    invoke-direct {v7, v9}, Lorg/vekendian/nexus/link/LinkDialog;->addToken(Landroid/widget/LinearLayout;)Landroid/widget/TextView;

    move-result-object v0

    iput-object v0, v7, Lorg/vekendian/nexus/link/LinkDialog;->tokenValue:Landroid/widget/TextView;

    .line 172
    invoke-direct {v7, v9}, Lorg/vekendian/nexus/link/LinkDialog;->addWireless(Landroid/widget/LinearLayout;)Landroid/widget/TextView;

    move-result-object v0

    iput-object v0, v7, Lorg/vekendian/nexus/link/LinkDialog;->wirelessValue:Landroid/widget/TextView;

    .line 173
    invoke-direct {v7, v9}, Lorg/vekendian/nexus/link/LinkDialog;->addFingerprint(Landroid/widget/LinearLayout;)Landroid/widget/TextView;

    move-result-object v0

    iput-object v0, v7, Lorg/vekendian/nexus/link/LinkDialog;->fingerprintValue:Landroid/widget/TextView;

    .line 175
    invoke-direct {v7, v9}, Lorg/vekendian/nexus/link/LinkDialog;->addPrompt(Landroid/widget/LinearLayout;)Landroid/widget/TextView;

    move-result-object v0

    iput-object v0, v7, Lorg/vekendian/nexus/link/LinkDialog;->promptValue:Landroid/widget/TextView;

    .line 176
    invoke-direct {v7, v9}, Lorg/vekendian/nexus/link/LinkDialog;->addUsagePrompt(Landroid/widget/LinearLayout;)Landroid/widget/TextView;

    move-result-object v0

    iput-object v0, v7, Lorg/vekendian/nexus/link/LinkDialog;->usageValue:Landroid/widget/TextView;

    .line 181
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, v8}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    iput-object v0, v7, Lorg/vekendian/nexus/link/LinkDialog;->feedback:Landroid/widget/TextView;

    const/high16 v1, 0x41400000    # 12.0f

    .line 182
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 183
    iget-object v0, v7, Lorg/vekendian/nexus/link/LinkDialog;->feedback:Landroid/widget/TextView;

    invoke-static {v8}, Lorg/vekendian/nexus/modules/NexusHost;->accentColor(Landroid/content/Context;)I

    move-result v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 184
    iget-object v0, v7, Lorg/vekendian/nexus/link/LinkDialog;->feedback:Landroid/widget/TextView;

    invoke-virtual {v0, v12}, Landroid/widget/TextView;->setVisibility(I)V

    .line 185
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v0, v14, v15}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/16 v2, 0xa

    .line 187
    invoke-direct {v7, v2}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v2

    iput v2, v0, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 188
    iget-object v2, v7, Lorg/vekendian/nexus/link/LinkDialog;->feedback:Landroid/widget/TextView;

    invoke-virtual {v9, v2, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 190
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, v8}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    iput-object v0, v7, Lorg/vekendian/nexus/link/LinkDialog;->hint:Landroid/widget/TextView;

    .line 191
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 192
    iget-object v0, v7, Lorg/vekendian/nexus/link/LinkDialog;->hint:Landroid/widget/TextView;

    const-string v1, "nexus_text2"

    const v2, -0x575750

    invoke-direct {v7, v1, v2}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 193
    iget-object v0, v7, Lorg/vekendian/nexus/link/LinkDialog;->hint:Landroid/widget/TextView;

    const-string v1, "nexus_str_link_hint"

    const-string v2, "Loopback only. Scripts run with full GameGuardian access."

    invoke-direct {v7, v1, v2}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 195
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v0, v14, v15}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 197
    invoke-direct {v7, v13}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v1

    iput v1, v0, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 198
    iget-object v1, v7, Lorg/vekendian/nexus/link/LinkDialog;->hint:Landroid/widget/TextView;

    invoke-virtual {v9, v1, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 203
    new-instance v0, Landroid/widget/ScrollView;

    invoke-direct {v0, v8}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 204
    invoke-virtual {v0, v9}, Landroid/widget/ScrollView;->addView(Landroid/view/View;)V

    .line 205
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v8}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 206
    invoke-virtual {v1, v10}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 207
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v3, 0x3f800000    # 1.0f

    const/4 v4, 0x0

    invoke-direct {v2, v14, v4, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v1, v0, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 211
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, v8}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 212
    invoke-virtual {v0, v4}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const v2, 0x800005

    .line 213
    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 214
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v2, v14, v15}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 216
    invoke-direct {v7, v12}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v3

    iput v3, v2, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 217
    iput v11, v2, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 218
    iput v11, v2, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    const/4 v3, 0x4

    .line 219
    invoke-direct {v7, v3}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v3

    iput v3, v2, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 220
    invoke-virtual {v1, v0, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 222
    new-instance v2, Landroid/widget/Button;

    invoke-direct {v2, v8}, Landroid/widget/Button;-><init>(Landroid/content/Context;)V

    const-string v3, "nexus_str_perm_close"

    const-string v4, "Close"

    .line 223
    invoke-direct {v7, v3, v4}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    const/4 v3, 0x0

    .line 224
    invoke-virtual {v2, v3}, Landroid/widget/Button;->setAllCaps(Z)V

    .line 225
    invoke-direct {v7, v2}, Lorg/vekendian/nexus/link/LinkDialog;->styleQuiet(Landroid/widget/Button;)V

    const/16 v3, 0x30

    .line 226
    invoke-direct {v7, v3}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v3

    invoke-virtual {v2, v3}, Landroid/widget/Button;->setMinimumHeight(I)V

    .line 227
    new-instance v3, Lorg/vekendian/nexus/link/LinkDialog$5;

    invoke-direct {v3, v7}, Lorg/vekendian/nexus/link/LinkDialog$5;-><init>(Lorg/vekendian/nexus/link/LinkDialog;)V

    invoke-virtual {v2, v3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 234
    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    return-object v1
.end method

.method private colorValue(Ljava/lang/String;I)I
    .registers 4

    const-string v0, "color"

    .line 743
    invoke-direct {p0, p1, v0}, Lorg/vekendian/nexus/link/LinkDialog;->resourceId(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_9

    return p2

    .line 748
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
    return p2
.end method

.method private copy(Ljava/lang/String;)V
    .registers 4

    const-string v0, "nexus_str_link_copied"

    const-string v1, "Token copied"

    .line 674
    invoke-direct {p0, p1, v0, v1}, Lorg/vekendian/nexus/link/LinkDialog;->copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .registers 6

    if-eqz p1, :cond_41

    .line 678
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-eqz v0, :cond_41

    const-string v0, "-"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_11

    goto :goto_41

    .line 682
    :cond_11
    :try_start_11
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    const-string v1, "clipboard"

    .line 683
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/ClipboardManager;

    const-string v1, "Nexus Link"

    .line 684
    invoke-static {v1, p1}, Landroid/content/ClipData;->newPlainText(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/ClipData;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/content/ClipboardManager;->setPrimaryClip(Landroid/content/ClipData;)V

    .line 685
    invoke-direct {p0, p2, p3}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lorg/vekendian/nexus/link/LinkDialog;->flash(Ljava/lang/String;)V
    :try_end_2b
    .catchall {:try_start_11 .. :try_end_2b} :catchall_2c

    goto :goto_41

    :catchall_2c
    move-exception p1

    .line 688
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "Could not copy: "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lorg/vekendian/nexus/link/LinkDialog;->flash(Ljava/lang/String;)V

    :cond_41
    :goto_41
    return-void
.end method

.method private dp(I)I
    .registers 3

    int-to-float p1, p1

    .line 717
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

    const-string v0, "drawable"

    .line 755
    invoke-direct {p0, p1, v0}, Lorg/vekendian/nexus/link/LinkDialog;->resourceId(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    const/4 v0, 0x0

    if-nez p1, :cond_a

    return-object v0

    .line 760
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

    .line 694
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->feedback:Landroid/widget/TextView;

    if-nez v0, :cond_5

    return-void

    .line 697
    :cond_5
    invoke-virtual {v0}, Landroid/widget/TextView;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 698
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->feedback:Landroid/widget/TextView;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setAlpha(F)V

    .line 699
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->feedback:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 700
    iget-object p1, p0, Lorg/vekendian/nexus/link/LinkDialog;->feedback:Landroid/widget/TextView;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setVisibility(I)V

    .line 701
    iget-object p1, p0, Lorg/vekendian/nexus/link/LinkDialog;->ui:Landroid/os/Handler;

    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->hideFeedback:Ljava/lang/Runnable;

    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 702
    iget-object p1, p0, Lorg/vekendian/nexus/link/LinkDialog;->ui:Landroid/os/Handler;

    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->hideFeedback:Ljava/lang/Runnable;

    const-wide/16 v1, 0xa28

    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method private static lighten(I)I
    .registers 6

    .line 662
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

    .line 663
    invoke-static {p0}, Landroid/graphics/Color;->green(I)I

    move-result v3

    int-to-float v3, v3

    mul-float v3, v3, v1

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result v3

    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    move-result v3

    .line 664
    invoke-static {p0}, Landroid/graphics/Color;->blue(I)I

    move-result v4

    int-to-float v4, v4

    mul-float v4, v4, v1

    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    move-result v1

    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    move-result v1

    .line 666
    invoke-static {p0}, Landroid/graphics/Color;->alpha(I)I

    move-result p0

    .line 665
    invoke-static {p0, v0, v3, v1}, Landroid/graphics/Color;->argb(IIII)I

    move-result p0

    return p0
.end method

.method private primaryPill(I)Landroid/graphics/drawable/Drawable;
    .registers 4

    .line 658
    invoke-static {p1}, Lorg/vekendian/nexus/link/LinkDialog;->lighten(I)I

    move-result v0

    const/4 v1, 0x0

    invoke-direct {p0, p1, v1, v0}, Lorg/vekendian/nexus/link/LinkDialog;->stateful(III)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    return-object p1
.end method

.method private quietPill()Landroid/graphics/drawable/Drawable;
    .registers 4

    const/4 v0, 0x0

    const v1, 0x4dffffff    # 5.3687088E8f

    const v2, 0x1fffffff

    .line 670
    invoke-direct {p0, v0, v1, v2}, Lorg/vekendian/nexus/link/LinkDialog;->stateful(III)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    return-object v0
.end method

.method private refresh()V
    .registers 20

    move-object/from16 v0, p0

    .line 543
    iget-object v1, v0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    .line 544
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->running()Z

    move-result v2

    .line 545
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->address()Ljava/lang/String;

    move-result-object v3

    .line 546
    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkHost;->wireless(Landroid/content/Context;)Z

    move-result v4

    if-nez v2, :cond_1c

    if-eqz v4, :cond_1c

    .line 548
    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkHost;->displayAddress(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v3

    .line 550
    :cond_1c
    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkHost;->fingerprint(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v5

    .line 551
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->port()I

    move-result v6

    .line 552
    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkHost;->token(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v7

    .line 553
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->problem()Ljava/lang/String;

    move-result-object v8

    const-string v9, "Turn off"

    const-string v10, "nexus_str_link_turn_off"

    const-string v11, ":"

    const-string v12, "Turn on"

    const-string v13, "nexus_str_link_turn_on"

    if-eqz v2, :cond_83

    .line 556
    iget-object v8, v0, Lorg/vekendian/nexus/link/LinkDialog;->dot:Landroid/widget/TextView;

    const v15, -0xb52180

    const-string v14, "nexus_ok"

    invoke-direct {v0, v14, v15}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v14

    invoke-virtual {v8, v14}, Landroid/widget/TextView;->setTextColor(I)V

    .line 557
    iget-object v8, v0, Lorg/vekendian/nexus/link/LinkDialog;->status:Landroid/widget/TextView;

    const-string v14, "nexus_str_link_listening"

    const-string v15, "Listening on %1$s"

    invoke-direct {v0, v14, v15}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    const/4 v15, 0x1

    new-array v15, v15, [Ljava/lang/Object;

    move-object/from16 v17, v5

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const/16 v16, 0x0

    aput-object v5, v15, v16

    invoke-static {v14, v15}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v8, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 559
    iget-object v5, v0, Lorg/vekendian/nexus/link/LinkDialog;->action:Landroid/widget/Button;

    invoke-direct {v0, v10, v9}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v5, v8}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 560
    iget-object v5, v0, Lorg/vekendian/nexus/link/LinkDialog;->action:Landroid/widget/Button;

    invoke-direct {v0, v5}, Lorg/vekendian/nexus/link/LinkDialog;->styleQuiet(Landroid/widget/Button;)V

    move/from16 v18, v6

    goto :goto_f4

    :cond_83
    move-object/from16 v17, v5

    const/16 v16, 0x0

    if-eqz v8, :cond_c9

    .line 562
    iget-object v5, v0, Lorg/vekendian/nexus/link/LinkDialog;->dot:Landroid/widget/TextView;

    const v14, -0xa3a4

    const-string v15, "nexus_bad"

    invoke-direct {v0, v15, v14}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v14

    invoke-virtual {v5, v14}, Landroid/widget/TextView;->setTextColor(I)V

    .line 563
    iget-object v5, v0, Lorg/vekendian/nexus/link/LinkDialog;->status:Landroid/widget/TextView;

    new-instance v14, Ljava/lang/StringBuilder;

    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    const-string v15, "nexus_str_link_bind_failed"

    move/from16 v18, v6

    const-string v6, "Could not start"

    invoke-direct {v0, v15, v6}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v14, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, ": "

    invoke-virtual {v14, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 565
    iget-object v5, v0, Lorg/vekendian/nexus/link/LinkDialog;->action:Landroid/widget/Button;

    invoke-direct {v0, v13, v12}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 566
    iget-object v5, v0, Lorg/vekendian/nexus/link/LinkDialog;->action:Landroid/widget/Button;

    invoke-direct {v0, v5}, Lorg/vekendian/nexus/link/LinkDialog;->stylePrimary(Landroid/widget/Button;)V

    goto :goto_f4

    :cond_c9
    move/from16 v18, v6

    .line 568
    iget-object v5, v0, Lorg/vekendian/nexus/link/LinkDialog;->dot:Landroid/widget/TextView;

    const v6, -0x575750

    const-string v8, "nexus_text2"

    invoke-direct {v0, v8, v6}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v6

    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setTextColor(I)V

    .line 569
    iget-object v5, v0, Lorg/vekendian/nexus/link/LinkDialog;->status:Landroid/widget/TextView;

    const-string v6, "nexus_str_link_not_listening"

    const-string v8, "Not listening"

    invoke-direct {v0, v6, v8}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 570
    iget-object v5, v0, Lorg/vekendian/nexus/link/LinkDialog;->action:Landroid/widget/Button;

    invoke-direct {v0, v13, v12}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 571
    iget-object v5, v0, Lorg/vekendian/nexus/link/LinkDialog;->action:Landroid/widget/Button;

    invoke-direct {v0, v5}, Lorg/vekendian/nexus/link/LinkDialog;->stylePrimary(Landroid/widget/Button;)V

    :goto_f4
    if-eqz v2, :cond_f9

    move/from16 v6, v18

    goto :goto_fd

    .line 578
    :cond_f9
    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkHost;->rememberedPort(Landroid/content/Context;)I

    move-result v6

    .line 579
    :goto_fd
    iget-object v1, v0, Lorg/vekendian/nexus/link/LinkDialog;->addressValue:Landroid/widget/TextView;

    const-string v2, "-"

    if-lez v6, :cond_116

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    goto :goto_117

    :cond_116
    move-object v5, v2

    :goto_117
    invoke-virtual {v1, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 580
    iget-object v1, v0, Lorg/vekendian/nexus/link/LinkDialog;->portValue:Landroid/widget/TextView;

    if-lez v6, :cond_122

    invoke-static {v6}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    :cond_122
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 581
    iget-object v1, v0, Lorg/vekendian/nexus/link/LinkDialog;->tokenValue:Landroid/widget/TextView;

    invoke-virtual {v1, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 585
    iget-object v1, v0, Lorg/vekendian/nexus/link/LinkDialog;->wirelessValue:Landroid/widget/TextView;

    if-eqz v4, :cond_131

    const-string v2, "nexus_str_link_wireless_on"

    goto :goto_133

    :cond_131
    const-string v2, "nexus_str_link_wireless_off"

    :goto_133
    if-eqz v4, :cond_138

    const-string v5, "Wireless on (encrypted Wi-Fi)"

    goto :goto_13a

    :cond_138
    const-string v5, "Wireless off (loopback only)"

    :goto_13a
    invoke-direct {v0, v2, v5}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 589
    iget-object v1, v0, Lorg/vekendian/nexus/link/LinkDialog;->wirelessAction:Landroid/widget/Button;

    if-eqz v4, :cond_146

    goto :goto_147

    :cond_146
    move-object v10, v13

    :goto_147
    if-eqz v4, :cond_14a

    goto :goto_14b

    :cond_14a
    move-object v9, v12

    :goto_14b
    invoke-direct {v0, v10, v9}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 592
    iget-object v1, v0, Lorg/vekendian/nexus/link/LinkDialog;->fingerprintBlock:Landroid/widget/LinearLayout;

    invoke-virtual/range {v17 .. v17}, Ljava/lang/String;->length()I

    move-result v2

    const/16 v5, 0x8

    if-lez v2, :cond_15e

    const/4 v2, 0x0

    goto :goto_160

    :cond_15e
    const/16 v2, 0x8

    :goto_160
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setVisibility(I)V

    .line 593
    iget-object v1, v0, Lorg/vekendian/nexus/link/LinkDialog;->fingerprintValue:Landroid/widget/TextView;

    move-object/from16 v2, v17

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 594
    iget-object v1, v0, Lorg/vekendian/nexus/link/LinkDialog;->hint:Landroid/widget/TextView;

    if-eqz v4, :cond_171

    const-string v8, "nexus_str_link_wireless_hint"

    goto :goto_173

    :cond_171
    const-string v8, "nexus_str_link_hint"

    :goto_173
    if-eqz v4, :cond_178

    const-string v9, "Wireless exposes this server to your Wi-Fi network over encrypted HTTPS. Only connect clients you trust; scripts run with full GameGuardian access."

    goto :goto_17a

    :cond_178
    const-string v9, "Loopback only. Scripts run with full GameGuardian access."

    :goto_17a
    invoke-direct {v0, v8, v9}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v1, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 600
    iget-object v1, v0, Lorg/vekendian/nexus/link/LinkDialog;->promptBlock:Landroid/widget/LinearLayout;

    if-lez v6, :cond_187

    const/4 v8, 0x0

    goto :goto_189

    :cond_187
    const/16 v8, 0x8

    :goto_189
    invoke-virtual {v1, v8}, Landroid/widget/LinearLayout;->setVisibility(I)V

    .line 601
    iget-object v1, v0, Lorg/vekendian/nexus/link/LinkDialog;->promptValue:Landroid/widget/TextView;

    if-eqz v4, :cond_191

    goto :goto_192

    :cond_191
    const/4 v2, 0x0

    :goto_192
    invoke-static {v3, v6, v7, v2}, Lorg/vekendian/nexus/link/LinkPrompt;->line(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 603
    iget-object v1, v0, Lorg/vekendian/nexus/link/LinkDialog;->usageBlock:Landroid/widget/LinearLayout;

    if-lez v6, :cond_19f

    const/4 v14, 0x0

    goto :goto_1a1

    :cond_19f
    const/16 v14, 0x8

    :goto_1a1
    invoke-virtual {v1, v14}, Landroid/widget/LinearLayout;->setVisibility(I)V

    .line 604
    iget-object v1, v0, Lorg/vekendian/nexus/link/LinkDialog;->usageValue:Landroid/widget/TextView;

    invoke-static {v3, v6, v4}, Lorg/vekendian/nexus/link/LinkPrompt;->usage(Ljava/lang/String;IZ)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method private resourceId(Ljava/lang/String;Ljava/lang/String;)I
    .registers 5

    .line 722
    :try_start_0
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    .line 723
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    .line 722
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

    .line 645
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    const/4 v1, 0x0

    .line 646
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setShape(I)V

    const/16 v1, 0xa

    .line 647
    invoke-direct {p0, v1}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    if-eqz p1, :cond_18

    .line 649
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    :cond_18
    if-eqz p2, :cond_22

    const/4 p1, 0x1

    .line 652
    invoke-direct {p0, p1}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result p1

    invoke-virtual {v0, p1, p2}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    :cond_22
    return-object v0
.end method

.method private stateful(III)Landroid/graphics/drawable/Drawable;
    .registers 8

    .line 636
    new-instance v0, Landroid/graphics/drawable/StateListDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/StateListDrawable;-><init>()V

    const/4 v1, 0x1

    new-array v1, v1, [I

    const v2, 0x10100a7

    const/4 v3, 0x0

    aput v2, v1, v3

    .line 639
    invoke-direct {p0, p3, p2}, Lorg/vekendian/nexus/link/LinkDialog;->shape(II)Landroid/graphics/drawable/Drawable;

    move-result-object p3

    .line 638
    invoke-virtual {v0, v1, p3}, Landroid/graphics/drawable/StateListDrawable;->addState([ILandroid/graphics/drawable/Drawable;)V

    new-array p3, v3, [I

    .line 640
    invoke-direct {p0, p1, p2}, Lorg/vekendian/nexus/link/LinkDialog;->shape(II)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-virtual {v0, p3, p1}, Landroid/graphics/drawable/StateListDrawable;->addState([ILandroid/graphics/drawable/Drawable;)V

    return-object v0
.end method

.method private stylePrimary(Landroid/widget/Button;)V
    .registers 5

    .line 608
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->accentColor(Landroid/content/Context;)I

    move-result v0

    const-string v1, "nexus_bg_primary"

    .line 609
    invoke-direct {p0, v1}, Lorg/vekendian/nexus/link/LinkDialog;->drawable(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    if-eqz v1, :cond_15

    .line 611
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v1

    .line 612
    invoke-virtual {v1, v0}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    :cond_15
    if-eqz v1, :cond_18

    goto :goto_1c

    .line 614
    :cond_18
    invoke-direct {p0, v0}, Lorg/vekendian/nexus/link/LinkDialog;->primaryPill(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    :goto_1c
    invoke-virtual {p1, v1}, Landroid/widget/Button;->setBackground(Landroid/graphics/drawable/Drawable;)V

    const v0, -0xe5e5e4

    const-string v1, "nexus_on_orange"

    .line 615
    invoke-direct {p0, v1, v0}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/Button;->setTextColor(I)V

    const/16 v0, 0xe

    .line 616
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

    const-string v0, "nexus_no_accent_tint"

    .line 622
    invoke-virtual {p1, v0}, Landroid/widget/Button;->setTag(Ljava/lang/Object;)V

    .line 623
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkDialog;->quietPill()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/Button;->setBackground(Landroid/graphics/drawable/Drawable;)V

    const-string v0, "nexus_text"

    const/4 v1, -0x1

    .line 624
    invoke-direct {p0, v0, v1}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/Button;->setTextColor(I)V

    const/16 v0, 0xe

    .line 625
    invoke-direct {p0, v0}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v1

    invoke-direct {p0, v0}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v0

    const/4 v2, 0x0

    invoke-virtual {p1, v1, v2, v0, v2}, Landroid/widget/Button;->setPadding(IIII)V

    return-void
.end method

.method private text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .registers 4

    const-string v0, "string"

    .line 730
    invoke-direct {p0, p1, v0}, Lorg/vekendian/nexus/link/LinkDialog;->resourceId(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_9

    return-object p2

    .line 735
    :cond_9
    :try_start_9
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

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

    .line 709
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

    .line 525
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    .line 526
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->running()Z

    move-result v1

    if-eqz v1, :cond_1e

    .line 528
    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkHost;->disable(Landroid/content/Context;)V

    .line 529
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkDialog;->refresh()V

    const-string v0, "nexus_str_link_off"

    const-string v1, "Link is off"

    .line 530
    invoke-direct {p0, v0, v1}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lorg/vekendian/nexus/link/LinkDialog;->flash(Ljava/lang/String;)V

    goto :goto_52

    .line 532
    :cond_1e
    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkHost;->enable(Landroid/content/Context;)Z

    .line 533
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkDialog;->refresh()V

    .line 534
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->problem()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_33

    const-string v0, "nexus_str_link_on"

    const-string v1, "Link is on"

    .line 536
    invoke-direct {p0, v0, v1}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_4f

    .line 538
    :cond_33
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "nexus_str_link_bind_failed"

    const-string v3, "Could not start"

    .line 537
    invoke-direct {p0, v2, v3}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ": "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 535
    :goto_4f
    invoke-direct {p0, v0}, Lorg/vekendian/nexus/link/LinkDialog;->flash(Ljava/lang/String;)V

    :goto_52
    return-void
.end method


# virtual methods
.method show()V
    .registers 5

    .line 76
    :try_start_0
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkDialog;->build()Landroid/widget/LinearLayout;

    move-result-object v0

    .line 77
    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    invoke-static {v1}, Lorg/vekendian/nexus/modules/NexusHost;->dialogBuilder(Landroid/content/Context;)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    const-string v2, "nexus_str_link_server"

    const-string v3, "Server"

    .line 78
    invoke-direct {p0, v2, v3}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    .line 79
    invoke-virtual {v1, v0}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const/4 v1, 0x1

    .line 80
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setCancelable(Z)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 81
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v0

    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->dialog:Landroid/app/AlertDialog;

    .line 82
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkDialog;->refresh()V

    .line 83
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->dialog:Landroid/app/AlertDialog;

    invoke-virtual {v0}, Landroid/app/AlertDialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    if-eqz v0, :cond_4e

    const-string v1, "nexus_bg_dialog"

    const-string v2, "drawable"

    .line 85
    invoke-direct {p0, v1, v2}, Lorg/vekendian/nexus/link/LinkDialog;->resourceId(Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    if-eqz v1, :cond_3d

    .line 87
    invoke-virtual {v0, v1}, Landroid/view/Window;->setBackgroundDrawableResource(I)V
    :try_end_3d
    .catchall {:try_start_0 .. :try_end_3d} :catchall_54

    .line 90
    :cond_3d
    :try_start_3d
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1a

    if-lt v1, v2, :cond_49

    const/16 v1, 0x7f6

    .line 91
    invoke-virtual {v0, v1}, Landroid/view/Window;->setType(I)V

    goto :goto_4e

    :cond_49
    const/16 v1, 0x7d2

    .line 93
    invoke-virtual {v0, v1}, Landroid/view/Window;->setType(I)V
    :try_end_4e
    .catchall {:try_start_3d .. :try_end_4e} :catchall_4e

    .line 100
    :catchall_4e
    :cond_4e
    :goto_4e
    :try_start_4e
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->dialog:Landroid/app/AlertDialog;

    invoke-virtual {v0}, Landroid/app/AlertDialog;->show()V
    :try_end_53
    .catchall {:try_start_4e .. :try_end_53} :catchall_54

    goto :goto_69

    :catchall_54
    move-exception v0

    .line 102
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Could not open the server dialog: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lorg/vekendian/nexus/link/LinkDialog;->toast(Ljava/lang/String;)V

    :goto_69
    return-void
.end method

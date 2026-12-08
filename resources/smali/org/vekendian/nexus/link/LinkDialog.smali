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


# direct methods
.method constructor <init>(Landroid/content/Context;)V
    .registers 4

    .line 64
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 54
    new-instance v0, Landroid/os/Handler;

    .line 55
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->ui:Landroid/os/Handler;

    .line 56
    new-instance v0, Lorg/vekendian/nexus/link/LinkDialog$1;

    invoke-direct {v0, p0}, Lorg/vekendian/nexus/link/LinkDialog$1;-><init>(Lorg/vekendian/nexus/link/LinkDialog;)V

    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->hideFeedback:Ljava/lang/Runnable;

    .line 65
    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    return-void
.end method

.method static synthetic access$000(Lorg/vekendian/nexus/link/LinkDialog;)Landroid/widget/TextView;
    .registers 1

    .line 40
    iget-object p0, p0, Lorg/vekendian/nexus/link/LinkDialog;->feedback:Landroid/widget/TextView;

    return-object p0
.end method

.method static synthetic access$100(Lorg/vekendian/nexus/link/LinkDialog;)V
    .registers 1

    .line 40
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkDialog;->toggle()V

    return-void
.end method

.method static synthetic access$200(Lorg/vekendian/nexus/link/LinkDialog;)Landroid/content/Context;
    .registers 1

    .line 40
    iget-object p0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    return-object p0
.end method

.method static synthetic access$300(Lorg/vekendian/nexus/link/LinkDialog;)V
    .registers 1

    .line 40
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkDialog;->refresh()V

    return-void
.end method

.method static synthetic access$400(Lorg/vekendian/nexus/link/LinkDialog;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .registers 3

    .line 40
    invoke-direct {p0, p1, p2}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method static synthetic access$500(Lorg/vekendian/nexus/link/LinkDialog;Ljava/lang/String;)V
    .registers 2

    .line 40
    invoke-direct {p0, p1}, Lorg/vekendian/nexus/link/LinkDialog;->flash(Ljava/lang/String;)V

    return-void
.end method

.method static synthetic access$600(Lorg/vekendian/nexus/link/LinkDialog;)Landroid/app/AlertDialog;
    .registers 1

    .line 40
    iget-object p0, p0, Lorg/vekendian/nexus/link/LinkDialog;->dialog:Landroid/app/AlertDialog;

    return-object p0
.end method

.method static synthetic access$700(Lorg/vekendian/nexus/link/LinkDialog;Ljava/lang/String;)V
    .registers 2

    .line 40
    invoke-direct {p0, p1}, Lorg/vekendian/nexus/link/LinkDialog;->copy(Ljava/lang/String;)V

    return-void
.end method

.method static synthetic access$800(Lorg/vekendian/nexus/link/LinkDialog;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .registers 4

    .line 40
    invoke-direct {p0, p1, p2, p3}, Lorg/vekendian/nexus/link/LinkDialog;->copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private actionButton(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)Landroid/widget/Button;
    .registers 7

    .line 322
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    .line 323
    new-instance v1, Landroid/widget/Button;

    invoke-direct {v1, v0}, Landroid/widget/Button;-><init>(Landroid/content/Context;)V

    .line 324
    invoke-direct {p0, p1, p2}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    const/4 p1, 0x0

    .line 325
    invoke-virtual {v1, p1}, Landroid/widget/Button;->setAllCaps(Z)V

    const/high16 p2, 0x41400000    # 12.0f

    .line 326
    invoke-virtual {v1, p2}, Landroid/widget/Button;->setTextSize(F)V

    const-string p2, "nexus_orange"

    const v0, -0x85e6

    .line 327
    invoke-direct {p0, p2, v0}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result p2

    invoke-virtual {v1, p2}, Landroid/widget/Button;->setTextColor(I)V

    .line 330
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkDialog;->actionPill()Landroid/graphics/drawable/Drawable;

    move-result-object p2

    invoke-virtual {v1, p2}, Landroid/widget/Button;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 331
    invoke-virtual {v1, p1}, Landroid/widget/Button;->setMinWidth(I)V

    .line 332
    invoke-virtual {v1, p1}, Landroid/widget/Button;->setMinimumWidth(I)V

    .line 333
    invoke-virtual {v1, p1}, Landroid/widget/Button;->setMinHeight(I)V

    .line 334
    invoke-virtual {v1, p1}, Landroid/widget/Button;->setMinimumHeight(I)V

    const/16 p1, 0xc

    .line 335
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

    .line 336
    new-instance p1, Lorg/vekendian/nexus/link/LinkDialog$7;

    invoke-direct {p1, p0, p3}, Lorg/vekendian/nexus/link/LinkDialog$7;-><init>(Lorg/vekendian/nexus/link/LinkDialog;Ljava/lang/Runnable;)V

    invoke-virtual {v1, p1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-object v1
.end method

.method private actionPill()Landroid/graphics/drawable/Drawable;
    .registers 4

    const/4 v0, 0x0

    const v1, 0x66ff7a1a

    const v2, 0x33ff7a1a

    .line 457
    invoke-direct {p0, v0, v1, v2}, Lorg/vekendian/nexus/link/LinkDialog;->stateful(III)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    return-object v0
.end method

.method private addPrompt(Landroid/widget/LinearLayout;)Landroid/widget/TextView;
    .registers 9

    .line 284
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    .line 286
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v2, 0x1

    .line 287
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v3, 0xc

    .line 288
    invoke-direct {p0, v3}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v3

    const/4 v4, 0x0

    invoke-virtual {v1, v4, v3, v4, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 290
    new-instance v3, Landroid/widget/TextView;

    invoke-direct {v3, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    const-string v5, "nexus_str_link_prompt"

    const-string v6, "Agent prompt"

    .line 291
    invoke-direct {p0, v5, v6}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 v5, 0x41500000    # 13.0f

    .line 292
    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setTextSize(F)V

    const-string v5, "nexus_text2"

    const v6, -0x575750

    .line 293
    invoke-direct {p0, v5, v6}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v5

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setTextColor(I)V

    .line 294
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 296
    new-instance v3, Landroid/widget/LinearLayout;

    invoke-direct {v3, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 297
    invoke-virtual {v3, v4}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v5, 0x10

    .line 298
    invoke-virtual {v3, v5}, Landroid/widget/LinearLayout;->setGravity(I)V

    const/4 v5, 0x2

    .line 299
    invoke-direct {p0, v5}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v5

    invoke-virtual {v3, v4, v5, v4, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 301
    new-instance v5, Landroid/widget/TextView;

    invoke-direct {v5, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    const/high16 v0, 0x41300000    # 11.0f

    .line 302
    invoke-virtual {v5, v0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 303
    sget-object v0, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {v5, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    const-string v0, "nexus_text"

    const v6, -0x171714

    .line 304
    invoke-direct {p0, v0, v6}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v0

    invoke-virtual {v5, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 305
    invoke-virtual {v5, v2}, Landroid/widget/TextView;->setTextIsSelectable(Z)V

    .line 306
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x2

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-direct {v0, v4, v2, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v3, v5, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 309
    new-instance v0, Lorg/vekendian/nexus/link/LinkDialog$6;

    invoke-direct {v0, p0, v5}, Lorg/vekendian/nexus/link/LinkDialog$6;-><init>(Lorg/vekendian/nexus/link/LinkDialog;Landroid/widget/TextView;)V

    const-string v2, "nexus_str_link_copy"

    const-string v4, "Copy"

    invoke-direct {p0, v2, v4, v0}, Lorg/vekendian/nexus/link/LinkDialog;->actionButton(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)Landroid/widget/Button;

    move-result-object v0

    invoke-virtual {v3, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 315
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 316
    invoke-virtual {p1, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 317
    iput-object v1, p0, Lorg/vekendian/nexus/link/LinkDialog;->promptBlock:Landroid/widget/LinearLayout;

    return-object v5
.end method

.method private addRow(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)Landroid/widget/TextView;
    .registers 13

    .line 207
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    .line 208
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v2, 0x0

    .line 209
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v3, 0x10

    .line 210
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->setGravity(I)V

    const/4 v3, 0x6

    .line 211
    invoke-direct {p0, v3}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v3

    invoke-virtual {v1, v2, v3, v2, v2}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 213
    new-instance v3, Landroid/widget/TextView;

    invoke-direct {v3, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 214
    invoke-direct {p0, p2, p3}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v3, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 p2, 0x41500000    # 13.0f

    .line 215
    invoke-virtual {v3, p2}, Landroid/widget/TextView;->setTextSize(F)V

    const-string p3, "nexus_text2"

    const v4, -0x575750

    .line 216
    invoke-direct {p0, p3, v4}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result p3

    invoke-virtual {v3, p3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 217
    new-instance p3, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v4, 0x4e

    invoke-direct {p0, v4}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v4

    const/4 v5, -0x2

    invoke-direct {p3, v4, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v1, v3, p3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 220
    new-instance p3, Landroid/widget/TextView;

    invoke-direct {p3, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 221
    invoke-virtual {p3, p2}, Landroid/widget/TextView;->setTextSize(F)V

    .line 222
    sget-object p2, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {p3, p2}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    const-string p2, "nexus_text"

    const v0, -0x171714

    .line 223
    invoke-direct {p0, p2, v0}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result p2

    invoke-virtual {p3, p2}, Landroid/widget/TextView;->setTextColor(I)V

    const/4 p2, 0x1

    .line 224
    invoke-virtual {p3, p2}, Landroid/widget/TextView;->setTextIsSelectable(Z)V

    .line 225
    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-direct {p2, v2, v5, v0}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v1, p3, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    if-eqz p6, :cond_74

    .line 229
    invoke-direct {p0, p4, p5, p6}, Lorg/vekendian/nexus/link/LinkDialog;->actionButton(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)Landroid/widget/Button;

    move-result-object p2

    invoke-virtual {v1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 232
    :cond_74
    invoke-virtual {p1, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    return-object p3
.end method

.method private addToken(Landroid/widget/LinearLayout;)Landroid/widget/TextView;
    .registers 10

    .line 244
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    .line 246
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v2, 0x1

    .line 247
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v3, 0xa

    .line 248
    invoke-direct {p0, v3}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v3

    const/4 v4, 0x0

    invoke-virtual {v1, v4, v3, v4, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 250
    new-instance v3, Landroid/widget/TextView;

    invoke-direct {v3, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    const-string v5, "nexus_str_link_token"

    const-string v6, "Token"

    .line 251
    invoke-direct {p0, v5, v6}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 v5, 0x41500000    # 13.0f

    .line 252
    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setTextSize(F)V

    const-string v6, "nexus_text2"

    const v7, -0x575750

    .line 253
    invoke-direct {p0, v6, v7}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v6

    invoke-virtual {v3, v6}, Landroid/widget/TextView;->setTextColor(I)V

    .line 254
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 256
    new-instance v3, Landroid/widget/LinearLayout;

    invoke-direct {v3, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 257
    invoke-virtual {v3, v4}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v6, 0x10

    .line 258
    invoke-virtual {v3, v6}, Landroid/widget/LinearLayout;->setGravity(I)V

    const/4 v6, 0x2

    .line 259
    invoke-direct {p0, v6}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v6

    invoke-virtual {v3, v4, v6, v4, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 261
    new-instance v6, Landroid/widget/TextView;

    invoke-direct {v6, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 262
    invoke-virtual {v6, v5}, Landroid/widget/TextView;->setTextSize(F)V

    .line 263
    sget-object v0, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {v6, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    const-string v0, "nexus_text"

    const v5, -0x171714

    .line 264
    invoke-direct {p0, v0, v5}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v0

    invoke-virtual {v6, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 265
    invoke-virtual {v6, v2}, Landroid/widget/TextView;->setTextIsSelectable(Z)V

    .line 266
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x2

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-direct {v0, v4, v2, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v3, v6, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 269
    new-instance v0, Lorg/vekendian/nexus/link/LinkDialog$5;

    invoke-direct {v0, p0, v6}, Lorg/vekendian/nexus/link/LinkDialog$5;-><init>(Lorg/vekendian/nexus/link/LinkDialog;Landroid/widget/TextView;)V

    const-string v2, "nexus_str_link_copy"

    const-string v4, "Copy"

    invoke-direct {p0, v2, v4, v0}, Lorg/vekendian/nexus/link/LinkDialog;->actionButton(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)Landroid/widget/Button;

    move-result-object v0

    invoke-virtual {v3, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 274
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 275
    invoke-virtual {p1, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    return-object v6
.end method

.method private build()Landroid/widget/LinearLayout;
    .registers 15

    .line 103
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    .line 104
    new-instance v8, Landroid/widget/LinearLayout;

    invoke-direct {v8, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v1, 0x1

    .line 105
    invoke-virtual {v8, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v1, 0x14

    .line 106
    invoke-direct {p0, v1}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v1

    const/16 v9, 0x8

    .line 107
    invoke-direct {p0, v9}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v2

    const/4 v3, 0x4

    invoke-direct {p0, v3}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v4

    invoke-virtual {v8, v1, v2, v1, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 109
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v10, 0x0

    .line 110
    invoke-virtual {v1, v10}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v2, 0x10

    .line 111
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 113
    new-instance v2, Landroid/widget/TextView;

    invoke-direct {v2, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    iput-object v2, p0, Lorg/vekendian/nexus/link/LinkDialog;->dot:Landroid/widget/TextView;

    const-string v4, "\u25cf"

    .line 114
    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 115
    iget-object v2, p0, Lorg/vekendian/nexus/link/LinkDialog;->dot:Landroid/widget/TextView;

    const/high16 v4, 0x41800000    # 16.0f

    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setTextSize(F)V

    .line 116
    iget-object v2, p0, Lorg/vekendian/nexus/link/LinkDialog;->dot:Landroid/widget/TextView;

    invoke-direct {p0, v9}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v4

    invoke-virtual {v2, v10, v10, v4, v10}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 117
    iget-object v2, p0, Lorg/vekendian/nexus/link/LinkDialog;->dot:Landroid/widget/TextView;

    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 119
    new-instance v2, Landroid/widget/TextView;

    invoke-direct {v2, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    iput-object v2, p0, Lorg/vekendian/nexus/link/LinkDialog;->status:Landroid/widget/TextView;

    const/high16 v4, 0x41700000    # 15.0f

    .line 120
    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setTextSize(F)V

    .line 121
    iget-object v2, p0, Lorg/vekendian/nexus/link/LinkDialog;->status:Landroid/widget/TextView;

    const-string v4, "nexus_text"

    const v5, -0x171714

    invoke-direct {p0, v4, v5}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v4

    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setTextColor(I)V

    .line 122
    iget-object v2, p0, Lorg/vekendian/nexus/link/LinkDialog;->status:Landroid/widget/TextView;

    new-instance v4, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v11, -0x2

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-direct {v4, v10, v11, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v1, v2, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 124
    invoke-virtual {v8, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 126
    new-instance v1, Landroid/widget/Button;

    invoke-direct {v1, v0}, Landroid/widget/Button;-><init>(Landroid/content/Context;)V

    iput-object v1, p0, Lorg/vekendian/nexus/link/LinkDialog;->action:Landroid/widget/Button;

    .line 127
    invoke-virtual {v1, v10}, Landroid/widget/Button;->setAllCaps(Z)V

    .line 128
    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkDialog;->action:Landroid/widget/Button;

    const/16 v2, 0x11

    invoke-virtual {v1, v2}, Landroid/widget/Button;->setGravity(I)V

    .line 129
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v12, -0x1

    invoke-direct {v1, v12, v11}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/16 v13, 0xc

    .line 131
    invoke-direct {p0, v13}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v2

    iput v2, v1, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 132
    invoke-direct {p0, v3}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v2

    iput v2, v1, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 133
    iget-object v2, p0, Lorg/vekendian/nexus/link/LinkDialog;->action:Landroid/widget/Button;

    invoke-virtual {v8, v2, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 134
    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkDialog;->action:Landroid/widget/Button;

    new-instance v2, Lorg/vekendian/nexus/link/LinkDialog$2;

    invoke-direct {v2, p0}, Lorg/vekendian/nexus/link/LinkDialog$2;-><init>(Lorg/vekendian/nexus/link/LinkDialog;)V

    invoke-virtual {v1, v2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const-string v3, "nexus_str_link_address"

    const-string v4, "Address"

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v1, p0

    move-object v2, v8

    .line 140
    invoke-direct/range {v1 .. v7}, Lorg/vekendian/nexus/link/LinkDialog;->addRow(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)Landroid/widget/TextView;

    move-result-object v1

    iput-object v1, p0, Lorg/vekendian/nexus/link/LinkDialog;->addressValue:Landroid/widget/TextView;

    .line 141
    new-instance v7, Lorg/vekendian/nexus/link/LinkDialog$3;

    invoke-direct {v7, p0}, Lorg/vekendian/nexus/link/LinkDialog$3;-><init>(Lorg/vekendian/nexus/link/LinkDialog;)V

    const-string v3, "nexus_str_link_port"

    const-string v4, "Port"

    const-string v5, "nexus_str_link_port_new"

    const-string v6, "New port"

    move-object v1, p0

    invoke-direct/range {v1 .. v7}, Lorg/vekendian/nexus/link/LinkDialog;->addRow(Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)Landroid/widget/TextView;

    move-result-object v1

    iput-object v1, p0, Lorg/vekendian/nexus/link/LinkDialog;->portValue:Landroid/widget/TextView;

    .line 153
    invoke-direct {p0, v8}, Lorg/vekendian/nexus/link/LinkDialog;->addToken(Landroid/widget/LinearLayout;)Landroid/widget/TextView;

    move-result-object v1

    iput-object v1, p0, Lorg/vekendian/nexus/link/LinkDialog;->tokenValue:Landroid/widget/TextView;

    .line 155
    invoke-direct {p0, v8}, Lorg/vekendian/nexus/link/LinkDialog;->addPrompt(Landroid/widget/LinearLayout;)Landroid/widget/TextView;

    move-result-object v1

    iput-object v1, p0, Lorg/vekendian/nexus/link/LinkDialog;->promptValue:Landroid/widget/TextView;

    .line 160
    new-instance v1, Landroid/widget/TextView;

    invoke-direct {v1, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    iput-object v1, p0, Lorg/vekendian/nexus/link/LinkDialog;->feedback:Landroid/widget/TextView;

    const/high16 v2, 0x41400000    # 12.0f

    .line 161
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextSize(F)V

    .line 162
    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkDialog;->feedback:Landroid/widget/TextView;

    const-string v3, "nexus_orange"

    const v4, -0x85e6

    invoke-direct {p0, v3, v4}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v3

    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 163
    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkDialog;->feedback:Landroid/widget/TextView;

    invoke-virtual {v1, v9}, Landroid/widget/TextView;->setVisibility(I)V

    .line 164
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v1, v12, v11}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/16 v3, 0xa

    .line 166
    invoke-direct {p0, v3}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v3

    iput v3, v1, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 167
    iget-object v3, p0, Lorg/vekendian/nexus/link/LinkDialog;->feedback:Landroid/widget/TextView;

    invoke-virtual {v8, v3, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 169
    new-instance v1, Landroid/widget/TextView;

    invoke-direct {v1, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    iput-object v1, p0, Lorg/vekendian/nexus/link/LinkDialog;->hint:Landroid/widget/TextView;

    .line 170
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextSize(F)V

    .line 171
    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkDialog;->hint:Landroid/widget/TextView;

    const-string v2, "nexus_text2"

    const v3, -0x575750

    invoke-direct {p0, v2, v3}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v4

    invoke-virtual {v1, v4}, Landroid/widget/TextView;->setTextColor(I)V

    .line 172
    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkDialog;->hint:Landroid/widget/TextView;

    const-string v4, "nexus_str_link_hint"

    const-string v5, "Loopback only. Scripts run with full GameGuardian access."

    invoke-direct {p0, v4, v5}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 174
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v1, v12, v11}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 176
    invoke-direct {p0, v13}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v4

    iput v4, v1, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 177
    iget-object v4, p0, Lorg/vekendian/nexus/link/LinkDialog;->hint:Landroid/widget/TextView;

    invoke-virtual {v8, v4, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 179
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 180
    invoke-virtual {v1, v10}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const v4, 0x800005

    .line 181
    invoke-virtual {v1, v4}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 182
    new-instance v4, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v4, v12, v11}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 184
    invoke-direct {p0, v9}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v5

    iput v5, v4, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 185
    invoke-virtual {v8, v1, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 187
    new-instance v4, Landroid/widget/Button;

    invoke-direct {v4, v0}, Landroid/widget/Button;-><init>(Landroid/content/Context;)V

    const-string v0, "nexus_str_perm_close"

    const-string v5, "Close"

    .line 188
    invoke-direct {p0, v0, v5}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v0}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 189
    invoke-virtual {v4, v10}, Landroid/widget/Button;->setAllCaps(Z)V

    .line 190
    invoke-direct {p0, v2, v3}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v0

    invoke-virtual {v4, v0}, Landroid/widget/Button;->setTextColor(I)V

    .line 191
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkDialog;->quietPill()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    invoke-virtual {v4, v0}, Landroid/widget/Button;->setBackground(Landroid/graphics/drawable/Drawable;)V

    const/16 v0, 0xe

    .line 192
    invoke-direct {p0, v0}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v2

    invoke-direct {p0, v0}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v0

    invoke-virtual {v4, v2, v10, v0, v10}, Landroid/widget/Button;->setPadding(IIII)V

    .line 193
    new-instance v0, Lorg/vekendian/nexus/link/LinkDialog$4;

    invoke-direct {v0, p0}, Lorg/vekendian/nexus/link/LinkDialog$4;-><init>(Lorg/vekendian/nexus/link/LinkDialog;)V

    invoke-virtual {v4, v0}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 200
    invoke-virtual {v1, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    return-object v8
.end method

.method private colorValue(Ljava/lang/String;I)I
    .registers 4

    const-string v0, "color"

    .line 525
    invoke-direct {p0, p1, v0}, Lorg/vekendian/nexus/link/LinkDialog;->resourceId(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_9

    return p2

    .line 530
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

    .line 461
    invoke-direct {p0, p1, v0, v1}, Lorg/vekendian/nexus/link/LinkDialog;->copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .registers 6

    if-eqz p1, :cond_41

    .line 465
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-eqz v0, :cond_41

    const-string v0, "-"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_11

    goto :goto_41

    .line 469
    :cond_11
    :try_start_11
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    const-string v1, "clipboard"

    .line 470
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/ClipboardManager;

    const-string v1, "Nexus Link"

    .line 471
    invoke-static {v1, p1}, Landroid/content/ClipData;->newPlainText(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/ClipData;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/content/ClipboardManager;->setPrimaryClip(Landroid/content/ClipData;)V

    .line 472
    invoke-direct {p0, p2, p3}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lorg/vekendian/nexus/link/LinkDialog;->flash(Ljava/lang/String;)V
    :try_end_2b
    .catchall {:try_start_11 .. :try_end_2b} :catchall_2c

    goto :goto_41

    :catchall_2c
    move-exception p1

    .line 475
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

    .line 499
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

    .line 537
    invoke-direct {p0, p1, v0}, Lorg/vekendian/nexus/link/LinkDialog;->resourceId(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    const/4 v0, 0x0

    if-nez p1, :cond_a

    return-object v0

    .line 542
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

    .line 481
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->feedback:Landroid/widget/TextView;

    if-nez v0, :cond_5

    return-void

    .line 484
    :cond_5
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 485
    iget-object p1, p0, Lorg/vekendian/nexus/link/LinkDialog;->feedback:Landroid/widget/TextView;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setVisibility(I)V

    .line 486
    iget-object p1, p0, Lorg/vekendian/nexus/link/LinkDialog;->ui:Landroid/os/Handler;

    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->hideFeedback:Ljava/lang/Runnable;

    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 487
    iget-object p1, p0, Lorg/vekendian/nexus/link/LinkDialog;->ui:Landroid/os/Handler;

    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->hideFeedback:Ljava/lang/Runnable;

    const-wide/16 v1, 0xa28

    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method private primaryPill()Landroid/graphics/drawable/Drawable;
    .registers 4

    const v0, -0x85e6

    const/4 v1, 0x0

    const/16 v2, -0x5fb3

    .line 448
    invoke-direct {p0, v0, v1, v2}, Lorg/vekendian/nexus/link/LinkDialog;->stateful(III)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    return-object v0
.end method

.method private quietPill()Landroid/graphics/drawable/Drawable;
    .registers 4

    const/4 v0, 0x0

    const v1, 0x4dffffff    # 5.3687088E8f

    const v2, 0x1fffffff

    .line 452
    invoke-direct {p0, v0, v1, v2}, Lorg/vekendian/nexus/link/LinkDialog;->stateful(III)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    return-object v0
.end method

.method private refresh()V
    .registers 15

    .line 365
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    .line 366
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->running()Z

    move-result v1

    .line 367
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->address()Ljava/lang/String;

    move-result-object v2

    .line 368
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->port()I

    move-result v3

    .line 369
    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkHost;->token(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v4

    .line 370
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->problem()Ljava/lang/String;

    move-result-object v5

    const-string v6, ":"

    const/4 v7, 0x0

    if-eqz v1, :cond_62

    .line 373
    iget-object v5, p0, Lorg/vekendian/nexus/link/LinkDialog;->dot:Landroid/widget/TextView;

    const v8, -0xbc5fb9

    invoke-virtual {v5, v8}, Landroid/widget/TextView;->setTextColor(I)V

    .line 374
    iget-object v5, p0, Lorg/vekendian/nexus/link/LinkDialog;->status:Landroid/widget/TextView;

    const-string v8, "nexus_str_link_listening"

    const-string v9, "Listening on %1$s"

    invoke-direct {p0, v8, v9}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    const/4 v9, 0x1

    new-array v9, v9, [Ljava/lang/Object;

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    aput-object v10, v9, v7

    invoke-static {v8, v9}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v5, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 376
    iget-object v5, p0, Lorg/vekendian/nexus/link/LinkDialog;->action:Landroid/widget/Button;

    const-string v8, "nexus_str_link_turn_off"

    const-string v9, "Turn off"

    invoke-direct {p0, v8, v9}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v5, v8}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 377
    iget-object v5, p0, Lorg/vekendian/nexus/link/LinkDialog;->action:Landroid/widget/Button;

    invoke-direct {p0, v5}, Lorg/vekendian/nexus/link/LinkDialog;->styleQuiet(Landroid/widget/Button;)V

    goto :goto_c3

    :cond_62
    const-string v8, "Turn on"

    const-string v9, "nexus_str_link_turn_on"

    if-eqz v5, :cond_a0

    .line 379
    iget-object v10, p0, Lorg/vekendian/nexus/link/LinkDialog;->dot:Landroid/widget/TextView;

    const v11, -0x1ac6cb

    invoke-virtual {v10, v11}, Landroid/widget/TextView;->setTextColor(I)V

    .line 380
    iget-object v10, p0, Lorg/vekendian/nexus/link/LinkDialog;->status:Landroid/widget/TextView;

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

    invoke-virtual {v10, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 382
    iget-object v5, p0, Lorg/vekendian/nexus/link/LinkDialog;->action:Landroid/widget/Button;

    invoke-direct {p0, v9, v8}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v5, v8}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 383
    iget-object v5, p0, Lorg/vekendian/nexus/link/LinkDialog;->action:Landroid/widget/Button;

    invoke-direct {p0, v5}, Lorg/vekendian/nexus/link/LinkDialog;->stylePrimary(Landroid/widget/Button;)V

    goto :goto_c3

    .line 385
    :cond_a0
    iget-object v5, p0, Lorg/vekendian/nexus/link/LinkDialog;->dot:Landroid/widget/TextView;

    const v10, -0x75756e

    invoke-virtual {v5, v10}, Landroid/widget/TextView;->setTextColor(I)V

    .line 386
    iget-object v5, p0, Lorg/vekendian/nexus/link/LinkDialog;->status:Landroid/widget/TextView;

    const-string v10, "nexus_str_link_not_listening"

    const-string v11, "Not listening"

    invoke-direct {p0, v10, v11}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v5, v10}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 387
    iget-object v5, p0, Lorg/vekendian/nexus/link/LinkDialog;->action:Landroid/widget/Button;

    invoke-direct {p0, v9, v8}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v5, v8}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 388
    iget-object v5, p0, Lorg/vekendian/nexus/link/LinkDialog;->action:Landroid/widget/Button;

    invoke-direct {p0, v5}, Lorg/vekendian/nexus/link/LinkDialog;->stylePrimary(Landroid/widget/Button;)V

    .line 393
    :goto_c3
    iget-object v5, p0, Lorg/vekendian/nexus/link/LinkDialog;->addressValue:Landroid/widget/TextView;

    const-string v8, "-"

    if-eqz v1, :cond_dc

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    goto :goto_dd

    :cond_dc
    move-object v2, v8

    :goto_dd
    invoke-virtual {v5, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 394
    iget-object v2, p0, Lorg/vekendian/nexus/link/LinkDialog;->portValue:Landroid/widget/TextView;

    if-eqz v1, :cond_e8

    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v8

    :cond_e8
    invoke-virtual {v2, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 395
    iget-object v2, p0, Lorg/vekendian/nexus/link/LinkDialog;->tokenValue:Landroid/widget/TextView;

    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    if-eqz v1, :cond_f3

    goto :goto_f7

    .line 399
    :cond_f3
    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkHost;->rememberedPort(Landroid/content/Context;)I

    move-result v3

    .line 400
    :goto_f7
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->promptBlock:Landroid/widget/LinearLayout;

    if-lez v3, :cond_fc

    goto :goto_fe

    :cond_fc
    const/16 v7, 0x8

    :goto_fe
    invoke-virtual {v0, v7}, Landroid/widget/LinearLayout;->setVisibility(I)V

    .line 401
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->promptValue:Landroid/widget/TextView;

    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->address()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v3, v4}, Lorg/vekendian/nexus/link/LinkPrompt;->line(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method private resourceId(Ljava/lang/String;Ljava/lang/String;)I
    .registers 5

    .line 504
    :try_start_0
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    .line 505
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    .line 504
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

    .line 435
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    const/4 v1, 0x0

    .line 436
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setShape(I)V

    const/16 v1, 0xa

    .line 437
    invoke-direct {p0, v1}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    if-eqz p1, :cond_18

    .line 439
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    :cond_18
    if-eqz p2, :cond_22

    const/4 p1, 0x1

    .line 442
    invoke-direct {p0, p1}, Lorg/vekendian/nexus/link/LinkDialog;->dp(I)I

    move-result p1

    invoke-virtual {v0, p1, p2}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    :cond_22
    return-object v0
.end method

.method private stateful(III)Landroid/graphics/drawable/Drawable;
    .registers 8

    .line 426
    new-instance v0, Landroid/graphics/drawable/StateListDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/StateListDrawable;-><init>()V

    const/4 v1, 0x1

    new-array v1, v1, [I

    const v2, 0x10100a7

    const/4 v3, 0x0

    aput v2, v1, v3

    .line 429
    invoke-direct {p0, p3, p2}, Lorg/vekendian/nexus/link/LinkDialog;->shape(II)Landroid/graphics/drawable/Drawable;

    move-result-object p3

    .line 428
    invoke-virtual {v0, v1, p3}, Landroid/graphics/drawable/StateListDrawable;->addState([ILandroid/graphics/drawable/Drawable;)V

    new-array p3, v3, [I

    .line 430
    invoke-direct {p0, p1, p2}, Lorg/vekendian/nexus/link/LinkDialog;->shape(II)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-virtual {v0, p3, p1}, Landroid/graphics/drawable/StateListDrawable;->addState([ILandroid/graphics/drawable/Drawable;)V

    return-object v0
.end method

.method private stylePrimary(Landroid/widget/Button;)V
    .registers 5

    const-string v0, "nexus_bg_primary"

    .line 405
    invoke-direct {p0, v0}, Lorg/vekendian/nexus/link/LinkDialog;->drawable(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-eqz v0, :cond_9

    goto :goto_d

    .line 406
    :cond_9
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkDialog;->primaryPill()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    :goto_d
    invoke-virtual {p1, v0}, Landroid/widget/Button;->setBackground(Landroid/graphics/drawable/Drawable;)V

    const v0, -0xe5e5e4

    .line 407
    invoke-virtual {p1, v0}, Landroid/widget/Button;->setTextColor(I)V

    const/16 v0, 0xe

    .line 408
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

    const-string v0, "nexus_bg_button"

    .line 412
    invoke-direct {p0, v0}, Lorg/vekendian/nexus/link/LinkDialog;->drawable(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-eqz v0, :cond_9

    goto :goto_d

    .line 413
    :cond_9
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkDialog;->quietPill()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    :goto_d
    invoke-virtual {p1, v0}, Landroid/widget/Button;->setBackground(Landroid/graphics/drawable/Drawable;)V

    const v0, -0x171714

    const-string v1, "nexus_text"

    .line 414
    invoke-direct {p0, v1, v0}, Lorg/vekendian/nexus/link/LinkDialog;->colorValue(Ljava/lang/String;I)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/Button;->setTextColor(I)V

    const/16 v0, 0xe

    .line 415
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

    .line 512
    invoke-direct {p0, p1, v0}, Lorg/vekendian/nexus/link/LinkDialog;->resourceId(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_9

    return-object p2

    .line 517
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

    .line 492
    :try_start_0
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    const/4 v1, 0x0

    invoke-static {v0, p1, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V
    :try_end_a
    .catchall {:try_start_0 .. :try_end_a} :catchall_a

    :catchall_a
    return-void
.end method

.method private toggle()V
    .registers 5

    .line 347
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    .line 348
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->running()Z

    move-result v1

    if-eqz v1, :cond_1e

    .line 350
    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkHost;->disable(Landroid/content/Context;)V

    .line 351
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkDialog;->refresh()V

    const-string v0, "nexus_str_link_off"

    const-string v1, "Link is off"

    .line 352
    invoke-direct {p0, v0, v1}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lorg/vekendian/nexus/link/LinkDialog;->flash(Ljava/lang/String;)V

    goto :goto_52

    .line 354
    :cond_1e
    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkHost;->enable(Landroid/content/Context;)Z

    .line 355
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkDialog;->refresh()V

    .line 356
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->problem()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_33

    const-string v0, "nexus_str_link_on"

    const-string v1, "Link is on"

    .line 358
    invoke-direct {p0, v0, v1}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_4f

    .line 360
    :cond_33
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "nexus_str_link_bind_failed"

    const-string v3, "Could not start"

    .line 359
    invoke-direct {p0, v2, v3}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ": "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 357
    :goto_4f
    invoke-direct {p0, v0}, Lorg/vekendian/nexus/link/LinkDialog;->flash(Ljava/lang/String;)V

    :goto_52
    return-void
.end method


# virtual methods
.method show()V
    .registers 5

    .line 70
    :try_start_0
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkDialog;->build()Landroid/widget/LinearLayout;

    move-result-object v0

    .line 71
    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkDialog;->activity:Landroid/content/Context;

    invoke-static {v1}, Lorg/vekendian/nexus/modules/NexusHost;->dialogBuilder(Landroid/content/Context;)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    const-string v2, "nexus_str_link_server"

    const-string v3, "Server"

    .line 72
    invoke-direct {p0, v2, v3}, Lorg/vekendian/nexus/link/LinkDialog;->text(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    .line 73
    invoke-virtual {v1, v0}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const/4 v1, 0x1

    .line 74
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setCancelable(Z)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 75
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v0

    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->dialog:Landroid/app/AlertDialog;

    .line 76
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkDialog;->refresh()V

    .line 77
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog;->dialog:Landroid/app/AlertDialog;

    invoke-virtual {v0}, Landroid/app/AlertDialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    if-eqz v0, :cond_4e

    const-string v1, "nexus_bg_dialog"

    const-string v2, "drawable"

    .line 79
    invoke-direct {p0, v1, v2}, Lorg/vekendian/nexus/link/LinkDialog;->resourceId(Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    if-eqz v1, :cond_3d

    .line 81
    invoke-virtual {v0, v1}, Landroid/view/Window;->setBackgroundDrawableResource(I)V
    :try_end_3d
    .catchall {:try_start_0 .. :try_end_3d} :catchall_54

    .line 84
    :cond_3d
    :try_start_3d
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1a

    if-lt v1, v2, :cond_49

    const/16 v1, 0x7f6

    .line 85
    invoke-virtual {v0, v1}, Landroid/view/Window;->setType(I)V

    goto :goto_4e

    :cond_49
    const/16 v1, 0x7d2

    .line 87
    invoke-virtual {v0, v1}, Landroid/view/Window;->setType(I)V
    :try_end_4e
    .catchall {:try_start_3d .. :try_end_4e} :catchall_4e

    .line 94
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

    .line 96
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

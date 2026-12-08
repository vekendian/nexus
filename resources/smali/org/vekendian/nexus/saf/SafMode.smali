.class public final Lorg/vekendian/nexus/saf/SafMode;
.super Ljava/lang/Object;
.source "SafMode.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/vekendian/nexus/saf/SafMode$Browse;,
        Lorg/vekendian/nexus/saf/SafMode$Mirror;
    }
.end annotation


# static fields
.field static final EXTRA_FOLDER:Ljava/lang/String; = "nexus.saf.folder"

.field private static final LISTENER:Lorg/vekendian/nexus/saf/SafMode;

.field private static final NORMAL:Ljava/lang/String; = "Normal Mode"

.field private static final NO_FOLDER:Ljava/lang/String; = "No folder selected"

.field private static final NO_SCRIPT:Ljava/lang/String; = "No script selected"

.field private static final PICKER:Ljava/lang/String; = "org.vekendian.nexus.ScriptPicker"

.field private static final SAF:Ljava/lang/String; = "SAF Mode"

.field private static volatile browse:Landroid/view/View; = null

.field private static volatile context:Landroid/content/Context; = null

.field private static volatile fileField:Landroid/view/View; = null

.field private static volatile folderButton:Landroid/view/View; = null

.field private static volatile folderPath:Ljava/lang/String; = null

.field private static volatile folderText:Landroid/view/View; = null

.field private static volatile label:Landroid/view/View; = null

.field private static volatile labelText:Ljava/lang/CharSequence; = null

.field private static volatile on:Z = false

.field private static volatile scriptText:Landroid/view/View;

.field private static volatile toggle:Landroid/view/View;


# direct methods
.method static constructor <clinit>()V
    .registers 1

    .line 80
    new-instance v0, Lorg/vekendian/nexus/saf/SafMode;

    invoke-direct {v0}, Lorg/vekendian/nexus/saf/SafMode;-><init>()V

    sput-object v0, Lorg/vekendian/nexus/saf/SafMode;->LISTENER:Lorg/vekendian/nexus/saf/SafMode;

    return-void
.end method

.method private constructor <init>()V
    .registers 1

    .line 82
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic access$200()Z
    .registers 1

    .line 40
    sget-boolean v0, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    return v0
.end method

.method static synthetic access$300()V
    .registers 0

    .line 40
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->showScript()V

    return-void
.end method

.method private static applyMode()V
    .registers 3

    .line 235
    sget-boolean v0, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    .line 236
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->folderButton:Landroid/view/View;

    invoke-static {v1, v0}, Lorg/vekendian/nexus/saf/SafMode;->visible(Landroid/view/View;Z)V

    .line 237
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->folderText:Landroid/view/View;

    invoke-static {v1, v0}, Lorg/vekendian/nexus/saf/SafMode;->visible(Landroid/view/View;Z)V

    .line 238
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->scriptText:Landroid/view/View;

    invoke-static {v1, v0}, Lorg/vekendian/nexus/saf/SafMode;->visible(Landroid/view/View;Z)V

    .line 239
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->fileField:Landroid/view/View;

    xor-int/lit8 v2, v0, 0x1

    invoke-static {v1, v2}, Lorg/vekendian/nexus/saf/SafMode;->visible(Landroid/view/View;Z)V

    .line 240
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->toggle:Landroid/view/View;

    if-eqz v0, :cond_1f

    const-string v2, "SAF Mode"

    goto :goto_21

    :cond_1f
    const-string v2, "Normal Mode"

    :goto_21
    invoke-static {v1, v2}, Lorg/vekendian/nexus/saf/SafMode;->text(Landroid/view/View;Ljava/lang/String;)V

    .line 241
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->label:Landroid/view/View;

    instance-of v1, v1, Landroid/widget/TextView;

    if-eqz v1, :cond_3f

    .line 242
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->label:Landroid/view/View;

    check-cast v1, Landroid/widget/TextView;

    if-eqz v0, :cond_33

    const-string v2, "Folder:"

    goto :goto_3c

    .line 243
    :cond_33
    sget-object v2, Lorg/vekendian/nexus/saf/SafMode;->labelText:Ljava/lang/CharSequence;

    if-eqz v2, :cond_3a

    sget-object v2, Lorg/vekendian/nexus/saf/SafMode;->labelText:Ljava/lang/CharSequence;

    goto :goto_3c

    :cond_3a
    const-string v2, "File:"

    .line 242
    :goto_3c
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_3f
    if-eqz v0, :cond_47

    .line 246
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->showFolder()V

    .line 247
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->showScript()V

    :cond_47
    return-void
.end method

.method public static beforeRun()Z
    .registers 3

    .line 190
    sget-boolean v0, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    const/4 v1, 0x1

    if-nez v0, :cond_6

    return v1

    .line 193
    :cond_6
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->filePath()Ljava/lang/String;

    move-result-object v0

    .line 194
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_1c

    new-instance v2, Ljava/io/File;

    invoke-direct {v2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/io/File;->isFile()Z

    move-result v0

    if-eqz v0, :cond_1c

    return v1

    .line 197
    :cond_1c
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->scriptText:Landroid/view/View;

    const-string v1, "Pick the main script with \"...\" first"

    invoke-static {v0, v1}, Lorg/vekendian/nexus/saf/SafMode;->text(Landroid/view/View;Ljava/lang/String;)V

    const/4 v0, 0x0

    return v0
.end method

.method public static documentPicked(Ljava/lang/String;)V
    .registers 4

    .line 177
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->scriptText:Landroid/view/View;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Script: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz p0, :cond_14

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_16

    :cond_14
    const-string p0, "(SAF document)"

    .line 178
    :cond_16
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    .line 177
    invoke-static {v0, p0}, Lorg/vekendian/nexus/saf/SafMode;->text(Landroid/view/View;Ljava/lang/String;)V

    return-void
.end method

.method private static dp(Landroid/view/View;I)I
    .registers 2

    .line 326
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p0

    iget p0, p0, Landroid/util/DisplayMetrics;->density:F

    int-to-float p1, p1

    mul-float p1, p1, p0

    const/high16 p0, 0x3f000000    # 0.5f

    add-float/2addr p1, p0

    float-to-int p0, p1

    return p0
.end method

.method private static filePath()Ljava/lang/String;
    .registers 2

    .line 264
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->fileField:Landroid/view/View;

    .line 265
    instance-of v1, v0, Landroid/widget/TextView;

    if-eqz v1, :cond_15

    .line 266
    check-cast v0, Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_15
    const-string v0, ""

    return-object v0
.end method

.method public static folderFailed(Ljava/lang/String;)V
    .registers 3

    const/4 v0, 0x0

    .line 155
    sput-object v0, Lorg/vekendian/nexus/saf/SafMode;->folderPath:Ljava/lang/String;

    .line 156
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->folderText:Landroid/view/View;

    if-eqz p0, :cond_d

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_f

    :cond_d
    const-string p0, "Pick a folder on local storage"

    :cond_f
    invoke-static {v0, p0}, Lorg/vekendian/nexus/saf/SafMode;->text(Landroid/view/View;Ljava/lang/String;)V

    return-void
.end method

.method public static folderPicked(Ljava/lang/String;)V
    .registers 1

    .line 147
    sput-object p0, Lorg/vekendian/nexus/saf/SafMode;->folderPath:Ljava/lang/String;

    .line 148
    sget-boolean p0, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    if-eqz p0, :cond_9

    .line 149
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->showFolder()V

    :cond_9
    return-void
.end method

.method public static install(Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V
    .registers 8

    if-nez p0, :cond_3

    return-void

    :cond_3
    const/4 v0, 0x0

    .line 97
    sput-boolean v0, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    const/4 v0, 0x0

    .line 98
    sput-object v0, Lorg/vekendian/nexus/saf/SafMode;->folderPath:Ljava/lang/String;

    .line 99
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    sput-object v1, Lorg/vekendian/nexus/saf/SafMode;->context:Landroid/content/Context;

    .line 101
    sput-object p0, Lorg/vekendian/nexus/saf/SafMode;->toggle:Landroid/view/View;

    .line 102
    sput-object p1, Lorg/vekendian/nexus/saf/SafMode;->label:Landroid/view/View;

    .line 103
    sput-object p2, Lorg/vekendian/nexus/saf/SafMode;->fileField:Landroid/view/View;

    .line 104
    sput-object p3, Lorg/vekendian/nexus/saf/SafMode;->folderButton:Landroid/view/View;

    .line 105
    sput-object p4, Lorg/vekendian/nexus/saf/SafMode;->folderText:Landroid/view/View;

    .line 106
    sput-object p5, Lorg/vekendian/nexus/saf/SafMode;->scriptText:Landroid/view/View;

    .line 107
    instance-of p4, p1, Landroid/widget/TextView;

    if-eqz p4, :cond_26

    .line 108
    check-cast p1, Landroid/widget/TextView;

    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object p1

    goto :goto_27

    :cond_26
    move-object p1, v0

    :goto_27
    sput-object p1, Lorg/vekendian/nexus/saf/SafMode;->labelText:Ljava/lang/CharSequence;

    .line 110
    sget-object p1, Lorg/vekendian/nexus/saf/SafMode;->LISTENER:Lorg/vekendian/nexus/saf/SafMode;

    invoke-virtual {p0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    if-eqz p3, :cond_33

    .line 112
    invoke-virtual {p3, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 114
    :cond_33
    invoke-static {p2, p3}, Lorg/vekendian/nexus/saf/SafMode;->siblingAfter(Landroid/view/View;Landroid/view/View;)Landroid/view/View;

    move-result-object p1

    sput-object p1, Lorg/vekendian/nexus/saf/SafMode;->browse:Landroid/view/View;

    .line 115
    sget-object p1, Lorg/vekendian/nexus/saf/SafMode;->browse:Landroid/view/View;

    if-eqz p1, :cond_47

    .line 116
    sget-object p1, Lorg/vekendian/nexus/saf/SafMode;->browse:Landroid/view/View;

    new-instance p3, Lorg/vekendian/nexus/saf/SafMode$Browse;

    invoke-direct {p3, v0}, Lorg/vekendian/nexus/saf/SafMode$Browse;-><init>(Lorg/vekendian/nexus/saf/SafMode$1;)V

    invoke-virtual {p1, p3}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 118
    :cond_47
    instance-of p1, p2, Landroid/widget/TextView;

    if-eqz p1, :cond_55

    .line 119
    check-cast p2, Landroid/widget/TextView;

    new-instance p1, Lorg/vekendian/nexus/saf/SafMode$Mirror;

    invoke-direct {p1, v0}, Lorg/vekendian/nexus/saf/SafMode$Mirror;-><init>(Lorg/vekendian/nexus/saf/SafMode$1;)V

    invoke-virtual {p2, p1}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 121
    :cond_55
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->placeAboveRow()V

    .line 122
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->applyMode()V

    .line 123
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/saf/Bold;->apply(Landroid/view/View;)V

    return-void
.end method

.method public static isOn()Z
    .registers 1

    .line 128
    sget-boolean v0, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    return v0
.end method

.method public static pick()V
    .registers 1

    const/4 v0, 0x0

    .line 133
    invoke-static {v0}, Lorg/vekendian/nexus/saf/SafMode;->start(Z)V

    return-void
.end method

.method public static pickFolder()V
    .registers 1

    const/4 v0, 0x1

    .line 138
    invoke-static {v0}, Lorg/vekendian/nexus/saf/SafMode;->start(Z)V

    return-void
.end method

.method private static placeAboveRow()V
    .registers 8

    .line 280
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->toggle:Landroid/view/View;

    .line 281
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->fileField:Landroid/view/View;

    if-eqz v0, :cond_8a

    if-nez v1, :cond_a

    goto/16 :goto_8a

    .line 285
    :cond_a
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    instance-of v2, v2, Landroid/view/View;

    if-eqz v2, :cond_19

    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    goto :goto_1a

    :cond_19
    const/4 v1, 0x0

    :goto_1a
    if-eqz v1, :cond_8a

    .line 286
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    instance-of v2, v2, Landroid/view/ViewGroup;

    if-nez v2, :cond_25

    goto :goto_8a

    .line 289
    :cond_25
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    check-cast v2, Landroid/view/ViewGroup;

    .line 290
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    if-ne v2, v3, :cond_32

    return-void

    .line 293
    :cond_32
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    instance-of v3, v3, Landroid/view/ViewGroup;

    if-eqz v3, :cond_43

    .line 294
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    check-cast v3, Landroid/view/ViewGroup;

    invoke-virtual {v3, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 296
    :cond_43
    invoke-virtual {v2, v1}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    move-result v1

    .line 297
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v4, -0x2

    invoke-direct {v3, v4, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/4 v4, 0x1

    .line 300
    iput v4, v3, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    const/16 v4, 0xa

    .line 301
    invoke-static {v0, v4}, Lorg/vekendian/nexus/saf/SafMode;->dp(Landroid/view/View;I)I

    move-result v4

    iput v4, v3, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    const/4 v4, 0x6

    .line 302
    invoke-static {v0, v4}, Lorg/vekendian/nexus/saf/SafMode;->dp(Landroid/view/View;I)I

    move-result v4

    iput v4, v3, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 303
    instance-of v4, v0, Landroid/widget/TextView;

    if-eqz v4, :cond_81

    .line 304
    move-object v4, v0

    check-cast v4, Landroid/widget/TextView;

    const/16 v5, 0x11

    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setGravity(I)V

    const/16 v4, 0x12

    .line 305
    invoke-static {v0, v4}, Lorg/vekendian/nexus/saf/SafMode;->dp(Landroid/view/View;I)I

    move-result v5

    const/4 v6, 0x4

    invoke-static {v0, v6}, Lorg/vekendian/nexus/saf/SafMode;->dp(Landroid/view/View;I)I

    move-result v7

    .line 306
    invoke-static {v0, v4}, Lorg/vekendian/nexus/saf/SafMode;->dp(Landroid/view/View;I)I

    move-result v4

    invoke-static {v0, v6}, Lorg/vekendian/nexus/saf/SafMode;->dp(Landroid/view/View;I)I

    move-result v6

    .line 305
    invoke-virtual {v0, v5, v7, v4, v6}, Landroid/view/View;->setPadding(IIII)V

    :cond_81
    if-gez v1, :cond_87

    .line 308
    invoke-virtual {v2}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v1

    :cond_87
    invoke-virtual {v2, v0, v1, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    :cond_8a
    :goto_8a
    return-void
.end method

.method public static scriptPicked(Ljava/lang/String;)V
    .registers 3

    .line 166
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->fileField:Landroid/view/View;

    .line 167
    instance-of v1, v0, Landroid/widget/TextView;

    if-eqz v1, :cond_13

    if-eqz p0, :cond_13

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_13

    .line 168
    check-cast v0, Landroid/widget/TextView;

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 170
    :cond_13
    sget-boolean p0, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    if-eqz p0, :cond_1a

    .line 171
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->showScript()V

    :cond_1a
    return-void
.end method

.method private static showFolder()V
    .registers 4

    .line 252
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->folderPath:Ljava/lang/String;

    .line 253
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->folderText:Landroid/view/View;

    if-eqz v0, :cond_1f

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_d

    goto :goto_1f

    .line 254
    :cond_d
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Folder: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_21

    :cond_1f
    :goto_1f
    const-string v0, "No folder selected"

    .line 253
    :goto_21
    invoke-static {v1, v0}, Lorg/vekendian/nexus/saf/SafMode;->text(Landroid/view/View;Ljava/lang/String;)V

    return-void
.end method

.method private static showScript()V
    .registers 4

    .line 258
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->filePath()Ljava/lang/String;

    move-result-object v0

    .line 259
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->scriptText:Landroid/view/View;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_f

    const-string v0, "No script selected"

    goto :goto_20

    .line 260
    :cond_f
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Script: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 259
    :goto_20
    invoke-static {v1, v0}, Lorg/vekendian/nexus/saf/SafMode;->text(Landroid/view/View;Ljava/lang/String;)V

    return-void
.end method

.method private static siblingAfter(Landroid/view/View;Landroid/view/View;)Landroid/view/View;
    .registers 5

    const/4 v0, 0x0

    if-eqz p1, :cond_29

    .line 313
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    instance-of v1, v1, Landroid/view/ViewGroup;

    if-nez v1, :cond_c

    goto :goto_29

    .line 316
    :cond_c
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    check-cast v1, Landroid/view/ViewGroup;

    .line 317
    invoke-virtual {v1, p1}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    move-result p1

    if-ltz p1, :cond_29

    add-int/lit8 p1, p1, 0x1

    .line 318
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v2

    if-lt p1, v2, :cond_21

    goto :goto_29

    .line 321
    :cond_21
    invoke-virtual {v1, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p1

    if-ne p1, p0, :cond_28

    goto :goto_29

    :cond_28
    move-object v0, p1

    :cond_29
    :goto_29
    return-object v0
.end method

.method private static start(Z)V
    .registers 4

    .line 202
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->context:Landroid/content/Context;

    if-nez v0, :cond_5

    return-void

    .line 207
    :cond_5
    :try_start_5
    new-instance v1, Landroid/content/Intent;

    invoke-direct {v1}, Landroid/content/Intent;-><init>()V

    const-string v2, "org.vekendian.nexus.ScriptPicker"

    .line 208
    invoke-virtual {v1, v0, v2}, Landroid/content/Intent;->setClassName(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    const-string v2, "nexus.saf.folder"

    .line 209
    invoke-virtual {v1, v2, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    const/high16 v2, 0x10000000

    .line 213
    invoke-virtual {v1, v2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 214
    invoke-virtual {v0, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_1c
    .catchall {:try_start_5 .. :try_end_1c} :catchall_1d

    goto :goto_48

    :catchall_1d
    move-exception v0

    const-string v1, "NexusSaf"

    const-string v2, "cannot start ScriptPicker"

    .line 218
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    if-eqz p0, :cond_2a

    .line 219
    sget-object p0, Lorg/vekendian/nexus/saf/SafMode;->folderText:Landroid/view/View;

    goto :goto_2c

    :cond_2a
    sget-object p0, Lorg/vekendian/nexus/saf/SafMode;->scriptText:Landroid/view/View;

    :goto_2c
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Cannot open the picker: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 220
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 219
    invoke-static {p0, v0}, Lorg/vekendian/nexus/saf/SafMode;->text(Landroid/view/View;Ljava/lang/String;)V

    :goto_48
    return-void
.end method

.method private static text(Landroid/view/View;Ljava/lang/String;)V
    .registers 3

    .line 337
    instance-of v0, p0, Landroid/widget/TextView;

    if-eqz v0, :cond_9

    .line 338
    check-cast p0, Landroid/widget/TextView;

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_9
    return-void
.end method

.method private static visible(Landroid/view/View;Z)V
    .registers 2

    if-eqz p0, :cond_b

    if-eqz p1, :cond_6

    const/4 p1, 0x0

    goto :goto_8

    :cond_6
    const/16 p1, 0x8

    .line 332
    :goto_8
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    :cond_b
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    if-eqz p1, :cond_a

    .line 225
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->folderButton:Landroid/view/View;

    if-ne p1, v0, :cond_a

    .line 226
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->pickFolder()V

    return-void

    .line 229
    :cond_a
    sget-boolean p1, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    xor-int/lit8 p1, p1, 0x1

    sput-boolean p1, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    .line 230
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->applyMode()V

    return-void
.end method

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
.field private static final GONE:Ljava/lang/String; = "The folder is gone: "

.field private static final LISTENER:Lorg/vekendian/nexus/saf/SafMode;

.field private static final NEED_FOLDER:Ljava/lang/String; = "Pick a folder on local storage first"

.field private static final NEED_PATH:Ljava/lang/String; = "That folder has no filesystem path; pick one on local storage"

.field private static final NEED_SCRIPT:Ljava/lang/String; = "Pick a script inside the folder with \"...\""

.field private static final NO_FOLDER:Ljava/lang/String; = "No folder selected"

.field private static final NO_SCRIPT:Ljava/lang/String; = "No script selected"

.field private static final OUTSIDE:Ljava/lang/String; = "Pick a script inside the selected folder"

.field private static final PICKER:Ljava/lang/String; = "org.vekendian.nexus.ScriptPicker"

.field private static volatile browse:Landroid/view/View; = null

.field private static volatile context:Landroid/content/Context; = null

.field private static volatile fileField:Landroid/view/View; = null

.field private static volatile folderButton:Landroid/view/View; = null

.field private static volatile folderDir:Ljava/lang/String; = null

.field private static volatile folderLabel:Ljava/lang/String; = null

.field private static volatile folderText:Landroid/view/View; = null

.field private static volatile normalText:Ljava/lang/String; = null

.field private static volatile on:Z = false

.field private static volatile picked:Ljava/lang/String;

.field private static volatile scriptText:Landroid/view/View;

.field private static volatile toggle:Landroid/view/View;


# direct methods
.method static constructor <clinit>()V
    .registers 1

    .line 101
    new-instance v0, Lorg/vekendian/nexus/saf/SafMode;

    invoke-direct {v0}, Lorg/vekendian/nexus/saf/SafMode;-><init>()V

    sput-object v0, Lorg/vekendian/nexus/saf/SafMode;->LISTENER:Lorg/vekendian/nexus/saf/SafMode;

    return-void
.end method

.method private constructor <init>()V
    .registers 1

    .line 103
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic access$200(Landroid/view/View;)V
    .registers 1

    .line 51
    invoke-static {p0}, Lorg/vekendian/nexus/saf/SafMode;->moveHelpIcon(Landroid/view/View;)V

    return-void
.end method

.method static synthetic access$300()Z
    .registers 1

    .line 51
    sget-boolean v0, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    return v0
.end method

.method static synthetic access$400()V
    .registers 0

    .line 51
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->browseFolder()V

    return-void
.end method

.method static synthetic access$500()Ljava/lang/String;
    .registers 1

    .line 51
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->folderDir:Ljava/lang/String;

    return-object v0
.end method

.method static synthetic access$602(Ljava/lang/String;)Ljava/lang/String;
    .registers 1

    .line 51
    sput-object p0, Lorg/vekendian/nexus/saf/SafMode;->picked:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic access$700()V
    .registers 0

    .line 51
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->showScript()V

    return-void
.end method

.method static synthetic access$800()Landroid/view/View;
    .registers 1

    .line 51
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->scriptText:Landroid/view/View;

    return-object v0
.end method

.method static synthetic access$900(Landroid/view/View;Ljava/lang/String;)V
    .registers 2

    .line 51
    invoke-static {p0, p1}, Lorg/vekendian/nexus/saf/SafMode;->text(Landroid/view/View;Ljava/lang/String;)V

    return-void
.end method

.method private static applyMode()V
    .registers 3

    .line 298
    sget-boolean v0, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    .line 299
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->folderButton:Landroid/view/View;

    invoke-static {v1, v0}, Lorg/vekendian/nexus/saf/SafMode;->visible(Landroid/view/View;Z)V

    .line 300
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->folderText:Landroid/view/View;

    invoke-static {v1, v0}, Lorg/vekendian/nexus/saf/SafMode;->visible(Landroid/view/View;Z)V

    .line 301
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->scriptText:Landroid/view/View;

    invoke-static {v1, v0}, Lorg/vekendian/nexus/saf/SafMode;->visible(Landroid/view/View;Z)V

    .line 302
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->fileField:Landroid/view/View;

    xor-int/lit8 v2, v0, 0x1

    invoke-static {v1, v2}, Lorg/vekendian/nexus/saf/SafMode;->visible(Landroid/view/View;Z)V

    .line 303
    invoke-static {v0}, Lorg/vekendian/nexus/saf/SafMode;->modeIcon(Z)V

    if-eqz v0, :cond_23

    .line 305
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->showFolder()V

    .line 306
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->showScript()V

    :cond_23
    return-void
.end method

.method public static beforeRun()Z
    .registers 3

    .line 200
    sget-boolean v0, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    const/4 v1, 0x1

    if-nez v0, :cond_6

    return v1

    .line 203
    :cond_6
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->picked:Ljava/lang/String;

    if-eqz v0, :cond_24

    .line 204
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_24

    sget-object v2, Lorg/vekendian/nexus/saf/SafMode;->folderDir:Ljava/lang/String;

    .line 205
    invoke-static {v0, v2}, Lorg/vekendian/nexus/saf/SafBrowse;->under(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_24

    new-instance v2, Ljava/io/File;

    invoke-direct {v2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 206
    invoke-virtual {v2}, Ljava/io/File;->isFile()Z

    move-result v0

    if-eqz v0, :cond_24

    return v1

    .line 209
    :cond_24
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->folderDir:Ljava/lang/String;

    if-nez v0, :cond_37

    .line 210
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->scriptText:Landroid/view/View;

    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->folderLabel:Ljava/lang/String;

    if-nez v1, :cond_31

    const-string v1, "Pick a folder on local storage first"

    goto :goto_33

    :cond_31
    const-string v1, "That folder has no filesystem path; pick one on local storage"

    :goto_33
    invoke-static {v0, v1}, Lorg/vekendian/nexus/saf/SafMode;->text(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_3e

    .line 212
    :cond_37
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->scriptText:Landroid/view/View;

    const-string v1, "Pick a script inside the folder with \"...\""

    invoke-static {v0, v1}, Lorg/vekendian/nexus/saf/SafMode;->text(Landroid/view/View;Ljava/lang/String;)V

    :goto_3e
    const/4 v0, 0x0

    return v0
.end method

.method private static browseFolder()V
    .registers 4

    .line 222
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->folderDir:Ljava/lang/String;

    if-eqz v0, :cond_43

    .line 223
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_b

    goto :goto_43

    .line 227
    :cond_b
    new-instance v1, Ljava/io/File;

    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 228
    invoke-virtual {v1}, Ljava/io/File;->isDirectory()Z

    move-result v1

    if-nez v1, :cond_2d

    .line 229
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->scriptText:Landroid/view/View;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "The folder is gone: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Lorg/vekendian/nexus/saf/SafMode;->text(Landroid/view/View;Ljava/lang/String;)V

    return-void

    :cond_2d
    const/4 v1, 0x0

    .line 232
    sput-object v1, Lorg/vekendian/nexus/saf/SafMode;->picked:Ljava/lang/String;

    .line 233
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->showScript()V

    .line 236
    invoke-static {v0}, Lorg/vekendian/nexus/saf/SafMode;->setField(Ljava/lang/String;)V

    .line 237
    invoke-static {v0}, Lorg/vekendian/nexus/saf/SafBrowse;->enter(Ljava/lang/String;)V

    .line 238
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->browse:Landroid/view/View;

    if-eqz v0, :cond_42

    .line 239
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->browse:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->performClick()Z

    :cond_42
    return-void

    .line 224
    :cond_43
    :goto_43
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->scriptText:Landroid/view/View;

    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->folderLabel:Ljava/lang/String;

    if-nez v1, :cond_4c

    const-string v1, "Pick a folder on local storage first"

    goto :goto_4e

    :cond_4c
    const-string v1, "That folder has no filesystem path; pick one on local storage"

    :goto_4e
    invoke-static {v0, v1}, Lorg/vekendian/nexus/saf/SafMode;->text(Landroid/view/View;Ljava/lang/String;)V

    return-void
.end method

.method private static clearBrowseText(Landroid/view/View;)V
    .registers 4

    .line 495
    instance-of v0, p0, Landroid/widget/TextView;

    if-eqz v0, :cond_c

    .line 496
    move-object v0, p0

    check-cast v0, Landroid/widget/TextView;

    const-string v1, ""

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 499
    :cond_c
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "nexus_str_saf_browse"

    const-string v2, "Browse for a script"

    invoke-static {v0, v1, v2}, Lorg/vekendian/nexus/saf/SafMode;->label(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    return-void
.end method

.method private static detach(Landroid/view/View;)V
    .registers 2

    if-eqz p0, :cond_13

    .line 484
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v0, v0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_13

    .line 485
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    invoke-virtual {v0, p0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_13
    return-void
.end method

.method private static dp(Landroid/view/View;I)I
    .registers 2

    .line 518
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

    .line 379
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->fileField:Landroid/view/View;

    .line 380
    instance-of v1, v0, Landroid/widget/TextView;

    if-eqz v1, :cond_15

    .line 381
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

.method private static findHelpIcon(Landroid/view/View;)Landroid/view/View;
    .registers 6

    const/4 v0, 0x0

    if-nez p0, :cond_4

    return-object v0

    .line 473
    :cond_4
    :try_start_4
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    .line 474
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const-string v3, "examples"

    const-string v4, "id"

    .line 475
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    .line 474
    invoke-virtual {v2, v3, v4, v1}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v1
    :try_end_18
    .catchall {:try_start_4 .. :try_end_18} :catchall_19

    goto :goto_1a

    :catchall_19
    const/4 v1, 0x0

    :goto_1a
    if-nez v1, :cond_1d

    goto :goto_21

    .line 479
    :cond_1d
    invoke-virtual {p0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    :goto_21
    return-object v0
.end method

.method public static folderFailed(Ljava/lang/String;)V
    .registers 3

    const/4 v0, 0x0

    .line 186
    sput-object v0, Lorg/vekendian/nexus/saf/SafMode;->folderLabel:Ljava/lang/String;

    .line 187
    sput-object v0, Lorg/vekendian/nexus/saf/SafMode;->folderDir:Ljava/lang/String;

    .line 188
    sput-object v0, Lorg/vekendian/nexus/saf/SafMode;->picked:Ljava/lang/String;

    .line 189
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->folderText:Landroid/view/View;

    if-eqz p0, :cond_11

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_13

    :cond_11
    const-string p0, "Cannot read the picked folder"

    :cond_13
    invoke-static {v0, p0}, Lorg/vekendian/nexus/saf/SafMode;->text(Landroid/view/View;Ljava/lang/String;)V

    return-void
.end method

.method public static folderPicked(Ljava/lang/String;Ljava/lang/String;)V
    .registers 2

    .line 175
    sput-object p0, Lorg/vekendian/nexus/saf/SafMode;->folderLabel:Ljava/lang/String;

    .line 176
    sput-object p1, Lorg/vekendian/nexus/saf/SafMode;->folderDir:Ljava/lang/String;

    const/4 p0, 0x0

    .line 177
    sput-object p0, Lorg/vekendian/nexus/saf/SafMode;->picked:Ljava/lang/String;

    .line 178
    sget-boolean p0, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    if-eqz p0, :cond_11

    .line 179
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->showFolder()V

    .line 180
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->showScript()V

    :cond_11
    return-void
.end method

.method public static install(Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V
    .registers 6

    if-nez p0, :cond_3

    return-void

    .line 126
    :cond_3
    invoke-static {}, Lorg/vekendian/nexus/saf/SafBrowse;->leave()V

    .line 127
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    sput-object p1, Lorg/vekendian/nexus/saf/SafMode;->context:Landroid/content/Context;

    .line 129
    sput-object p0, Lorg/vekendian/nexus/saf/SafMode;->toggle:Landroid/view/View;

    .line 130
    sput-object p2, Lorg/vekendian/nexus/saf/SafMode;->fileField:Landroid/view/View;

    .line 131
    sput-object p3, Lorg/vekendian/nexus/saf/SafMode;->folderButton:Landroid/view/View;

    .line 132
    sput-object p4, Lorg/vekendian/nexus/saf/SafMode;->folderText:Landroid/view/View;

    .line 133
    sput-object p5, Lorg/vekendian/nexus/saf/SafMode;->scriptText:Landroid/view/View;

    .line 134
    sget-boolean p1, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    if-nez p1, :cond_20

    .line 135
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->filePath()Ljava/lang/String;

    move-result-object p1

    sput-object p1, Lorg/vekendian/nexus/saf/SafMode;->normalText:Ljava/lang/String;

    .line 138
    :cond_20
    sget-object p1, Lorg/vekendian/nexus/saf/SafMode;->LISTENER:Lorg/vekendian/nexus/saf/SafMode;

    invoke-virtual {p0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    if-eqz p3, :cond_2a

    .line 140
    invoke-virtual {p3, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 142
    :cond_2a
    invoke-static {p2, p3}, Lorg/vekendian/nexus/saf/SafMode;->siblingAfter(Landroid/view/View;Landroid/view/View;)Landroid/view/View;

    move-result-object p1

    sput-object p1, Lorg/vekendian/nexus/saf/SafMode;->browse:Landroid/view/View;

    .line 143
    sget-object p1, Lorg/vekendian/nexus/saf/SafMode;->browse:Landroid/view/View;

    const/4 p3, 0x0

    if-eqz p1, :cond_44

    .line 144
    sget-object p1, Lorg/vekendian/nexus/saf/SafMode;->browse:Landroid/view/View;

    new-instance p4, Lorg/vekendian/nexus/saf/SafMode$Browse;

    invoke-direct {p4, p3}, Lorg/vekendian/nexus/saf/SafMode$Browse;-><init>(Lorg/vekendian/nexus/saf/SafMode$1;)V

    invoke-virtual {p1, p4}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 145
    sget-object p1, Lorg/vekendian/nexus/saf/SafMode;->browse:Landroid/view/View;

    invoke-static {p1}, Lorg/vekendian/nexus/saf/SafMode;->clearBrowseText(Landroid/view/View;)V

    .line 147
    :cond_44
    instance-of p1, p2, Landroid/widget/TextView;

    if-eqz p1, :cond_52

    .line 148
    check-cast p2, Landroid/widget/TextView;

    new-instance p1, Lorg/vekendian/nexus/saf/SafMode$Mirror;

    invoke-direct {p1, p3}, Lorg/vekendian/nexus/saf/SafMode$Mirror;-><init>(Lorg/vekendian/nexus/saf/SafMode$1;)V

    invoke-virtual {p2, p1}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 150
    :cond_52
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->placeModeButton()V

    .line 151
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->placeHelpButton()V

    .line 152
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->applyMode()V

    .line 153
    sget-boolean p1, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    if-eqz p1, :cond_62

    .line 154
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->restoreSafField()V

    .line 156
    :cond_62
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/saf/Bold;->apply(Landroid/view/View;)V

    return-void
.end method

.method public static isOn()Z
    .registers 1

    .line 161
    sget-boolean v0, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    return v0
.end method

.method private static label(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .registers 6

    .line 347
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const-string v1, "string"

    .line 348
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    .line 347
    invoke-virtual {v0, p1, v1, v2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-eqz p1, :cond_15

    .line 350
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p0
    :try_end_14
    .catchall {:try_start_0 .. :try_end_14} :catchall_15

    return-object p0

    :catchall_15
    :cond_15
    return-object p2
.end method

.method private static modeIcon(Z)V
    .registers 6

    .line 317
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->toggle:Landroid/view/View;

    if-nez v0, :cond_5

    return-void

    .line 323
    :cond_5
    :try_start_5
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    .line 324
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    if-eqz p0, :cond_12

    const-string v3, "nexus_bg_mode_saf"

    goto :goto_14

    :cond_12
    const-string v3, "nexus_bg_mode_normal"

    :goto_14
    const-string v4, "drawable"

    .line 326
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    .line 324
    invoke-virtual {v2, v3, v4, v1}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v1
    :try_end_1e
    .catchall {:try_start_5 .. :try_end_1e} :catchall_1f

    goto :goto_20

    :catchall_1f
    const/4 v1, 0x0

    :goto_20
    if-eqz v1, :cond_2a

    .line 331
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundResource(I)V

    .line 334
    :try_start_25
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->tintModeButton(Landroid/view/View;)V
    :try_end_28
    .catchall {:try_start_25 .. :try_end_28} :catchall_29

    goto :goto_2a

    :catchall_29
    nop

    .line 340
    :cond_2a
    :goto_2a
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    if-eqz p0, :cond_33

    const-string v2, "nexus_str_saf_mode_saf"

    goto :goto_35

    :cond_33
    const-string v2, "nexus_str_saf_mode_normal"

    :goto_35
    if-eqz p0, :cond_3a

    const-string p0, "SAF mode"

    goto :goto_3c

    :cond_3a
    const-string p0, "Normal mode"

    .line 341
    :goto_3c
    invoke-static {v1, v2, p0}, Lorg/vekendian/nexus/saf/SafMode;->label(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    return-void
.end method

.method private static moveHelpIcon(Landroid/view/View;)V
    .registers 5

    .line 445
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/saf/SafMode;->findHelpIcon(Landroid/view/View;)Landroid/view/View;

    move-result-object v0

    .line 446
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object p0

    const v1, 0x1020019

    invoke-virtual {p0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    if-eqz v0, :cond_47

    if-eqz p0, :cond_47

    .line 448
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    instance-of v1, v1, Landroid/view/ViewGroup;

    if-nez v1, :cond_20

    goto :goto_47

    .line 451
    :cond_20
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p0

    check-cast p0, Landroid/view/ViewGroup;

    .line 452
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    if-ne v1, p0, :cond_2d

    return-void

    .line 455
    :cond_2d
    invoke-static {v0}, Lorg/vekendian/nexus/saf/SafMode;->detach(Landroid/view/View;)V

    .line 456
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v2, 0x30

    .line 457
    invoke-static {v0, v2}, Lorg/vekendian/nexus/saf/SafMode;->dp(Landroid/view/View;I)I

    move-result v3

    invoke-static {v0, v2}, Lorg/vekendian/nexus/saf/SafMode;->dp(Landroid/view/View;I)I

    move-result v2

    invoke-direct {v1, v3, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/16 v2, 0x10

    .line 458
    iput v2, v1, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    const/4 v2, 0x0

    .line 459
    invoke-virtual {p0, v0, v2, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    :cond_47
    :goto_47
    return-void
.end method

.method public static pickFolder()V
    .registers 0

    .line 166
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->start()V

    return-void
.end method

.method private static placeHelpButton()V
    .registers 2

    .line 433
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->toggle:Landroid/view/View;

    if-nez v0, :cond_5

    return-void

    .line 437
    :cond_5
    new-instance v1, Lorg/vekendian/nexus/saf/SafMode$1;

    invoke-direct {v1, v0}, Lorg/vekendian/nexus/saf/SafMode$1;-><init>(Landroid/view/View;)V

    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method private static placeModeButton()V
    .registers 5

    .line 402
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->toggle:Landroid/view/View;

    .line 403
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->fileField:Landroid/view/View;

    if-eqz v0, :cond_46

    if-nez v1, :cond_9

    goto :goto_46

    .line 407
    :cond_9
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    instance-of v2, v2, Landroid/view/ViewGroup;

    if-nez v2, :cond_12

    return-void

    .line 410
    :cond_12
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    check-cast v1, Landroid/view/ViewGroup;

    .line 411
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    if-ne v2, v1, :cond_25

    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    move-result v2

    if-nez v2, :cond_25

    return-void

    .line 414
    :cond_25
    invoke-static {v0}, Lorg/vekendian/nexus/saf/SafMode;->detach(Landroid/view/View;)V

    .line 415
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v3, 0x30

    .line 416
    invoke-static {v0, v3}, Lorg/vekendian/nexus/saf/SafMode;->dp(Landroid/view/View;I)I

    move-result v4

    invoke-static {v0, v3}, Lorg/vekendian/nexus/saf/SafMode;->dp(Landroid/view/View;I)I

    move-result v3

    invoke-direct {v2, v4, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/16 v3, 0x10

    .line 417
    iput v3, v2, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    const/4 v3, 0x6

    .line 418
    invoke-static {v0, v3}, Lorg/vekendian/nexus/saf/SafMode;->dp(Landroid/view/View;I)I

    move-result v3

    iput v3, v2, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    const/4 v3, 0x0

    .line 419
    invoke-virtual {v1, v0, v3, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    :cond_46
    :goto_46
    return-void
.end method

.method private static restoreSafField()V
    .registers 2

    .line 289
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->picked:Ljava/lang/String;

    if-eqz v0, :cond_a

    .line 290
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_c

    .line 291
    :cond_a
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->folderDir:Ljava/lang/String;

    :cond_c
    if-nez v0, :cond_10

    const-string v0, ""

    .line 293
    :cond_10
    invoke-static {v0}, Lorg/vekendian/nexus/saf/SafMode;->setField(Ljava/lang/String;)V

    return-void
.end method

.method private static setField(Ljava/lang/String;)V
    .registers 3

    .line 387
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->fileField:Landroid/view/View;

    .line 388
    instance-of v1, v0, Landroid/widget/TextView;

    if-eqz v1, :cond_f

    .line 389
    check-cast v0, Landroid/widget/TextView;

    if-nez p0, :cond_c

    const-string p0, ""

    :cond_c
    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_f
    return-void
.end method

.method private static showFolder()V
    .registers 5

    .line 359
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->folderLabel:Ljava/lang/String;

    if-eqz v0, :cond_54

    .line 360
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_b

    goto :goto_54

    .line 364
    :cond_b
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->folderDir:Ljava/lang/String;

    const-string v2, "Folder: "

    if-eqz v1, :cond_3a

    .line 365
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_18

    goto :goto_3a

    .line 368
    :cond_18
    sget-object v3, Lorg/vekendian/nexus/saf/SafMode;->folderText:Landroid/view/View;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "  ("

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v3, v0}, Lorg/vekendian/nexus/saf/SafMode;->text(Landroid/view/View;Ljava/lang/String;)V

    goto :goto_53

    .line 366
    :cond_3a
    :goto_3a
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->folderText:Landroid/view/View;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "  (no filesystem path)"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Lorg/vekendian/nexus/saf/SafMode;->text(Landroid/view/View;Ljava/lang/String;)V

    :goto_53
    return-void

    .line 361
    :cond_54
    :goto_54
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->folderText:Landroid/view/View;

    const-string v1, "No folder selected"

    invoke-static {v0, v1}, Lorg/vekendian/nexus/saf/SafMode;->text(Landroid/view/View;Ljava/lang/String;)V

    return-void
.end method

.method private static showScript()V
    .registers 4

    .line 373
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->picked:Ljava/lang/String;

    .line 374
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->scriptText:Landroid/view/View;

    if-eqz v0, :cond_1f

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_d

    goto :goto_1f

    .line 375
    :cond_d
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Script: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_21

    :cond_1f
    :goto_1f
    const-string v0, "No script selected"

    .line 374
    :goto_21
    invoke-static {v1, v0}, Lorg/vekendian/nexus/saf/SafMode;->text(Landroid/view/View;Ljava/lang/String;)V

    return-void
.end method

.method private static siblingAfter(Landroid/view/View;Landroid/view/View;)Landroid/view/View;
    .registers 5

    const/4 v0, 0x0

    if-eqz p1, :cond_29

    .line 505
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    instance-of v1, v1, Landroid/view/ViewGroup;

    if-nez v1, :cond_c

    goto :goto_29

    .line 508
    :cond_c
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    check-cast v1, Landroid/view/ViewGroup;

    .line 509
    invoke-virtual {v1, p1}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    move-result p1

    if-ltz p1, :cond_29

    add-int/lit8 p1, p1, 0x1

    .line 510
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v2

    if-lt p1, v2, :cond_21

    goto :goto_29

    .line 513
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

.method private static start()V
    .registers 4

    .line 244
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->context:Landroid/content/Context;

    if-nez v0, :cond_5

    return-void

    .line 249
    :cond_5
    :try_start_5
    new-instance v1, Landroid/content/Intent;

    invoke-direct {v1}, Landroid/content/Intent;-><init>()V

    const-string v2, "org.vekendian.nexus.ScriptPicker"

    .line 250
    invoke-virtual {v1, v0, v2}, Landroid/content/Intent;->setClassName(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    const/high16 v2, 0x10000000

    .line 254
    invoke-virtual {v1, v2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 255
    invoke-virtual {v0, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_17
    .catchall {:try_start_5 .. :try_end_17} :catchall_18

    goto :goto_3e

    :catchall_18
    move-exception v0

    const-string v1, "NexusSaf"

    const-string v2, "cannot start ScriptPicker"

    .line 259
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 260
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->folderText:Landroid/view/View;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Cannot open the picker: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 261
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 260
    invoke-static {v1, v0}, Lorg/vekendian/nexus/saf/SafMode;->text(Landroid/view/View;Ljava/lang/String;)V

    :goto_3e
    return-void
.end method

.method private static text(Landroid/view/View;Ljava/lang/String;)V
    .registers 3

    .line 529
    instance-of v0, p0, Landroid/widget/TextView;

    if-eqz v0, :cond_9

    .line 530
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

    .line 524
    :goto_8
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    :cond_b
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    if-eqz p1, :cond_a

    .line 266
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->folderButton:Landroid/view/View;

    if-ne p1, v0, :cond_a

    .line 267
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->pickFolder()V

    return-void

    .line 270
    :cond_a
    sget-boolean p1, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    if-nez p1, :cond_18

    .line 271
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->filePath()Ljava/lang/String;

    move-result-object p1

    sput-object p1, Lorg/vekendian/nexus/saf/SafMode;->normalText:Ljava/lang/String;

    const/4 p1, 0x1

    .line 272
    sput-boolean p1, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    goto :goto_20

    :cond_18
    const/4 p1, 0x0

    .line 274
    sput-boolean p1, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    .line 275
    sget-object p1, Lorg/vekendian/nexus/saf/SafMode;->normalText:Ljava/lang/String;

    invoke-static {p1}, Lorg/vekendian/nexus/saf/SafMode;->setField(Ljava/lang/String;)V

    .line 277
    :goto_20
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->applyMode()V

    .line 278
    sget-boolean p1, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    if-eqz p1, :cond_2a

    .line 279
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->restoreSafField()V

    :cond_2a
    return-void
.end method

.class public final Lorg/vekendian/nexus/saf/SafMode;
.super Ljava/lang/Object;
.source "SafMode.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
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

    .line 79
    new-instance v0, Lorg/vekendian/nexus/saf/SafMode;

    invoke-direct {v0}, Lorg/vekendian/nexus/saf/SafMode;-><init>()V

    sput-object v0, Lorg/vekendian/nexus/saf/SafMode;->LISTENER:Lorg/vekendian/nexus/saf/SafMode;

    return-void
.end method

.method private constructor <init>()V
    .registers 1

    .line 81
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic access$100()Z
    .registers 1

    .line 42
    sget-boolean v0, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    return v0
.end method

.method static synthetic access$200()V
    .registers 0

    .line 42
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->showScript()V

    return-void
.end method

.method private static applyMode()V
    .registers 3

    .line 198
    sget-boolean v0, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    .line 199
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->folderButton:Landroid/view/View;

    invoke-static {v1, v0}, Lorg/vekendian/nexus/saf/SafMode;->visible(Landroid/view/View;Z)V

    .line 200
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->folderText:Landroid/view/View;

    invoke-static {v1, v0}, Lorg/vekendian/nexus/saf/SafMode;->visible(Landroid/view/View;Z)V

    .line 201
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->scriptText:Landroid/view/View;

    invoke-static {v1, v0}, Lorg/vekendian/nexus/saf/SafMode;->visible(Landroid/view/View;Z)V

    .line 202
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->fileField:Landroid/view/View;

    xor-int/lit8 v2, v0, 0x1

    invoke-static {v1, v2}, Lorg/vekendian/nexus/saf/SafMode;->visible(Landroid/view/View;Z)V

    .line 203
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->label:Landroid/view/View;

    instance-of v1, v1, Landroid/widget/TextView;

    if-eqz v1, :cond_33

    .line 204
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->label:Landroid/view/View;

    check-cast v1, Landroid/widget/TextView;

    if-eqz v0, :cond_27

    const-string v2, "Folder:"

    goto :goto_30

    .line 205
    :cond_27
    sget-object v2, Lorg/vekendian/nexus/saf/SafMode;->labelText:Ljava/lang/CharSequence;

    if-eqz v2, :cond_2e

    sget-object v2, Lorg/vekendian/nexus/saf/SafMode;->labelText:Ljava/lang/CharSequence;

    goto :goto_30

    :cond_2e
    const-string v2, "File:"

    .line 204
    :goto_30
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_33
    if-eqz v0, :cond_3b

    .line 208
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->showFolder()V

    .line 209
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->showScript()V

    :cond_3b
    return-void
.end method

.method public static beforeRun()Z
    .registers 3

    .line 155
    sget-boolean v0, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    const/4 v1, 0x1

    if-nez v0, :cond_6

    return v1

    .line 158
    :cond_6
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->filePath()Ljava/lang/String;

    move-result-object v0

    .line 159
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_1c

    new-instance v2, Ljava/io/File;

    invoke-direct {v2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/io/File;->isFile()Z

    move-result v0

    if-eqz v0, :cond_1c

    return v1

    :cond_1c
    const-string v0, "Pick the main script with \"...\" first"

    .line 162
    invoke-static {v0, v1}, Lorg/vekendian/nexus/saf/SafMode;->toast(Ljava/lang/String;Z)V

    const/4 v0, 0x0

    return v0
.end method

.method private static filePath()Ljava/lang/String;
    .registers 2

    .line 226
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->fileField:Landroid/view/View;

    .line 227
    instance-of v1, v0, Landroid/widget/TextView;

    if-eqz v1, :cond_15

    .line 228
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

.method public static folderPicked(Ljava/lang/String;)V
    .registers 1

    .line 140
    sput-object p0, Lorg/vekendian/nexus/saf/SafMode;->folderPath:Ljava/lang/String;

    .line 141
    sget-boolean p0, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    if-eqz p0, :cond_9

    .line 142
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

    .line 96
    sput-boolean v0, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    const/4 v0, 0x0

    .line 97
    sput-object v0, Lorg/vekendian/nexus/saf/SafMode;->folderPath:Ljava/lang/String;

    .line 98
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    sput-object v1, Lorg/vekendian/nexus/saf/SafMode;->context:Landroid/content/Context;

    .line 100
    sput-object p0, Lorg/vekendian/nexus/saf/SafMode;->toggle:Landroid/view/View;

    .line 101
    sput-object p1, Lorg/vekendian/nexus/saf/SafMode;->label:Landroid/view/View;

    .line 102
    sput-object p2, Lorg/vekendian/nexus/saf/SafMode;->fileField:Landroid/view/View;

    .line 103
    sput-object p3, Lorg/vekendian/nexus/saf/SafMode;->folderButton:Landroid/view/View;

    .line 104
    sput-object p4, Lorg/vekendian/nexus/saf/SafMode;->folderText:Landroid/view/View;

    .line 105
    sput-object p5, Lorg/vekendian/nexus/saf/SafMode;->scriptText:Landroid/view/View;

    .line 106
    instance-of p4, p1, Landroid/widget/TextView;

    if-eqz p4, :cond_26

    .line 107
    check-cast p1, Landroid/widget/TextView;

    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object p1

    goto :goto_27

    :cond_26
    move-object p1, v0

    :goto_27
    sput-object p1, Lorg/vekendian/nexus/saf/SafMode;->labelText:Ljava/lang/CharSequence;

    .line 109
    sget-object p1, Lorg/vekendian/nexus/saf/SafMode;->LISTENER:Lorg/vekendian/nexus/saf/SafMode;

    invoke-virtual {p0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    if-eqz p3, :cond_33

    .line 111
    invoke-virtual {p3, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 113
    :cond_33
    instance-of p0, p2, Landroid/widget/TextView;

    if-eqz p0, :cond_41

    .line 114
    check-cast p2, Landroid/widget/TextView;

    new-instance p0, Lorg/vekendian/nexus/saf/SafMode$Mirror;

    invoke-direct {p0, v0}, Lorg/vekendian/nexus/saf/SafMode$Mirror;-><init>(Lorg/vekendian/nexus/saf/SafMode$1;)V

    invoke-virtual {p2, p0}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 116
    :cond_41
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->applyMode()V

    return-void
.end method

.method public static isOn()Z
    .registers 1

    .line 121
    sget-boolean v0, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    return v0
.end method

.method public static pick()V
    .registers 1

    const/4 v0, 0x0

    .line 126
    invoke-static {v0}, Lorg/vekendian/nexus/saf/SafMode;->start(Z)V

    return-void
.end method

.method public static pickFolder()V
    .registers 1

    const/4 v0, 0x1

    .line 131
    invoke-static {v0}, Lorg/vekendian/nexus/saf/SafMode;->start(Z)V

    return-void
.end method

.method private static showFolder()V
    .registers 4

    .line 214
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->folderPath:Ljava/lang/String;

    .line 215
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->folderText:Landroid/view/View;

    if-eqz v0, :cond_1f

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_d

    goto :goto_1f

    .line 216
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

    .line 215
    :goto_21
    invoke-static {v1, v0}, Lorg/vekendian/nexus/saf/SafMode;->text(Landroid/view/View;Ljava/lang/String;)V

    return-void
.end method

.method private static showScript()V
    .registers 4

    .line 220
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->filePath()Ljava/lang/String;

    move-result-object v0

    .line 221
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->scriptText:Landroid/view/View;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_f

    const-string v0, "No script selected"

    goto :goto_20

    .line 222
    :cond_f
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Script: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 221
    :goto_20
    invoke-static {v1, v0}, Lorg/vekendian/nexus/saf/SafMode;->text(Landroid/view/View;Ljava/lang/String;)V

    return-void
.end method

.method private static start(Z)V
    .registers 4

    .line 167
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->context:Landroid/content/Context;

    if-nez v0, :cond_5

    return-void

    .line 172
    :cond_5
    :try_start_5
    new-instance v1, Landroid/content/Intent;

    invoke-direct {v1}, Landroid/content/Intent;-><init>()V

    const-string v2, "org.vekendian.nexus.ScriptPicker"

    .line 173
    invoke-virtual {v1, v0, v2}, Landroid/content/Intent;->setClassName(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    const-string v2, "nexus.saf.folder"

    .line 174
    invoke-virtual {v1, v2, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    const/high16 p0, 0x10000000

    .line 178
    invoke-virtual {v1, p0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 179
    invoke-virtual {v0, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_1c
    .catchall {:try_start_5 .. :try_end_1c} :catchall_1d

    goto :goto_25

    :catchall_1d
    move-exception p0

    const-string v0, "NexusSaf"

    const-string v1, "cannot start ScriptPicker"

    .line 183
    invoke-static {v0, v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_25
    return-void
.end method

.method private static text(Landroid/view/View;Ljava/lang/String;)V
    .registers 3

    .line 240
    instance-of v0, p0, Landroid/widget/TextView;

    if-eqz v0, :cond_9

    .line 241
    check-cast p0, Landroid/widget/TextView;

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_9
    return-void
.end method

.method private static toast(Ljava/lang/String;Z)V
    .registers 3

    .line 246
    sget-object p1, Lorg/vekendian/nexus/saf/SafMode;->context:Landroid/content/Context;

    if-eqz p1, :cond_c

    const/4 v0, 0x1

    .line 248
    invoke-static {p1, p0, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p0

    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    :cond_c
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

    .line 235
    :goto_8
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    :cond_b
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    if-eqz p1, :cond_a

    .line 188
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->folderButton:Landroid/view/View;

    if-ne p1, v0, :cond_a

    .line 189
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->pickFolder()V

    return-void

    .line 192
    :cond_a
    sget-boolean p1, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    xor-int/lit8 p1, p1, 0x1

    sput-boolean p1, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    .line 193
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->applyMode()V

    return-void
.end method

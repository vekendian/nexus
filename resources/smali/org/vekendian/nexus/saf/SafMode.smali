.class public final Lorg/vekendian/nexus/saf/SafMode;
.super Ljava/lang/Object;
.source "SafMode.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# static fields
.field static final EXTRA_FOLDER:Ljava/lang/String; = "nexus.saf.folder"

.field private static final FOLDER:Ljava/lang/String; = "DIR"

.field private static final LISTENER:Lorg/vekendian/nexus/saf/SafMode;

.field private static final NORMAL:Ljava/lang/String; = "Normal Mode"

.field private static final PICKER:Ljava/lang/String; = "org.vekendian.nexus.ScriptPicker"

.field private static final SAF:Ljava/lang/String; = "SAF Mode"

.field private static volatile context:Landroid/content/Context; = null

.field private static volatile on:Z = false

.field private static volatile selector:Landroid/view/View;

.field private static volatile selectorDescription:Ljava/lang/CharSequence;

.field private static volatile selectorOriginal:Landroid/view/View$OnClickListener;

.field private static volatile selectorText:Ljava/lang/CharSequence;


# direct methods
.method static constructor <clinit>()V
    .registers 1

    .line 66
    new-instance v0, Lorg/vekendian/nexus/saf/SafMode;

    invoke-direct {v0}, Lorg/vekendian/nexus/saf/SafMode;-><init>()V

    sput-object v0, Lorg/vekendian/nexus/saf/SafMode;->LISTENER:Lorg/vekendian/nexus/saf/SafMode;

    return-void
.end method

.method private constructor <init>()V
    .registers 1

    .line 68
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static applySelector()V
    .registers 3

    .line 153
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->selector:Landroid/view/View;

    if-nez v0, :cond_5

    return-void

    .line 157
    :cond_5
    sget-boolean v1, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    if-eqz v1, :cond_1d

    .line 158
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->LISTENER:Lorg/vekendian/nexus/saf/SafMode;

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const-string v1, "DIR"

    .line 159
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 160
    instance-of v2, v0, Landroid/widget/TextView;

    if-eqz v2, :cond_1c

    .line 161
    check-cast v0, Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1c
    return-void

    .line 165
    :cond_1d
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->selectorOriginal:Landroid/view/View$OnClickListener;

    if-eqz v1, :cond_26

    .line 166
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->selectorOriginal:Landroid/view/View$OnClickListener;

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 168
    :cond_26
    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->selectorDescription:Ljava/lang/CharSequence;

    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 169
    instance-of v1, v0, Landroid/widget/TextView;

    if-eqz v1, :cond_3a

    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->selectorText:Ljava/lang/CharSequence;

    if-eqz v1, :cond_3a

    .line 170
    check-cast v0, Landroid/widget/TextView;

    sget-object v1, Lorg/vekendian/nexus/saf/SafMode;->selectorText:Ljava/lang/CharSequence;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_3a
    return-void
.end method

.method public static install(Landroid/view/View;Landroid/view/View;)V
    .registers 3

    if-nez p0, :cond_3

    return-void

    :cond_3
    const/4 v0, 0x0

    .line 82
    sput-boolean v0, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    .line 83
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    sput-object v0, Lorg/vekendian/nexus/saf/SafMode;->context:Landroid/content/Context;

    .line 84
    invoke-static {p0}, Lorg/vekendian/nexus/saf/SafMode;->label(Landroid/view/View;)V

    .line 85
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->LISTENER:Lorg/vekendian/nexus/saf/SafMode;

    invoke-virtual {p0, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 87
    sput-object p1, Lorg/vekendian/nexus/saf/SafMode;->selector:Landroid/view/View;

    if-eqz p1, :cond_39

    .line 89
    instance-of p0, p1, Landroid/view/View$OnClickListener;

    if-eqz p0, :cond_20

    .line 90
    move-object p0, p1

    check-cast p0, Landroid/view/View$OnClickListener;

    goto :goto_21

    :cond_20
    const/4 p0, 0x0

    :goto_21
    sput-object p0, Lorg/vekendian/nexus/saf/SafMode;->selectorOriginal:Landroid/view/View$OnClickListener;

    .line 91
    instance-of p0, p1, Landroid/widget/TextView;

    if-eqz p0, :cond_30

    .line 92
    move-object p0, p1

    check-cast p0, Landroid/widget/TextView;

    invoke-virtual {p0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object p0

    sput-object p0, Lorg/vekendian/nexus/saf/SafMode;->selectorText:Ljava/lang/CharSequence;

    .line 94
    :cond_30
    invoke-virtual {p1}, Landroid/view/View;->getContentDescription()Ljava/lang/CharSequence;

    move-result-object p0

    sput-object p0, Lorg/vekendian/nexus/saf/SafMode;->selectorDescription:Ljava/lang/CharSequence;

    .line 95
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->applySelector()V

    :cond_39
    return-void
.end method

.method public static isOn()Z
    .registers 1

    .line 101
    sget-boolean v0, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    return v0
.end method

.method private static label(Landroid/view/View;)V
    .registers 2

    .line 146
    instance-of v0, p0, Landroid/widget/TextView;

    if-eqz v0, :cond_12

    .line 147
    check-cast p0, Landroid/widget/TextView;

    sget-boolean v0, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    if-eqz v0, :cond_d

    const-string v0, "SAF Mode"

    goto :goto_f

    :cond_d
    const-string v0, "Normal Mode"

    :goto_f
    invoke-virtual {p0, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_12
    return-void
.end method

.method public static pick()V
    .registers 1

    const/4 v0, 0x0

    .line 106
    invoke-static {v0}, Lorg/vekendian/nexus/saf/SafMode;->start(Z)V

    return-void
.end method

.method public static pickFolder()V
    .registers 1

    const/4 v0, 0x1

    .line 111
    invoke-static {v0}, Lorg/vekendian/nexus/saf/SafMode;->start(Z)V

    return-void
.end method

.method private static start(Z)V
    .registers 4

    .line 115
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->context:Landroid/content/Context;

    if-nez v0, :cond_5

    return-void

    .line 120
    :cond_5
    :try_start_5
    new-instance v1, Landroid/content/Intent;

    invoke-direct {v1}, Landroid/content/Intent;-><init>()V

    const-string v2, "org.vekendian.nexus.ScriptPicker"

    .line 121
    invoke-virtual {v1, v0, v2}, Landroid/content/Intent;->setClassName(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    const-string v2, "nexus.saf.folder"

    .line 122
    invoke-virtual {v1, v2, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    const/high16 p0, 0x10000000

    .line 126
    invoke-virtual {v1, p0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 127
    invoke-virtual {v0, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_1c
    .catchall {:try_start_5 .. :try_end_1c} :catchall_1d

    goto :goto_25

    :catchall_1d
    move-exception p0

    const-string v0, "NexusSaf"

    const-string v1, "cannot start ScriptPicker"

    .line 131
    invoke-static {v0, v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_25
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    if-eqz p1, :cond_a

    .line 136
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->selector:Landroid/view/View;

    if-ne p1, v0, :cond_a

    .line 137
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->pickFolder()V

    return-void

    .line 140
    :cond_a
    sget-boolean v0, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    xor-int/lit8 v0, v0, 0x1

    sput-boolean v0, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    .line 141
    invoke-static {p1}, Lorg/vekendian/nexus/saf/SafMode;->label(Landroid/view/View;)V

    .line 142
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->applySelector()V

    return-void
.end method

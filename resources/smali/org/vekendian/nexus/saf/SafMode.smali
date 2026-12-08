.class public final Lorg/vekendian/nexus/saf/SafMode;
.super Ljava/lang/Object;
.source "SafMode.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# static fields
.field private static final NORMAL:Ljava/lang/String; = "Normal Mode"

.field private static final PICKER:Ljava/lang/String; = "org.vekendian.nexus.ScriptPicker"

.field private static final SAF:Ljava/lang/String; = "SAF Mode"

.field private static volatile context:Landroid/content/Context; = null

.field private static volatile on:Z = false


# direct methods
.method static constructor <clinit>()V
    .registers 0

    return-void
.end method

.method private constructor <init>()V
    .registers 1

    .line 42
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static install(Landroid/view/View;)V
    .registers 2

    if-nez p0, :cond_3

    return-void

    :cond_3
    const/4 v0, 0x0

    .line 55
    sput-boolean v0, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    .line 56
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    sput-object v0, Lorg/vekendian/nexus/saf/SafMode;->context:Landroid/content/Context;

    .line 57
    invoke-static {p0}, Lorg/vekendian/nexus/saf/SafMode;->label(Landroid/view/View;)V

    .line 58
    new-instance v0, Lorg/vekendian/nexus/saf/SafMode;

    invoke-direct {v0}, Lorg/vekendian/nexus/saf/SafMode;-><init>()V

    invoke-virtual {p0, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public static isOn()Z
    .registers 1

    .line 63
    sget-boolean v0, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    return v0
.end method

.method private static label(Landroid/view/View;)V
    .registers 2

    .line 93
    instance-of v0, p0, Landroid/widget/TextView;

    if-eqz v0, :cond_12

    .line 94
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
    .registers 3

    .line 68
    sget-object v0, Lorg/vekendian/nexus/saf/SafMode;->context:Landroid/content/Context;

    if-nez v0, :cond_5

    return-void

    .line 73
    :cond_5
    :try_start_5
    new-instance v1, Landroid/content/Intent;

    invoke-direct {v1}, Landroid/content/Intent;-><init>()V

    const-string v2, "org.vekendian.nexus.ScriptPicker"

    .line 74
    invoke-virtual {v1, v0, v2}, Landroid/content/Intent;->setClassName(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    const/high16 v2, 0x10000000

    .line 78
    invoke-virtual {v1, v2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 79
    invoke-virtual {v0, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_17
    .catchall {:try_start_5 .. :try_end_17} :catchall_18

    goto :goto_20

    :catchall_18
    move-exception v0

    const-string v1, "NexusSaf"

    const-string v2, "cannot start ScriptPicker"

    .line 83
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_20
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    .line 88
    sget-boolean v0, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    xor-int/lit8 v0, v0, 0x1

    sput-boolean v0, Lorg/vekendian/nexus/saf/SafMode;->on:Z

    .line 89
    invoke-static {p1}, Lorg/vekendian/nexus/saf/SafMode;->label(Landroid/view/View;)V

    return-void
.end method

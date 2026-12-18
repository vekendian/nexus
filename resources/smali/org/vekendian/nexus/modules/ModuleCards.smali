.class final Lorg/vekendian/nexus/modules/ModuleCards;
.super Ljava/lang/Object;
.source "ModuleCards.java"


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 23
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static bind(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;[ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILorg/vekendian/nexus/api/ModuleInfo;)V
    .registers 14

    const/4 v0, 0x2

    .line 32
    :try_start_1
    aget v0, p2, v0

    const/4 v1, 0x0

    invoke-virtual {p0, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p0
    :try_end_8
    .catchall {:try_start_1 .. :try_end_8} :catchall_d1

    if-nez p0, :cond_b

    return-void

    .line 40
    :cond_b
    invoke-virtual {p1, p0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    const/4 p1, 0x3

    .line 41
    aget p1, p2, p1

    invoke-static {p0, p1, p3}, Lorg/vekendian/nexus/modules/ModuleCards;->setText(Landroid/view/View;ILjava/lang/String;)V

    const/4 p1, 0x4

    .line 42
    aget p1, p2, p1

    invoke-static {p0, p1, p4}, Lorg/vekendian/nexus/modules/ModuleCards;->setText(Landroid/view/View;ILjava/lang/String;)V

    const/4 p1, 0x5

    .line 43
    aget p1, p2, p1

    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/ModuleCards;->textView(Landroid/view/View;I)Landroid/widget/TextView;

    move-result-object p1

    const-string p4, ""

    const/16 v0, 0x8

    if-eqz p1, :cond_3f

    if-nez p5, :cond_2b

    move-object v2, p4

    goto :goto_2c

    :cond_2b
    move-object v2, p5

    .line 45
    :goto_2c
    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    if-eqz p5, :cond_3a

    .line 46
    invoke-virtual {p5}, Ljava/lang/String;->length()I

    move-result p5

    if-nez p5, :cond_38

    goto :goto_3a

    :cond_38
    const/4 p5, 0x0

    goto :goto_3c

    :cond_3a
    :goto_3a
    const/16 p5, 0x8

    :goto_3c
    invoke-virtual {p1, p5}, Landroid/widget/TextView;->setVisibility(I)V

    :cond_3f
    const-string p1, "nexus_extension_status"

    .line 49
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/ModuleCards;->textViewByName(Landroid/view/View;Ljava/lang/String;)Landroid/widget/TextView;

    move-result-object p1

    if-eqz p1, :cond_64

    if-nez p6, :cond_4b

    move-object p5, p4

    goto :goto_4c

    :cond_4b
    move-object p5, p6

    .line 51
    :goto_4c
    invoke-virtual {p1, p5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    if-eqz p7, :cond_54

    .line 53
    invoke-virtual {p1, p7}, Landroid/widget/TextView;->setTextColor(I)V

    :cond_54
    if-eqz p6, :cond_5f

    .line 55
    invoke-virtual {p6}, Ljava/lang/String;->length()I

    move-result p5

    if-nez p5, :cond_5d

    goto :goto_5f

    :cond_5d
    const/4 p5, 0x0

    goto :goto_61

    :cond_5f
    :goto_5f
    const/16 p5, 0x8

    :goto_61
    invoke-virtual {p1, p5}, Landroid/widget/TextView;->setVisibility(I)V

    :cond_64
    const-string p1, "nexus_extension_version"

    .line 58
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/ModuleCards;->textViewByName(Landroid/view/View;Ljava/lang/String;)Landroid/widget/TextView;

    move-result-object p1

    if-eqz p1, :cond_80

    if-nez p8, :cond_6f

    goto :goto_70

    :cond_6f
    move-object p4, p8

    .line 60
    :goto_70
    invoke-virtual {p1, p4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    if-eqz p8, :cond_7b

    .line 61
    invoke-virtual {p8}, Ljava/lang/String;->length()I

    move-result p4

    if-nez p4, :cond_7d

    :cond_7b
    const/16 v1, 0x8

    :cond_7d
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setVisibility(I)V

    :cond_80
    const-string p1, "nexus_extension_icon"

    .line 64
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/ModuleCards;->imageViewByName(Landroid/view/View;Ljava/lang/String;)Landroid/widget/ImageView;

    move-result-object p1

    if-eqz p1, :cond_8d

    if-eqz p9, :cond_8d

    .line 66
    invoke-virtual {p1, p9}, Landroid/widget/ImageView;->setImageResource(I)V

    :cond_8d
    if-eqz p10, :cond_9f

    .line 69
    new-instance p1, Lorg/vekendian/nexus/modules/ModuleCards$1;

    invoke-direct {p1, p10}, Lorg/vekendian/nexus/modules/ModuleCards$1;-><init>(Lorg/vekendian/nexus/api/ModuleInfo;)V

    invoke-virtual {p0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 74
    new-instance p1, Lorg/vekendian/nexus/modules/ModuleCards$2;

    invoke-direct {p1, p10}, Lorg/vekendian/nexus/modules/ModuleCards$2;-><init>(Lorg/vekendian/nexus/api/ModuleInfo;)V

    invoke-virtual {p0, p1}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    :cond_9f
    const/4 p1, 0x6

    .line 82
    aget p1, p2, p1

    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    if-nez p10, :cond_ae

    if-eqz p0, :cond_ad

    .line 85
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    :cond_ad
    return-void

    :cond_ae
    if-eqz p0, :cond_d0

    .line 90
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p2, "Remove "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-nez p3, :cond_be

    const-string p3, "module"

    :cond_be
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 91
    new-instance p1, Lorg/vekendian/nexus/modules/ModuleCards$3;

    invoke-direct {p1, p10}, Lorg/vekendian/nexus/modules/ModuleCards$3;-><init>(Lorg/vekendian/nexus/api/ModuleInfo;)V

    invoke-virtual {p0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_d0
    return-void

    :catchall_d1
    move-exception p0

    .line 34
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p2, "card inflate failed: "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    return-void
.end method

.method private static imageViewByName(Landroid/view/View;Ljava/lang/String;)Landroid/widget/ImageView;
    .registers 4

    .line 113
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "id"

    invoke-static {v0, p1, v1}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    const/4 v0, 0x0

    if-nez p1, :cond_e

    return-object v0

    .line 117
    :cond_e
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    .line 118
    instance-of p1, p0, Landroid/widget/ImageView;

    if-eqz p1, :cond_19

    move-object v0, p0

    check-cast v0, Landroid/widget/ImageView;

    :cond_19
    return-object v0
.end method

.method private static setText(Landroid/view/View;ILjava/lang/String;)V
    .registers 3

    .line 122
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/ModuleCards;->textView(Landroid/view/View;I)Landroid/widget/TextView;

    move-result-object p0

    if-eqz p0, :cond_b

    if-eqz p2, :cond_b

    .line 124
    invoke-virtual {p0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_b
    return-void
.end method

.method private static textView(Landroid/view/View;I)Landroid/widget/TextView;
    .registers 3

    const/4 v0, 0x0

    if-nez p1, :cond_4

    return-object v0

    .line 103
    :cond_4
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    .line 104
    instance-of p1, p0, Landroid/widget/TextView;

    if-eqz p1, :cond_f

    move-object v0, p0

    check-cast v0, Landroid/widget/TextView;

    :cond_f
    return-object v0
.end method

.method private static textViewByName(Landroid/view/View;Ljava/lang/String;)Landroid/widget/TextView;
    .registers 4

    .line 108
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "id"

    invoke-static {v0, p1, v1}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_e

    const/4 p0, 0x0

    goto :goto_12

    .line 109
    :cond_e
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/ModuleCards;->textView(Landroid/view/View;I)Landroid/widget/TextView;

    move-result-object p0

    :goto_12
    return-object p0
.end method

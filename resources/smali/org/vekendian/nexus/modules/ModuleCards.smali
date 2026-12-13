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
    .catchall {:try_start_1 .. :try_end_8} :catchall_cf

    if-nez p0, :cond_c

    goto/16 :goto_ce

    .line 40
    :cond_c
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

    .line 44
    const-string p4, ""

    const/16 v0, 0x8

    if-eqz p1, :cond_40

    if-nez p5, :cond_2c

    move-object v2, p4

    goto :goto_2d

    :cond_2c
    move-object v2, p5

    .line 45
    :goto_2d
    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    if-eqz p5, :cond_3b

    .line 46
    invoke-virtual {p5}, Ljava/lang/String;->length()I

    move-result p5

    if-nez p5, :cond_39

    goto :goto_3b

    :cond_39
    const/4 p5, 0x0

    goto :goto_3d

    :cond_3b
    :goto_3b
    const/16 p5, 0x8

    :goto_3d
    invoke-virtual {p1, p5}, Landroid/widget/TextView;->setVisibility(I)V

    .line 49
    :cond_40
    const-string p1, "nexus_extension_status"

    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/ModuleCards;->textViewByName(Landroid/view/View;Ljava/lang/String;)Landroid/widget/TextView;

    move-result-object p1

    if-eqz p1, :cond_65

    if-nez p6, :cond_4c

    move-object p5, p4

    goto :goto_4d

    :cond_4c
    move-object p5, p6

    .line 51
    :goto_4d
    invoke-virtual {p1, p5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    if-eqz p7, :cond_55

    .line 53
    invoke-virtual {p1, p7}, Landroid/widget/TextView;->setTextColor(I)V

    :cond_55
    if-eqz p6, :cond_60

    .line 55
    invoke-virtual {p6}, Ljava/lang/String;->length()I

    move-result p5

    if-nez p5, :cond_5e

    goto :goto_60

    :cond_5e
    const/4 p5, 0x0

    goto :goto_62

    :cond_60
    :goto_60
    const/16 p5, 0x8

    :goto_62
    invoke-virtual {p1, p5}, Landroid/widget/TextView;->setVisibility(I)V

    .line 58
    :cond_65
    const-string p1, "nexus_extension_version"

    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/ModuleCards;->textViewByName(Landroid/view/View;Ljava/lang/String;)Landroid/widget/TextView;

    move-result-object p1

    if-eqz p1, :cond_81

    if-nez p8, :cond_70

    goto :goto_71

    :cond_70
    move-object p4, p8

    .line 60
    :goto_71
    invoke-virtual {p1, p4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    if-eqz p8, :cond_7c

    .line 61
    invoke-virtual {p8}, Ljava/lang/String;->length()I

    move-result p4

    if-nez p4, :cond_7e

    :cond_7c
    const/16 v1, 0x8

    :cond_7e
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setVisibility(I)V

    .line 64
    :cond_81
    const-string p1, "nexus_extension_icon"

    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/ModuleCards;->imageViewByName(Landroid/view/View;Ljava/lang/String;)Landroid/widget/ImageView;

    move-result-object p1

    if-eqz p1, :cond_8e

    if-eqz p9, :cond_8e

    .line 66
    invoke-virtual {p1, p9}, Landroid/widget/ImageView;->setImageResource(I)V

    :cond_8e
    if-eqz p10, :cond_a0

    .line 69
    new-instance p1, Lorg/vekendian/nexus/modules/ModuleCards$1;

    invoke-direct {p1, p10}, Lorg/vekendian/nexus/modules/ModuleCards$1;-><init>(Lorg/vekendian/nexus/api/ModuleInfo;)V

    invoke-virtual {p0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 74
    new-instance p1, Lorg/vekendian/nexus/modules/ModuleCards$2;

    invoke-direct {p1, p10}, Lorg/vekendian/nexus/modules/ModuleCards$2;-><init>(Lorg/vekendian/nexus/api/ModuleInfo;)V

    invoke-virtual {p0, p1}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    :cond_a0
    const/4 p1, 0x6

    .line 82
    aget p1, p2, p1

    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    if-nez p10, :cond_af

    if-eqz p0, :cond_ce

    .line 85
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    return-void

    :cond_af
    if-eqz p0, :cond_ce

    .line 90
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "Remove "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    if-nez p3, :cond_bc

    const-string p3, "module"

    :cond_bc
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 91
    new-instance p1, Lorg/vekendian/nexus/modules/ModuleCards$3;

    invoke-direct {p1, p10}, Lorg/vekendian/nexus/modules/ModuleCards$3;-><init>(Lorg/vekendian/nexus/api/ModuleInfo;)V

    invoke-virtual {p0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_ce
    :goto_ce
    return-void

    :catchall_cf
    move-exception p0

    .line 34
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "card inflate failed: "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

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

    check-cast p0, Landroid/widget/ImageView;

    return-object p0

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

    check-cast p0, Landroid/widget/TextView;

    return-object p0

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

    return-object p0

    .line 109
    :cond_e
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/ModuleCards;->textView(Landroid/view/View;I)Landroid/widget/TextView;

    move-result-object p0

    return-object p0
.end method

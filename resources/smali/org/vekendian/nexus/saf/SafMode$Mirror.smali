.class final Lorg/vekendian/nexus/saf/SafMode$Mirror;
.super Ljava/lang/Object;
.source "SafMode.java"

# interfaces
.implements Landroid/text/TextWatcher;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/vekendian/nexus/saf/SafMode;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "Mirror"
.end annotation


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 541
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Lorg/vekendian/nexus/saf/SafMode$1;)V
    .registers 2

    .line 541
    invoke-direct {p0}, Lorg/vekendian/nexus/saf/SafMode$Mirror;-><init>()V

    return-void
.end method


# virtual methods
.method public afterTextChanged(Landroid/text/Editable;)V
    .registers 5

    .line 551
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->access$300()Z

    move-result v0

    if-nez v0, :cond_7

    return-void

    :cond_7
    if-nez p1, :cond_c

    const-string p1, ""

    goto :goto_14

    .line 554
    :cond_c
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p1

    .line 555
    :goto_14
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->access$500()Ljava/lang/String;

    move-result-object v0

    .line 556
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_40

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_26

    goto :goto_40

    .line 561
    :cond_26
    invoke-static {p1, v0}, Lorg/vekendian/nexus/saf/SafBrowse;->under(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_39

    .line 562
    invoke-static {v2}, Lorg/vekendian/nexus/saf/SafMode;->access$602(Ljava/lang/String;)Ljava/lang/String;

    .line 563
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->access$800()Landroid/view/View;

    move-result-object p1

    const-string v0, "Pick a script inside the selected folder"

    invoke-static {p1, v0}, Lorg/vekendian/nexus/saf/SafMode;->access$900(Landroid/view/View;Ljava/lang/String;)V

    return-void

    .line 566
    :cond_39
    invoke-static {p1}, Lorg/vekendian/nexus/saf/SafMode;->access$602(Ljava/lang/String;)Ljava/lang/String;

    .line 567
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->access$700()V

    return-void

    .line 557
    :cond_40
    :goto_40
    invoke-static {v2}, Lorg/vekendian/nexus/saf/SafMode;->access$602(Ljava/lang/String;)Ljava/lang/String;

    .line 558
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->access$700()V

    return-void
.end method

.method public beforeTextChanged(Ljava/lang/CharSequence;III)V
    .registers 5

    return-void
.end method

.method public onTextChanged(Ljava/lang/CharSequence;III)V
    .registers 5

    return-void
.end method

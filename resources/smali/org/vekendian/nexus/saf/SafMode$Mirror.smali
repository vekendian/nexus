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

    .line 370
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Lorg/vekendian/nexus/saf/SafMode$1;)V
    .registers 2

    .line 370
    invoke-direct {p0}, Lorg/vekendian/nexus/saf/SafMode$Mirror;-><init>()V

    return-void
.end method


# virtual methods
.method public afterTextChanged(Landroid/text/Editable;)V
    .registers 2

    .line 380
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->access$200()Z

    move-result p1

    if-eqz p1, :cond_9

    .line 381
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->access$300()V

    :cond_9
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

.class public Lorg/vekendian/nexus/link/LinkBusy;
.super Ljava/lang/RuntimeException;
.source "LinkBusy.java"


# static fields
.field public static final SCRIPT:Ljava/lang/String; = "script"

.field public static final STUCK:Ljava/lang/String; = "stuck"


# instance fields
.field public final kind:Ljava/lang/String;

.field public final label:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .registers 6

    .line 26
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ":"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ""

    if-nez p2, :cond_13

    move-object v2, v1

    goto :goto_14

    :cond_13
    move-object v2, p2

    :goto_14
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 27
    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkBusy;->kind:Ljava/lang/String;

    if-nez p2, :cond_23

    move-object p2, v1

    .line 28
    :cond_23
    iput-object p2, p0, Lorg/vekendian/nexus/link/LinkBusy;->label:Ljava/lang/String;

    return-void
.end method

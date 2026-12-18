.class final Lorg/vekendian/nexus/link/LinkActivity$Entry;
.super Ljava/lang/Object;
.source "LinkActivity.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/vekendian/nexus/link/LinkActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "Entry"
.end annotation


# instance fields
.field final error:Ljava/lang/String;

.field final input:Ljava/lang/String;

.field final inputBytes:I

.field final kind:Ljava/lang/String;

.field final ms:J

.field final output:Ljava/lang/String;

.field final outputBytes:I

.field final requestId:Ljava/lang/String;

.field final status:Ljava/lang/String;

.field final time:J


# direct methods
.method constructor <init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .registers 20

    const-string v4, "run"

    const-string v5, ""

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-object v6, p4

    move-object/from16 v7, p5

    move-object/from16 v8, p6

    move-wide/from16 v9, p7

    .line 54
    invoke-direct/range {v0 .. v10}, Lorg/vekendian/nexus/link/LinkActivity$Entry;-><init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    return-void
.end method

.method constructor <init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .registers 11

    .line 58
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 59
    iput-wide p1, p0, Lorg/vekendian/nexus/link/LinkActivity$Entry;->time:J

    .line 60
    iput-object p3, p0, Lorg/vekendian/nexus/link/LinkActivity$Entry;->status:Ljava/lang/String;

    if-nez p4, :cond_b

    const-string p4, "run"

    .line 61
    :cond_b
    iput-object p4, p0, Lorg/vekendian/nexus/link/LinkActivity$Entry;->kind:Ljava/lang/String;

    if-nez p5, :cond_11

    const-string p5, ""

    .line 62
    :cond_11
    iput-object p5, p0, Lorg/vekendian/nexus/link/LinkActivity$Entry;->requestId:Ljava/lang/String;

    .line 63
    invoke-static {p6}, Lorg/vekendian/nexus/link/LinkActivity;->access$000(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkActivity$Entry;->input:Ljava/lang/String;

    .line 64
    invoke-static {p7}, Lorg/vekendian/nexus/link/LinkActivity;->access$000(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkActivity$Entry;->output:Ljava/lang/String;

    .line 65
    invoke-static {p8}, Lorg/vekendian/nexus/link/LinkActivity;->access$000(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkActivity$Entry;->error:Ljava/lang/String;

    .line 66
    iput-wide p9, p0, Lorg/vekendian/nexus/link/LinkActivity$Entry;->ms:J

    .line 67
    invoke-static {p6}, Lorg/vekendian/nexus/link/LinkActivity;->access$100(Ljava/lang/String;)I

    move-result p1

    iput p1, p0, Lorg/vekendian/nexus/link/LinkActivity$Entry;->inputBytes:I

    .line 70
    invoke-static {p7}, Lorg/vekendian/nexus/link/LinkActivity;->access$100(Ljava/lang/String;)I

    move-result p1

    invoke-static {p8}, Lorg/vekendian/nexus/link/LinkActivity;->access$100(Ljava/lang/String;)I

    move-result p2

    add-int/2addr p1, p2

    iput p1, p0, Lorg/vekendian/nexus/link/LinkActivity$Entry;->outputBytes:I

    return-void
.end method

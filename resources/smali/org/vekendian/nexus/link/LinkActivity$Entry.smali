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

.field final ms:J

.field final output:Ljava/lang/String;

.field final outputBytes:I

.field final status:Ljava/lang/String;

.field final time:J


# direct methods
.method constructor <init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .registers 9

    .line 51
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 52
    iput-wide p1, p0, Lorg/vekendian/nexus/link/LinkActivity$Entry;->time:J

    .line 53
    iput-object p3, p0, Lorg/vekendian/nexus/link/LinkActivity$Entry;->status:Ljava/lang/String;

    .line 54
    invoke-static {p4}, Lorg/vekendian/nexus/link/LinkActivity;->access$000(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkActivity$Entry;->input:Ljava/lang/String;

    .line 55
    invoke-static {p5}, Lorg/vekendian/nexus/link/LinkActivity;->access$000(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkActivity$Entry;->output:Ljava/lang/String;

    .line 56
    invoke-static {p6}, Lorg/vekendian/nexus/link/LinkActivity;->access$000(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkActivity$Entry;->error:Ljava/lang/String;

    .line 57
    iput-wide p7, p0, Lorg/vekendian/nexus/link/LinkActivity$Entry;->ms:J

    .line 58
    invoke-static {p4}, Lorg/vekendian/nexus/link/LinkActivity;->access$100(Ljava/lang/String;)I

    move-result p1

    iput p1, p0, Lorg/vekendian/nexus/link/LinkActivity$Entry;->inputBytes:I

    .line 61
    invoke-static {p5}, Lorg/vekendian/nexus/link/LinkActivity;->access$100(Ljava/lang/String;)I

    move-result p1

    invoke-static {p6}, Lorg/vekendian/nexus/link/LinkActivity;->access$100(Ljava/lang/String;)I

    move-result p2

    add-int/2addr p1, p2

    iput p1, p0, Lorg/vekendian/nexus/link/LinkActivity$Entry;->outputBytes:I

    return-void
.end method

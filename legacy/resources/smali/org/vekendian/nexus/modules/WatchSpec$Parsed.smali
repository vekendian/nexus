.class public final Lorg/vekendian/nexus/modules/WatchSpec$Parsed;
.super Ljava/lang/Object;
.source "WatchSpec.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/vekendian/nexus/modules/WatchSpec;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Parsed"
.end annotation


# instance fields
.field public final address:J

.field public final backtrace:Z

.field public final len:I

.field public final mode:Ljava/lang/String;

.field public final module:Ljava/lang/String;

.field public final offset:J

.field public final type:Ljava/lang/String;


# direct methods
.method constructor <init>(JLjava/lang/String;JLjava/lang/String;IZLjava/lang/String;)V
    .registers 10

    .line 32
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 33
    iput-wide p1, p0, Lorg/vekendian/nexus/modules/WatchSpec$Parsed;->address:J

    .line 34
    iput-object p3, p0, Lorg/vekendian/nexus/modules/WatchSpec$Parsed;->module:Ljava/lang/String;

    .line 35
    iput-wide p4, p0, Lorg/vekendian/nexus/modules/WatchSpec$Parsed;->offset:J

    .line 36
    iput-object p6, p0, Lorg/vekendian/nexus/modules/WatchSpec$Parsed;->type:Ljava/lang/String;

    .line 37
    iput p7, p0, Lorg/vekendian/nexus/modules/WatchSpec$Parsed;->len:I

    .line 38
    iput-boolean p8, p0, Lorg/vekendian/nexus/modules/WatchSpec$Parsed;->backtrace:Z

    .line 39
    iput-object p9, p0, Lorg/vekendian/nexus/modules/WatchSpec$Parsed;->mode:Ljava/lang/String;

    return-void
.end method

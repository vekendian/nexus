.class final Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;
.super Ljava/lang/Object;
.source "NexusHost.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/vekendian/nexus/modules/NexusHost;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "FleetWorker"
.end annotation


# instance fields
.field linkOn:Z

.field pkg:Ljava/lang/String;

.field target:Ljava/lang/String;

.field token:Ljava/lang/String;

.field url:Ljava/lang/String;


# direct methods
.method constructor <init>()V
    .registers 2

    .line 3979
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, ""

    .line 3980
    iput-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;->pkg:Ljava/lang/String;

    .line 3981
    iput-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;->url:Ljava/lang/String;

    .line 3982
    iput-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;->token:Ljava/lang/String;

    .line 3983
    iput-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;->target:Ljava/lang/String;

    return-void
.end method

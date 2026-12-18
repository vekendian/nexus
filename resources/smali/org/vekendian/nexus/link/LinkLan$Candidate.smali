.class final Lorg/vekendian/nexus/link/LinkLan$Candidate;
.super Ljava/lang/Object;
.source "LinkLan.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/vekendian/nexus/link/LinkLan;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "Candidate"
.end annotation


# instance fields
.field final address:Ljava/net/InetAddress;

.field final name:Ljava/lang/String;


# direct methods
.method constructor <init>(Ljava/lang/String;Ljava/net/InetAddress;)V
    .registers 3

    .line 42
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 43
    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkLan$Candidate;->name:Ljava/lang/String;

    .line 44
    iput-object p2, p0, Lorg/vekendian/nexus/link/LinkLan$Candidate;->address:Ljava/net/InetAddress;

    return-void
.end method

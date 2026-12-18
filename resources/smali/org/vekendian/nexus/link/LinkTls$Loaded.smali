.class final Lorg/vekendian/nexus/link/LinkTls$Loaded;
.super Ljava/lang/Object;
.source "LinkTls.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/vekendian/nexus/link/LinkTls;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "Loaded"
.end annotation


# instance fields
.field final factory:Ljavax/net/ssl/SSLServerSocketFactory;

.field final fingerprint:Ljava/lang/String;


# direct methods
.method constructor <init>(Ljavax/net/ssl/SSLServerSocketFactory;Ljava/lang/String;)V
    .registers 3

    .line 73
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 74
    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkTls$Loaded;->factory:Ljavax/net/ssl/SSLServerSocketFactory;

    .line 75
    iput-object p2, p0, Lorg/vekendian/nexus/link/LinkTls$Loaded;->fingerprint:Ljava/lang/String;

    return-void
.end method

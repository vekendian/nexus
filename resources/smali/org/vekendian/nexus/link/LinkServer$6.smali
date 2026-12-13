.class Lorg/vekendian/nexus/link/LinkServer$6;
.super Ljava/lang/Object;
.source "LinkServer.java"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/link/LinkServer;->runs(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;Ljava/util/Map;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lorg/vekendian/nexus/link/LinkServer$Job;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lorg/vekendian/nexus/link/LinkServer;


# direct methods
.method constructor <init>(Lorg/vekendian/nexus/link/LinkServer;)V
    .registers 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 532
    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkServer$6;->this$0:Lorg/vekendian/nexus/link/LinkServer;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .registers 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            null,
            null
        }
    .end annotation

    .line 532
    check-cast p1, Lorg/vekendian/nexus/link/LinkServer$Job;

    check-cast p2, Lorg/vekendian/nexus/link/LinkServer$Job;

    invoke-virtual {p0, p1, p2}, Lorg/vekendian/nexus/link/LinkServer$6;->compare(Lorg/vekendian/nexus/link/LinkServer$Job;Lorg/vekendian/nexus/link/LinkServer$Job;)I

    move-result p1

    return p1
.end method

.method public compare(Lorg/vekendian/nexus/link/LinkServer$Job;Lorg/vekendian/nexus/link/LinkServer$Job;)I
    .registers 3

    .line 534
    iget-object p2, p2, Lorg/vekendian/nexus/link/LinkServer$Job;->id:Ljava/lang/String;

    iget-object p1, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->id:Ljava/lang/String;

    invoke-virtual {p2, p1}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    move-result p1

    return p1
.end method

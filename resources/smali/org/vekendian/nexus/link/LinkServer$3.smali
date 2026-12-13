.class Lorg/vekendian/nexus/link/LinkServer$3;
.super Ljava/lang/Object;
.source "LinkServer.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/link/LinkServer;->start(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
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

    .line 112
    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkServer$3;->this$0:Lorg/vekendian/nexus/link/LinkServer;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 2

    .line 114
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer$3;->this$0:Lorg/vekendian/nexus/link/LinkServer;

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkServer;->access$000(Lorg/vekendian/nexus/link/LinkServer;)V

    return-void
.end method

.class Lorg/vekendian/nexus/link/LinkServer$2;
.super Ljava/lang/Object;
.source "LinkServer.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/link/LinkServer;->accept()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lorg/vekendian/nexus/link/LinkServer;

.field final synthetic val$client:Ljava/net/Socket;


# direct methods
.method constructor <init>(Lorg/vekendian/nexus/link/LinkServer;Ljava/net/Socket;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 128
    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkServer$2;->this$0:Lorg/vekendian/nexus/link/LinkServer;

    iput-object p2, p0, Lorg/vekendian/nexus/link/LinkServer$2;->val$client:Ljava/net/Socket;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 3

    .line 130
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer$2;->this$0:Lorg/vekendian/nexus/link/LinkServer;

    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkServer$2;->val$client:Ljava/net/Socket;

    invoke-static {v0, v1}, Lorg/vekendian/nexus/link/LinkServer;->access$100(Lorg/vekendian/nexus/link/LinkServer;Ljava/net/Socket;)V

    return-void
.end method

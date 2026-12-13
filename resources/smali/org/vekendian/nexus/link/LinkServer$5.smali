.class Lorg/vekendian/nexus/link/LinkServer$5;
.super Ljava/lang/Object;
.source "LinkServer.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/link/LinkServer;->runs(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;Ljava/util/Map;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lorg/vekendian/nexus/link/LinkServer;

.field final synthetic val$job:Lorg/vekendian/nexus/link/LinkServer$Job;


# direct methods
.method constructor <init>(Lorg/vekendian/nexus/link/LinkServer;Lorg/vekendian/nexus/link/LinkServer$Job;)V
    .registers 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010
        }
        names = {
            null,
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 517
    iput-object p2, p0, Lorg/vekendian/nexus/link/LinkServer$5;->val$job:Lorg/vekendian/nexus/link/LinkServer$Job;

    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkServer$5;->this$0:Lorg/vekendian/nexus/link/LinkServer;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 3

    .line 519
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer$5;->this$0:Lorg/vekendian/nexus/link/LinkServer;

    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkServer$5;->val$job:Lorg/vekendian/nexus/link/LinkServer$Job;

    invoke-static {v0, v1}, Lorg/vekendian/nexus/link/LinkServer;->access$200(Lorg/vekendian/nexus/link/LinkServer;Lorg/vekendian/nexus/link/LinkServer$Job;)V

    return-void
.end method

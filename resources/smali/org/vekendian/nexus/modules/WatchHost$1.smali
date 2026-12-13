.class Lorg/vekendian/nexus/modules/WatchHost$1;
.super Ljava/lang/Object;
.source "WatchHost.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/modules/WatchHost;->start(J)Lorg/vekendian/nexus/modules/WatchHost$Spec;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lorg/vekendian/nexus/modules/WatchHost;

.field final synthetic val$process:Ljava/lang/Process;

.field final synthetic val$spec:Lorg/vekendian/nexus/modules/WatchHost$Spec;


# direct methods
.method constructor <init>(Lorg/vekendian/nexus/modules/WatchHost;Lorg/vekendian/nexus/modules/WatchHost$Spec;Ljava/lang/Process;)V
    .registers 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010,
            0x1010
        }
        names = {
            null,
            null,
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 209
    iput-object p2, p0, Lorg/vekendian/nexus/modules/WatchHost$1;->val$spec:Lorg/vekendian/nexus/modules/WatchHost$Spec;

    iput-object p3, p0, Lorg/vekendian/nexus/modules/WatchHost$1;->val$process:Ljava/lang/Process;

    iput-object p1, p0, Lorg/vekendian/nexus/modules/WatchHost$1;->this$0:Lorg/vekendian/nexus/modules/WatchHost;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 4

    .line 211
    iget-object v0, p0, Lorg/vekendian/nexus/modules/WatchHost$1;->this$0:Lorg/vekendian/nexus/modules/WatchHost;

    iget-object v1, p0, Lorg/vekendian/nexus/modules/WatchHost$1;->val$spec:Lorg/vekendian/nexus/modules/WatchHost$Spec;

    iget-object v2, p0, Lorg/vekendian/nexus/modules/WatchHost$1;->val$process:Ljava/lang/Process;

    invoke-static {v0, v1, v2}, Lorg/vekendian/nexus/modules/WatchHost;->access$000(Lorg/vekendian/nexus/modules/WatchHost;Lorg/vekendian/nexus/modules/WatchHost$Spec;Ljava/lang/Process;)V

    return-void
.end method

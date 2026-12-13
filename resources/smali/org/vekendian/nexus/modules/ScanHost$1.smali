.class Lorg/vekendian/nexus/modules/ScanHost$1;
.super Ljava/lang/Object;
.source "ScanHost.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/modules/ScanHost;->startScan(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lorg/vekendian/nexus/modules/ScanHost$Job;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lorg/vekendian/nexus/modules/ScanHost;

.field final synthetic val$process:Ljava/lang/Process;

.field final synthetic val$running:Lorg/vekendian/nexus/modules/ScanHost$Job;


# direct methods
.method constructor <init>(Lorg/vekendian/nexus/modules/ScanHost;Lorg/vekendian/nexus/modules/ScanHost$Job;Ljava/lang/Process;)V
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

    .line 104
    iput-object p2, p0, Lorg/vekendian/nexus/modules/ScanHost$1;->val$running:Lorg/vekendian/nexus/modules/ScanHost$Job;

    iput-object p3, p0, Lorg/vekendian/nexus/modules/ScanHost$1;->val$process:Ljava/lang/Process;

    iput-object p1, p0, Lorg/vekendian/nexus/modules/ScanHost$1;->this$0:Lorg/vekendian/nexus/modules/ScanHost;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 4

    .line 106
    iget-object v0, p0, Lorg/vekendian/nexus/modules/ScanHost$1;->this$0:Lorg/vekendian/nexus/modules/ScanHost;

    iget-object v1, p0, Lorg/vekendian/nexus/modules/ScanHost$1;->val$running:Lorg/vekendian/nexus/modules/ScanHost$Job;

    iget-object v2, p0, Lorg/vekendian/nexus/modules/ScanHost$1;->val$process:Ljava/lang/Process;

    invoke-static {v0, v1, v2}, Lorg/vekendian/nexus/modules/ScanHost;->access$000(Lorg/vekendian/nexus/modules/ScanHost;Lorg/vekendian/nexus/modules/ScanHost$Job;Ljava/lang/Process;)V

    return-void
.end method

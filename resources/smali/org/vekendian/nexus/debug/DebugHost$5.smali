.class Lorg/vekendian/nexus/debug/DebugHost$5;
.super Ljava/lang/Object;
.source "DebugHost.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/debug/DebugHost;->watchRow(Landroid/content/Context;Lorg/vekendian/nexus/modules/WatchHost$Spec;Lorg/vekendian/nexus/modules/WatchHost;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$host:Lorg/vekendian/nexus/modules/WatchHost;

.field final synthetic val$spec:Lorg/vekendian/nexus/modules/WatchHost$Spec;


# direct methods
.method constructor <init>(Lorg/vekendian/nexus/modules/WatchHost;Lorg/vekendian/nexus/modules/WatchHost$Spec;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 227
    iput-object p1, p0, Lorg/vekendian/nexus/debug/DebugHost$5;->val$host:Lorg/vekendian/nexus/modules/WatchHost;

    iput-object p2, p0, Lorg/vekendian/nexus/debug/DebugHost$5;->val$spec:Lorg/vekendian/nexus/modules/WatchHost$Spec;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 4

    .line 229
    iget-object p1, p0, Lorg/vekendian/nexus/debug/DebugHost$5;->val$host:Lorg/vekendian/nexus/modules/WatchHost;

    iget-object v0, p0, Lorg/vekendian/nexus/debug/DebugHost$5;->val$spec:Lorg/vekendian/nexus/modules/WatchHost$Spec;

    iget-wide v0, v0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->id:J

    invoke-virtual {p1, v0, v1}, Lorg/vekendian/nexus/modules/WatchHost;->clear(J)Z

    .line 230
    invoke-static {}, Lorg/vekendian/nexus/debug/DebugHost;->access$100()Landroid/view/ViewGroup;

    move-result-object p1

    if-eqz p1, :cond_20

    invoke-static {}, Lorg/vekendian/nexus/debug/DebugHost;->access$000()Landroid/content/Context;

    move-result-object p1

    if-eqz p1, :cond_20

    .line 231
    invoke-static {}, Lorg/vekendian/nexus/debug/DebugHost;->access$100()Landroid/view/ViewGroup;

    move-result-object p1

    invoke-static {}, Lorg/vekendian/nexus/debug/DebugHost;->access$000()Landroid/content/Context;

    move-result-object v0

    invoke-static {p1, v0}, Lorg/vekendian/nexus/debug/DebugHost;->access$200(Landroid/view/ViewGroup;Landroid/content/Context;)V

    :cond_20
    return-void
.end method

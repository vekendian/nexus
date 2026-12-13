.class Lorg/vekendian/nexus/debug/DebugHost$1;
.super Ljava/lang/Object;
.source "DebugHost.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/debug/DebugHost;->buildPanel(Landroid/view/ViewGroup;Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$job:Lorg/vekendian/nexus/modules/ScanHost$Job;

.field final synthetic val$scanHost:Lorg/vekendian/nexus/modules/ScanHost;


# direct methods
.method constructor <init>(Lorg/vekendian/nexus/modules/ScanHost;Lorg/vekendian/nexus/modules/ScanHost$Job;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 135
    iput-object p1, p0, Lorg/vekendian/nexus/debug/DebugHost$1;->val$scanHost:Lorg/vekendian/nexus/modules/ScanHost;

    iput-object p2, p0, Lorg/vekendian/nexus/debug/DebugHost$1;->val$job:Lorg/vekendian/nexus/modules/ScanHost$Job;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 4

    .line 137
    iget-object p1, p0, Lorg/vekendian/nexus/debug/DebugHost$1;->val$scanHost:Lorg/vekendian/nexus/modules/ScanHost;

    iget-object v0, p0, Lorg/vekendian/nexus/debug/DebugHost$1;->val$job:Lorg/vekendian/nexus/modules/ScanHost$Job;

    invoke-virtual {p1, v0}, Lorg/vekendian/nexus/modules/ScanHost;->loadIntoGg(Lorg/vekendian/nexus/modules/ScanHost$Job;)Ljava/lang/String;

    move-result-object p1

    .line 138
    invoke-static {}, Lorg/vekendian/nexus/debug/DebugHost;->access$000()Landroid/content/Context;

    move-result-object v0

    if-nez p1, :cond_11

    .line 139
    const-string v1, "Results loaded"

    goto :goto_12

    :cond_11
    move-object v1, p1

    :goto_12
    if-nez p1, :cond_16

    const/4 p1, 0x1

    goto :goto_17

    :cond_16
    const/4 p1, 0x2

    .line 138
    :goto_17
    invoke-static {v0, v1, p1}, Lorg/vekendian/nexus/modules/NexusToast;->show(Landroid/content/Context;Ljava/lang/String;I)V

    return-void
.end method

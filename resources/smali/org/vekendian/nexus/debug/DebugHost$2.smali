.class Lorg/vekendian/nexus/debug/DebugHost$2;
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

    .line 148
    iput-object p1, p0, Lorg/vekendian/nexus/debug/DebugHost$2;->val$scanHost:Lorg/vekendian/nexus/modules/ScanHost;

    iput-object p2, p0, Lorg/vekendian/nexus/debug/DebugHost$2;->val$job:Lorg/vekendian/nexus/modules/ScanHost$Job;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    .line 150
    iget-object p1, p0, Lorg/vekendian/nexus/debug/DebugHost$2;->val$scanHost:Lorg/vekendian/nexus/modules/ScanHost;

    iget-object v0, p0, Lorg/vekendian/nexus/debug/DebugHost$2;->val$job:Lorg/vekendian/nexus/modules/ScanHost$Job;

    iget v0, v0, Lorg/vekendian/nexus/modules/ScanHost$Job;->id:I

    invoke-virtual {p1, v0}, Lorg/vekendian/nexus/modules/ScanHost;->cancel(I)Z

    .line 151
    invoke-static {}, Lorg/vekendian/nexus/debug/DebugHost;->access$100()Landroid/view/ViewGroup;

    move-result-object p1

    if-eqz p1, :cond_20

    invoke-static {}, Lorg/vekendian/nexus/debug/DebugHost;->access$000()Landroid/content/Context;

    move-result-object p1

    if-eqz p1, :cond_20

    .line 152
    invoke-static {}, Lorg/vekendian/nexus/debug/DebugHost;->access$100()Landroid/view/ViewGroup;

    move-result-object p1

    invoke-static {}, Lorg/vekendian/nexus/debug/DebugHost;->access$000()Landroid/content/Context;

    move-result-object v0

    invoke-static {p1, v0}, Lorg/vekendian/nexus/debug/DebugHost;->access$200(Landroid/view/ViewGroup;Landroid/content/Context;)V

    :cond_20
    return-void
.end method

.class Lorg/vekendian/nexus/modules/NexusToast$1;
.super Ljava/lang/Object;
.source "NexusToast.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/modules/NexusToast;->showTimed(Landroid/content/Context;Ljava/lang/String;IJ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$base:Landroid/content/Context;

.field final synthetic val$message:Ljava/lang/String;

.field final synthetic val$showKind:I

.field final synthetic val$showMs:J


# direct methods
.method constructor <init>(Landroid/content/Context;Ljava/lang/String;IJ)V
    .registers 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 83
    iput-object p1, p0, Lorg/vekendian/nexus/modules/NexusToast$1;->val$base:Landroid/content/Context;

    iput-object p2, p0, Lorg/vekendian/nexus/modules/NexusToast$1;->val$message:Ljava/lang/String;

    iput p3, p0, Lorg/vekendian/nexus/modules/NexusToast$1;->val$showKind:I

    iput-wide p4, p0, Lorg/vekendian/nexus/modules/NexusToast$1;->val$showMs:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 6

    .line 85
    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusToast$1;->val$base:Landroid/content/Context;

    iget-object v1, p0, Lorg/vekendian/nexus/modules/NexusToast$1;->val$message:Ljava/lang/String;

    iget v2, p0, Lorg/vekendian/nexus/modules/NexusToast$1;->val$showKind:I

    iget-wide v3, p0, Lorg/vekendian/nexus/modules/NexusToast$1;->val$showMs:J

    invoke-static {v0, v1, v2, v3, v4}, Lorg/vekendian/nexus/modules/NexusToast;->access$000(Landroid/content/Context;Ljava/lang/String;IJ)V

    return-void
.end method

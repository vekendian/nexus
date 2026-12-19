.class Lorg/vekendian/nexus/modules/NexusHost$17;
.super Ljava/lang/Object;
.source "NexusHost.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/modules/NexusHost;->showModuleDetail(Lorg/vekendian/nexus/api/ModuleInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$s:Lorg/vekendian/nexus/api/ModuleInfo;

.field final synthetic val$ui:Landroid/content/Context;


# direct methods
.method constructor <init>(Landroid/content/Context;Lorg/vekendian/nexus/api/ModuleInfo;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1575
    iput-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$17;->val$ui:Landroid/content/Context;

    iput-object p2, p0, Lorg/vekendian/nexus/modules/NexusHost$17;->val$s:Lorg/vekendian/nexus/api/ModuleInfo;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    .line 1577
    iget-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$17;->val$ui:Landroid/content/Context;

    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$17;->val$s:Lorg/vekendian/nexus/api/ModuleInfo;

    invoke-static {p1, v0}, Lorg/vekendian/nexus/modules/NexusHost;->access$1400(Landroid/content/Context;Lorg/vekendian/nexus/api/ModuleInfo;)V

    return-void
.end method

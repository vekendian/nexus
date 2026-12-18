.class Lorg/vekendian/nexus/modules/NexusHost$21;
.super Ljava/lang/Object;
.source "NexusHost.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/modules/NexusHost;->importNow(Landroid/net/Uri;Lorg/vekendian/nexus/api/ModuleInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$replacing:Lorg/vekendian/nexus/api/ModuleInfo;

.field final synthetic val$uri:Landroid/net/Uri;


# direct methods
.method constructor <init>(Landroid/net/Uri;Lorg/vekendian/nexus/api/ModuleInfo;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1739
    iput-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$21;->val$uri:Landroid/net/Uri;

    iput-object p2, p0, Lorg/vekendian/nexus/modules/NexusHost$21;->val$replacing:Lorg/vekendian/nexus/api/ModuleInfo;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 3

    .line 1741
    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$21;->val$uri:Landroid/net/Uri;

    iget-object v1, p0, Lorg/vekendian/nexus/modules/NexusHost$21;->val$replacing:Lorg/vekendian/nexus/api/ModuleInfo;

    invoke-static {v0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->access$1800(Landroid/net/Uri;Lorg/vekendian/nexus/api/ModuleInfo;)V

    return-void
.end method

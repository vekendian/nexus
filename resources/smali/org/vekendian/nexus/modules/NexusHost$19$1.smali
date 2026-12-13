.class Lorg/vekendian/nexus/modules/NexusHost$19$1;
.super Ljava/lang/Object;
.source "NexusHost.java"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/modules/NexusHost$19;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lorg/vekendian/nexus/modules/NexusHost$19;

.field final synthetic val$existing:Lorg/vekendian/nexus/api/ModuleInfo;

.field final synthetic val$uri:Landroid/net/Uri;


# direct methods
.method constructor <init>(Lorg/vekendian/nexus/modules/NexusHost$19;Landroid/net/Uri;Lorg/vekendian/nexus/api/ModuleInfo;)V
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

    .line 1572
    iput-object p2, p0, Lorg/vekendian/nexus/modules/NexusHost$19$1;->val$uri:Landroid/net/Uri;

    iput-object p3, p0, Lorg/vekendian/nexus/modules/NexusHost$19$1;->val$existing:Lorg/vekendian/nexus/api/ModuleInfo;

    iput-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$19$1;->this$0:Lorg/vekendian/nexus/modules/NexusHost$19;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/content/DialogInterface;I)V
    .registers 3

    .line 1574
    iget-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$19$1;->val$uri:Landroid/net/Uri;

    iget-object p2, p0, Lorg/vekendian/nexus/modules/NexusHost$19$1;->val$existing:Lorg/vekendian/nexus/api/ModuleInfo;

    invoke-static {p1, p2}, Lorg/vekendian/nexus/modules/NexusHost;->access$1400(Landroid/net/Uri;Lorg/vekendian/nexus/api/ModuleInfo;)V

    return-void
.end method

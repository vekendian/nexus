.class Lorg/vekendian/nexus/modules/ModuleCards$2;
.super Ljava/lang/Object;
.source "ModuleCards.java"

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/modules/ModuleCards;->bind(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;[ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILorg/vekendian/nexus/api/ModuleInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$module:Lorg/vekendian/nexus/api/ModuleInfo;


# direct methods
.method constructor <init>(Lorg/vekendian/nexus/api/ModuleInfo;)V
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 74
    iput-object p1, p0, Lorg/vekendian/nexus/modules/ModuleCards$2;->val$module:Lorg/vekendian/nexus/api/ModuleInfo;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onLongClick(Landroid/view/View;)Z
    .registers 2

    .line 76
    iget-object p1, p0, Lorg/vekendian/nexus/modules/ModuleCards$2;->val$module:Lorg/vekendian/nexus/api/ModuleInfo;

    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->onModuleClicked(Lorg/vekendian/nexus/api/ModuleInfo;)V

    const/4 p1, 0x1

    return p1
.end method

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
.field final synthetic val$holder:[Landroid/app/AlertDialog;

.field final synthetic val$s:Lorg/vekendian/nexus/api/ModuleInfo;


# direct methods
.method constructor <init>([Landroid/app/AlertDialog;Lorg/vekendian/nexus/api/ModuleInfo;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1414
    iput-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$17;->val$holder:[Landroid/app/AlertDialog;

    iput-object p2, p0, Lorg/vekendian/nexus/modules/NexusHost$17;->val$s:Lorg/vekendian/nexus/api/ModuleInfo;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    .line 1416
    iget-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$17;->val$holder:[Landroid/app/AlertDialog;

    const/4 v0, 0x0

    aget-object p1, p1, v0

    if-eqz p1, :cond_a

    invoke-virtual {p1}, Landroid/app/AlertDialog;->dismiss()V

    .line 1417
    :cond_a
    iget-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$17;->val$s:Lorg/vekendian/nexus/api/ModuleInfo;

    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->onRemoveClicked(Lorg/vekendian/nexus/api/ModuleInfo;)V

    return-void
.end method

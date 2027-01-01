.class Lorg/vekendian/nexus/link/AgentHost$8;
.super Ljava/lang/Object;
.source "AgentHost.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/link/AgentHost;->buildPanel(Landroid/view/ViewGroup;Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$panel:Landroid/view/ViewGroup;

.field final synthetic val$ui:Landroid/content/Context;


# direct methods
.method constructor <init>(Landroid/content/Context;Landroid/view/ViewGroup;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 261
    iput-object p1, p0, Lorg/vekendian/nexus/link/AgentHost$8;->val$ui:Landroid/content/Context;

    iput-object p2, p0, Lorg/vekendian/nexus/link/AgentHost$8;->val$panel:Landroid/view/ViewGroup;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    .line 263
    iget-object p1, p0, Lorg/vekendian/nexus/link/AgentHost$8;->val$ui:Landroid/content/Context;

    invoke-static {p1}, Lorg/vekendian/nexus/link/LinkHost;->wireless(Landroid/content/Context;)Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    invoke-static {p1, v0}, Lorg/vekendian/nexus/link/LinkHost;->setWireless(Landroid/content/Context;Z)Z

    .line 264
    iget-object p1, p0, Lorg/vekendian/nexus/link/AgentHost$8;->val$panel:Landroid/view/ViewGroup;

    iget-object v0, p0, Lorg/vekendian/nexus/link/AgentHost$8;->val$ui:Landroid/content/Context;

    invoke-static {p1, v0}, Lorg/vekendian/nexus/link/AgentHost;->access$000(Landroid/view/ViewGroup;Landroid/content/Context;)V

    return-void
.end method

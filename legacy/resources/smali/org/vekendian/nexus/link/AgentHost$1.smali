.class Lorg/vekendian/nexus/link/AgentHost$1;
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
.field final synthetic val$on:Z

.field final synthetic val$panel:Landroid/view/ViewGroup;

.field final synthetic val$ui:Landroid/content/Context;


# direct methods
.method constructor <init>(ZLandroid/content/Context;Landroid/view/ViewGroup;)V
    .registers 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 167
    iput-boolean p1, p0, Lorg/vekendian/nexus/link/AgentHost$1;->val$on:Z

    iput-object p2, p0, Lorg/vekendian/nexus/link/AgentHost$1;->val$ui:Landroid/content/Context;

    iput-object p3, p0, Lorg/vekendian/nexus/link/AgentHost$1;->val$panel:Landroid/view/ViewGroup;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    .line 169
    iget-boolean p1, p0, Lorg/vekendian/nexus/link/AgentHost$1;->val$on:Z

    if-eqz p1, :cond_a

    .line 170
    iget-object p1, p0, Lorg/vekendian/nexus/link/AgentHost$1;->val$ui:Landroid/content/Context;

    invoke-static {p1}, Lorg/vekendian/nexus/link/LinkHost;->disable(Landroid/content/Context;)V

    goto :goto_f

    .line 172
    :cond_a
    iget-object p1, p0, Lorg/vekendian/nexus/link/AgentHost$1;->val$ui:Landroid/content/Context;

    invoke-static {p1}, Lorg/vekendian/nexus/link/LinkHost;->enable(Landroid/content/Context;)Z

    .line 174
    :goto_f
    iget-object p1, p0, Lorg/vekendian/nexus/link/AgentHost$1;->val$panel:Landroid/view/ViewGroup;

    iget-object v0, p0, Lorg/vekendian/nexus/link/AgentHost$1;->val$ui:Landroid/content/Context;

    invoke-static {p1, v0}, Lorg/vekendian/nexus/link/AgentHost;->access$000(Landroid/view/ViewGroup;Landroid/content/Context;)V

    return-void
.end method

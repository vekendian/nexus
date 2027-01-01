.class Lorg/vekendian/nexus/link/AgentHost$4;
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

    .line 208
    iput-object p1, p0, Lorg/vekendian/nexus/link/AgentHost$4;->val$ui:Landroid/content/Context;

    iput-object p2, p0, Lorg/vekendian/nexus/link/AgentHost$4;->val$panel:Landroid/view/ViewGroup;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    .line 210
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->running()Z

    move-result p1

    if-eqz p1, :cond_c

    .line 211
    iget-object p1, p0, Lorg/vekendian/nexus/link/AgentHost$4;->val$ui:Landroid/content/Context;

    invoke-static {p1}, Lorg/vekendian/nexus/link/LinkHost;->newPort(Landroid/content/Context;)Z

    goto :goto_11

    .line 213
    :cond_c
    iget-object p1, p0, Lorg/vekendian/nexus/link/AgentHost$4;->val$ui:Landroid/content/Context;

    invoke-static {p1}, Lorg/vekendian/nexus/link/LinkHost;->pickPort(Landroid/content/Context;)I

    .line 215
    :goto_11
    iget-object p1, p0, Lorg/vekendian/nexus/link/AgentHost$4;->val$panel:Landroid/view/ViewGroup;

    iget-object v0, p0, Lorg/vekendian/nexus/link/AgentHost$4;->val$ui:Landroid/content/Context;

    invoke-static {p1, v0}, Lorg/vekendian/nexus/link/AgentHost;->access$000(Landroid/view/ViewGroup;Landroid/content/Context;)V

    return-void
.end method

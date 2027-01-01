.class Lorg/vekendian/nexus/link/AgentHost$9;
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
.field final synthetic val$fingerprint:Ljava/lang/String;

.field final synthetic val$ui:Landroid/content/Context;


# direct methods
.method constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 273
    iput-object p1, p0, Lorg/vekendian/nexus/link/AgentHost$9;->val$ui:Landroid/content/Context;

    iput-object p2, p0, Lorg/vekendian/nexus/link/AgentHost$9;->val$fingerprint:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    .line 275
    iget-object p1, p0, Lorg/vekendian/nexus/link/AgentHost$9;->val$ui:Landroid/content/Context;

    iget-object v0, p0, Lorg/vekendian/nexus/link/AgentHost$9;->val$fingerprint:Ljava/lang/String;

    invoke-static {p1, v0}, Lorg/vekendian/nexus/link/AgentHost;->access$100(Landroid/content/Context;Ljava/lang/String;)V

    return-void
.end method

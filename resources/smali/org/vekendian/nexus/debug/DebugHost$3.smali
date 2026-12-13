.class Lorg/vekendian/nexus/debug/DebugHost$3;
.super Ljava/lang/Object;
.source "DebugHost.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/debug/DebugHost;->buildPanel(Landroid/view/ViewGroup;Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$ui:Landroid/content/Context;


# direct methods
.method constructor <init>(Landroid/content/Context;)V
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 162
    iput-object p1, p0, Lorg/vekendian/nexus/debug/DebugHost$3;->val$ui:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 2

    .line 164
    iget-object p1, p0, Lorg/vekendian/nexus/debug/DebugHost$3;->val$ui:Landroid/content/Context;

    invoke-static {p1}, Lorg/vekendian/nexus/debug/DebugHost;->access$300(Landroid/content/Context;)V

    return-void
.end method

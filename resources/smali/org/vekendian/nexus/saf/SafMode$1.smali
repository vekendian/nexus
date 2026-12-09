.class Lorg/vekendian/nexus/saf/SafMode$1;
.super Ljava/lang/Object;
.source "SafMode.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/saf/SafMode;->placeHelpButton()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$anchor:Landroid/view/View;


# direct methods
.method constructor <init>(Landroid/view/View;)V
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 414
    iput-object p1, p0, Lorg/vekendian/nexus/saf/SafMode$1;->val$anchor:Landroid/view/View;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 2

    .line 416
    iget-object v0, p0, Lorg/vekendian/nexus/saf/SafMode$1;->val$anchor:Landroid/view/View;

    invoke-static {v0}, Lorg/vekendian/nexus/saf/SafMode;->access$200(Landroid/view/View;)V

    return-void
.end method

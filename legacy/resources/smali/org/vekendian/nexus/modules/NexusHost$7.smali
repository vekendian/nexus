.class Lorg/vekendian/nexus/modules/NexusHost$7;
.super Ljava/lang/Object;
.source "NexusHost.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/modules/NexusHost;->clampDialogHeight(Landroid/app/Dialog;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$decor:Landroid/view/View;

.field final synthetic val$dialog:Landroid/app/Dialog;

.field final synthetic val$window:Landroid/view/Window;


# direct methods
.method constructor <init>(Landroid/app/Dialog;Landroid/view/View;Landroid/view/Window;)V
    .registers 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 605
    iput-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$7;->val$dialog:Landroid/app/Dialog;

    iput-object p2, p0, Lorg/vekendian/nexus/modules/NexusHost$7;->val$decor:Landroid/view/View;

    iput-object p3, p0, Lorg/vekendian/nexus/modules/NexusHost$7;->val$window:Landroid/view/Window;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 4

    .line 608
    :try_start_0
    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$7;->val$dialog:Landroid/app/Dialog;

    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    move-result v0

    if-nez v0, :cond_9

    return-void

    .line 611
    :cond_9
    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$7;->val$dialog:Landroid/app/Dialog;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->access$100(Landroid/app/Dialog;)V

    .line 616
    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$7;->val$decor:Landroid/view/View;

    new-instance v1, Lorg/vekendian/nexus/modules/NexusHost$7$1;

    invoke-direct {v1, p0}, Lorg/vekendian/nexus/modules/NexusHost$7$1;-><init>(Lorg/vekendian/nexus/modules/NexusHost$7;)V

    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 629
    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$7;->val$decor:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    new-instance v1, Lorg/vekendian/nexus/modules/NexusHost$7$2;

    invoke-direct {v1, p0}, Lorg/vekendian/nexus/modules/NexusHost$7$2;-><init>(Lorg/vekendian/nexus/modules/NexusHost$7;)V

    .line 630
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 645
    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$7;->val$decor:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->heightPixels:I

    int-to-float v0, v0

    const v1, 0x3f59999a    # 0.85f

    mul-float v0, v0, v1

    float-to-int v0, v0

    .line 647
    iget-object v1, p0, Lorg/vekendian/nexus/modules/NexusHost$7;->val$decor:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v1

    if-le v1, v0, :cond_68

    .line 648
    iget-object v1, p0, Lorg/vekendian/nexus/modules/NexusHost$7;->val$window:Landroid/view/Window;

    invoke-virtual {v1}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v1

    .line 649
    iput v0, v1, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 650
    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$7;->val$window:Landroid/view/Window;

    invoke-virtual {v0, v1}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V
    :try_end_4e
    .catchall {:try_start_0 .. :try_end_4e} :catchall_4f

    goto :goto_68

    :catchall_4f
    move-exception v0

    .line 653
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "clampDialogHeight failed: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_68
    :goto_68
    return-void
.end method

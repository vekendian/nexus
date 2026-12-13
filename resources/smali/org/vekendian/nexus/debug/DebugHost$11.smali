.class Lorg/vekendian/nexus/debug/DebugHost$11;
.super Ljava/lang/Object;
.source "DebugHost.java"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/debug/DebugHost;->showScanDialog(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$fromField:Landroid/widget/EditText;

.field final synthetic val$hiField:Landroid/widget/EditText;

.field final synthetic val$toField:Landroid/widget/EditText;

.field final synthetic val$type:[Ljava/lang/String;

.field final synthetic val$ui:Landroid/content/Context;

.field final synthetic val$value:Landroid/widget/EditText;


# direct methods
.method constructor <init>(Landroid/widget/EditText;Landroid/widget/EditText;[Ljava/lang/String;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/content/Context;)V
    .registers 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 459
    iput-object p1, p0, Lorg/vekendian/nexus/debug/DebugHost$11;->val$value:Landroid/widget/EditText;

    iput-object p2, p0, Lorg/vekendian/nexus/debug/DebugHost$11;->val$hiField:Landroid/widget/EditText;

    iput-object p3, p0, Lorg/vekendian/nexus/debug/DebugHost$11;->val$type:[Ljava/lang/String;

    iput-object p4, p0, Lorg/vekendian/nexus/debug/DebugHost$11;->val$fromField:Landroid/widget/EditText;

    iput-object p5, p0, Lorg/vekendian/nexus/debug/DebugHost$11;->val$toField:Landroid/widget/EditText;

    iput-object p6, p0, Lorg/vekendian/nexus/debug/DebugHost$11;->val$ui:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/content/DialogInterface;I)V
    .registers 9

    .line 461
    iget-object p1, p0, Lorg/vekendian/nexus/debug/DebugHost$11;->val$value:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v2

    .line 462
    iget-object p1, p0, Lorg/vekendian/nexus/debug/DebugHost$11;->val$hiField:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p1

    .line 463
    invoke-static {}, Lorg/vekendian/nexus/modules/ScanHost;->get()Lorg/vekendian/nexus/modules/ScanHost;

    move-result-object v0

    iget-object p2, p0, Lorg/vekendian/nexus/debug/DebugHost$11;->val$type:[Ljava/lang/String;

    const/4 v1, 0x0

    aget-object v1, p2, v1

    .line 464
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p2

    if-nez p2, :cond_2d

    move-object v3, v2

    goto :goto_2e

    :cond_2d
    move-object v3, p1

    :goto_2e
    iget-object p1, p0, Lorg/vekendian/nexus/debug/DebugHost$11;->val$fromField:Landroid/widget/EditText;

    .line 465
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v4

    iget-object p1, p0, Lorg/vekendian/nexus/debug/DebugHost$11;->val$toField:Landroid/widget/EditText;

    .line 466
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v5

    .line 463
    invoke-virtual/range {v0 .. v5}, Lorg/vekendian/nexus/modules/ScanHost;->startScan(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lorg/vekendian/nexus/modules/ScanHost$Job;

    move-result-object p1

    .line 467
    const-string p2, "running"

    iget-object v0, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->status:Ljava/lang/String;

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_6b

    .line 468
    iget-object p2, p0, Lorg/vekendian/nexus/debug/DebugHost$11;->val$ui:Landroid/content/Context;

    iget-object v0, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->error:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_65

    .line 469
    iget-object p1, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->error:Ljava/lang/String;

    goto :goto_67

    :cond_65
    iget-object p1, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->status:Ljava/lang/String;

    :goto_67
    const/4 v0, 0x2

    .line 468
    invoke-static {p2, p1, v0}, Lorg/vekendian/nexus/modules/NexusToast;->show(Landroid/content/Context;Ljava/lang/String;I)V

    .line 472
    :cond_6b
    invoke-static {}, Lorg/vekendian/nexus/debug/DebugHost;->access$100()Landroid/view/ViewGroup;

    move-result-object p1

    if-eqz p1, :cond_82

    invoke-static {}, Lorg/vekendian/nexus/debug/DebugHost;->access$000()Landroid/content/Context;

    move-result-object p1

    if-eqz p1, :cond_82

    .line 473
    invoke-static {}, Lorg/vekendian/nexus/debug/DebugHost;->access$100()Landroid/view/ViewGroup;

    move-result-object p1

    invoke-static {}, Lorg/vekendian/nexus/debug/DebugHost;->access$000()Landroid/content/Context;

    move-result-object p2

    invoke-static {p1, p2}, Lorg/vekendian/nexus/debug/DebugHost;->access$200(Landroid/view/ViewGroup;Landroid/content/Context;)V

    :cond_82
    return-void
.end method

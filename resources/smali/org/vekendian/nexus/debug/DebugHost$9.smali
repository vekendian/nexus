.class Lorg/vekendian/nexus/debug/DebugHost$9;
.super Ljava/lang/Object;
.source "DebugHost.java"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/debug/DebugHost;->showAddDialog(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$address:Landroid/widget/EditText;

.field final synthetic val$backtrace:[Z

.field final synthetic val$len:[I

.field final synthetic val$mode:[Ljava/lang/String;

.field final synthetic val$module:Landroid/widget/EditText;

.field final synthetic val$offset:Landroid/widget/EditText;

.field final synthetic val$type:[Ljava/lang/String;

.field final synthetic val$ui:Landroid/content/Context;


# direct methods
.method constructor <init>(Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;[Ljava/lang/String;[I[Z[Ljava/lang/String;Landroid/content/Context;)V
    .registers 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 307
    iput-object p1, p0, Lorg/vekendian/nexus/debug/DebugHost$9;->val$address:Landroid/widget/EditText;

    iput-object p2, p0, Lorg/vekendian/nexus/debug/DebugHost$9;->val$offset:Landroid/widget/EditText;

    iput-object p3, p0, Lorg/vekendian/nexus/debug/DebugHost$9;->val$module:Landroid/widget/EditText;

    iput-object p4, p0, Lorg/vekendian/nexus/debug/DebugHost$9;->val$type:[Ljava/lang/String;

    iput-object p5, p0, Lorg/vekendian/nexus/debug/DebugHost$9;->val$len:[I

    iput-object p6, p0, Lorg/vekendian/nexus/debug/DebugHost$9;->val$backtrace:[Z

    iput-object p7, p0, Lorg/vekendian/nexus/debug/DebugHost$9;->val$mode:[Ljava/lang/String;

    iput-object p8, p0, Lorg/vekendian/nexus/debug/DebugHost$9;->val$ui:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/content/DialogInterface;I)V
    .registers 13

    .line 309
    iget-object p1, p0, Lorg/vekendian/nexus/debug/DebugHost$9;->val$address:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lorg/vekendian/nexus/debug/DebugHost;->access$500(Ljava/lang/String;)J

    move-result-wide v1

    .line 310
    iget-object p1, p0, Lorg/vekendian/nexus/debug/DebugHost$9;->val$offset:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lorg/vekendian/nexus/debug/DebugHost;->access$500(Ljava/lang/String;)J

    move-result-wide v4

    const/4 p1, 0x2

    .line 312
    :try_start_1d
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->get()Lorg/vekendian/nexus/modules/WatchHost;

    move-result-object v0

    iget-object p2, p0, Lorg/vekendian/nexus/debug/DebugHost$9;->val$module:Landroid/widget/EditText;

    .line 313
    invoke-virtual {p2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v3

    iget-object p2, p0, Lorg/vekendian/nexus/debug/DebugHost$9;->val$type:[Ljava/lang/String;

    const/4 v6, 0x0

    aget-object p2, p2, v6

    iget-object v7, p0, Lorg/vekendian/nexus/debug/DebugHost$9;->val$len:[I

    aget v7, v7, v6

    iget-object v8, p0, Lorg/vekendian/nexus/debug/DebugHost$9;->val$backtrace:[Z

    aget-boolean v8, v8, v6

    iget-object v9, p0, Lorg/vekendian/nexus/debug/DebugHost$9;->val$mode:[Ljava/lang/String;

    aget-object v9, v9, v6

    move-object v6, p2

    .line 312
    invoke-virtual/range {v0 .. v9}, Lorg/vekendian/nexus/modules/WatchHost;->create(JLjava/lang/String;JLjava/lang/String;IZLjava/lang/String;)Lorg/vekendian/nexus/modules/WatchHost$Spec;

    move-result-object p2

    .line 315
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->get()Lorg/vekendian/nexus/modules/WatchHost;

    move-result-object v0

    iget-wide v1, p2, Lorg/vekendian/nexus/modules/WatchHost$Spec;->id:J

    invoke-virtual {v0, v1, v2}, Lorg/vekendian/nexus/modules/WatchHost;->start(J)Lorg/vekendian/nexus/modules/WatchHost$Spec;

    .line 316
    const-string v0, "unavailable"

    iget-object v1, p2, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6f

    .line 317
    iget-object v0, p0, Lorg/vekendian/nexus/debug/DebugHost$9;->val$ui:Landroid/content/Context;

    iget-object p2, p2, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    invoke-static {v0, p2, p1}, Lorg/vekendian/nexus/modules/NexusToast;->show(Landroid/content/Context;Ljava/lang/String;I)V
    :try_end_5f
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1d .. :try_end_5f} :catch_60

    goto :goto_6f

    :catch_60
    move-exception v0

    move-object p2, v0

    .line 321
    iget-object v0, p0, Lorg/vekendian/nexus/debug/DebugHost$9;->val$ui:Landroid/content/Context;

    invoke-virtual {p2}, Ljava/lang/IllegalArgumentException;->getMessage()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-static {v0, p2, p1}, Lorg/vekendian/nexus/modules/NexusToast;->show(Landroid/content/Context;Ljava/lang/String;I)V

    .line 324
    :cond_6f
    :goto_6f
    invoke-static {}, Lorg/vekendian/nexus/debug/DebugHost;->access$100()Landroid/view/ViewGroup;

    move-result-object p1

    if-eqz p1, :cond_86

    invoke-static {}, Lorg/vekendian/nexus/debug/DebugHost;->access$000()Landroid/content/Context;

    move-result-object p1

    if-eqz p1, :cond_86

    .line 325
    invoke-static {}, Lorg/vekendian/nexus/debug/DebugHost;->access$100()Landroid/view/ViewGroup;

    move-result-object p1

    invoke-static {}, Lorg/vekendian/nexus/debug/DebugHost;->access$000()Landroid/content/Context;

    move-result-object p2

    invoke-static {p1, p2}, Lorg/vekendian/nexus/debug/DebugHost;->access$200(Landroid/view/ViewGroup;Landroid/content/Context;)V

    :cond_86
    return-void
.end method

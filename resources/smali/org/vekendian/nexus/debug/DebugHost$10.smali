.class Lorg/vekendian/nexus/debug/DebugHost$10;
.super Ljava/lang/Object;
.source "DebugHost.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/debug/DebugHost;->cycleClick(Landroid/widget/Button;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/view/View$OnClickListener;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$button:Landroid/widget/Button;

.field final synthetic val$holder:[Ljava/lang/String;

.field final synthetic val$prefix:Ljava/lang/String;

.field final synthetic val$values:[Ljava/lang/String;


# direct methods
.method constructor <init>([Ljava/lang/String;[Ljava/lang/String;Landroid/widget/Button;Ljava/lang/String;)V
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 340
    iput-object p1, p0, Lorg/vekendian/nexus/debug/DebugHost$10;->val$values:[Ljava/lang/String;

    iput-object p2, p0, Lorg/vekendian/nexus/debug/DebugHost$10;->val$holder:[Ljava/lang/String;

    iput-object p3, p0, Lorg/vekendian/nexus/debug/DebugHost$10;->val$button:Landroid/widget/Button;

    iput-object p4, p0, Lorg/vekendian/nexus/debug/DebugHost$10;->val$prefix:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 6

    const/4 p1, 0x0

    const/4 v0, 0x0

    .line 343
    :goto_2
    iget-object v1, p0, Lorg/vekendian/nexus/debug/DebugHost$10;->val$values:[Ljava/lang/String;

    array-length v2, v1

    if-ge v0, v2, :cond_17

    .line 344
    aget-object v1, v1, v0

    iget-object v2, p0, Lorg/vekendian/nexus/debug/DebugHost$10;->val$holder:[Ljava/lang/String;

    aget-object v2, v2, p1

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_14

    goto :goto_18

    :cond_14
    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    :cond_17
    const/4 v0, 0x0

    .line 349
    :goto_18
    iget-object v1, p0, Lorg/vekendian/nexus/debug/DebugHost$10;->val$holder:[Ljava/lang/String;

    iget-object v2, p0, Lorg/vekendian/nexus/debug/DebugHost$10;->val$values:[Ljava/lang/String;

    add-int/lit8 v0, v0, 0x1

    array-length v3, v2

    rem-int/2addr v0, v3

    aget-object v0, v2, v0

    aput-object v0, v1, p1

    .line 350
    iget-object v0, p0, Lorg/vekendian/nexus/debug/DebugHost$10;->val$button:Landroid/widget/Button;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, Lorg/vekendian/nexus/debug/DebugHost$10;->val$prefix:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lorg/vekendian/nexus/debug/DebugHost$10;->val$holder:[Ljava/lang/String;

    aget-object p1, v2, p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

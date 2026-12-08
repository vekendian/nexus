.class final Lorg/vekendian/nexus/link/LinkLua$Worker;
.super Ljava/lang/Object;
.source "LinkLua.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/vekendian/nexus/link/LinkLua;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "Worker"
.end annotation


# instance fields
.field error:Ljava/lang/Throwable;

.field result:Ljava/lang/String;

.field private final source:Ljava/lang/String;


# direct methods
.method constructor <init>(Ljava/lang/String;)V
    .registers 2

    .line 164
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 165
    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->source:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public run()V
    .registers 6

    .line 170
    :try_start_0
    const-string v0, "lua"

    const/4 v1, 0x1

    new-array v2, v1, [Ljava/lang/Class;

    const-class v3, Ljava/lang/String;

    const/4 v4, 0x0

    aput-object v3, v2, v4

    invoke-static {v0, v2}, Lorg/vekendian/nexus/link/LinkLua;->access$000(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    new-array v1, v1, [Ljava/lang/Object;

    iget-object v2, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->source:Ljava/lang/String;

    aput-object v2, v1, v4

    const/4 v2, 0x0

    invoke-virtual {v0, v2, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->result:Ljava/lang/String;
    :try_end_1d
    .catchall {:try_start_0 .. :try_end_1d} :catchall_1e

    goto :goto_21

    :catchall_1e
    move-exception v0

    .line 172
    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->error:Ljava/lang/Throwable;

    :goto_21
    return-void
.end method

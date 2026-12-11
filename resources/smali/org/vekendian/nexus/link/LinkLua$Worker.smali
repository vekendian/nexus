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

.field private final file:Z

.field result:Ljava/lang/String;

.field private final source:Ljava/lang/String;


# direct methods
.method constructor <init>(Ljava/lang/String;Z)V
    .registers 3

    .line 224
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 225
    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->source:Ljava/lang/String;

    .line 226
    iput-boolean p2, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->file:Z

    return-void
.end method


# virtual methods
.method public run()V
    .registers 9

    .line 230
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    .line 232
    :try_start_4
    iget-boolean v2, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->file:Z

    if-eqz v2, :cond_b

    const-string v2, "luaFile"

    goto :goto_d

    :cond_b
    const-string v2, "lua"

    :goto_d
    const/4 v3, 0x1

    new-array v4, v3, [Ljava/lang/Class;

    const-class v5, Ljava/lang/String;

    const/4 v6, 0x0

    aput-object v5, v4, v6

    invoke-static {v2, v4}, Lorg/vekendian/nexus/link/LinkLua;->access$000(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    const/4 v4, 0x0

    new-array v3, v3, [Ljava/lang/Object;

    iget-object v5, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->source:Ljava/lang/String;

    aput-object v5, v3, v6

    .line 233
    invoke-virtual {v2, v4, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    iput-object v2, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->result:Ljava/lang/String;
    :try_end_28
    .catchall {:try_start_4 .. :try_end_28} :catchall_29

    goto :goto_2c

    :catchall_29
    move-exception v2

    .line 235
    iput-object v2, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->error:Ljava/lang/Throwable;

    .line 237
    :goto_2c
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    sub-long v6, v2, v0

    .line 242
    iget-object v2, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->error:Ljava/lang/Throwable;

    if-nez v2, :cond_47

    .line 243
    iget-object v3, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->source:Ljava/lang/String;

    .line 244
    iget-object v2, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->result:Ljava/lang/String;

    if-nez v2, :cond_3e

    const-string v2, ""

    :cond_3e
    move-object v4, v2

    const-string v2, "ok"

    const-string v5, ""

    .line 243
    invoke-static/range {v0 .. v7}, Lorg/vekendian/nexus/link/LinkActivity;->record(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    goto :goto_5f

    .line 246
    :cond_47
    invoke-static {v2}, Lorg/vekendian/nexus/link/LinkLua;->access$100(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v5

    .line 247
    iget-object v2, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->error:Ljava/lang/Throwable;

    invoke-static {v2, v5}, Lorg/vekendian/nexus/link/LinkLua;->access$200(Ljava/lang/Throwable;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_56

    const-string v2, "interrupted"

    goto :goto_58

    :cond_56
    const-string v2, "error"

    .line 249
    :goto_58
    iget-object v3, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->source:Ljava/lang/String;

    const-string v4, ""

    invoke-static/range {v0 .. v7}, Lorg/vekendian/nexus/link/LinkActivity;->record(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    :goto_5f
    return-void
.end method

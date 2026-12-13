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

.field private final requestId:Ljava/lang/String;

.field result:Ljava/lang/String;

.field private final source:Ljava/lang/String;


# direct methods
.method constructor <init>(Ljava/lang/String;ZLjava/lang/String;)V
    .registers 4

    .line 276
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 277
    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->source:Ljava/lang/String;

    .line 278
    iput-boolean p2, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->file:Z

    if-nez p3, :cond_b

    .line 279
    const-string p3, ""

    :cond_b
    iput-object p3, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->requestId:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public run()V
    .registers 12

    .line 283
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    .line 285
    :try_start_4
    iget-boolean v0, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->file:Z

    if-eqz v0, :cond_b

    const-string v0, "luaFile"

    goto :goto_d

    :cond_b
    const-string v0, "lua"

    :goto_d
    const/4 v3, 0x1

    new-array v4, v3, [Ljava/lang/Class;

    const-class v5, Ljava/lang/String;

    const/4 v6, 0x0

    aput-object v5, v4, v6

    invoke-static {v0, v4}, Lorg/vekendian/nexus/link/LinkLua;->access$000(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    iget-object v4, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->source:Ljava/lang/String;

    new-array v3, v3, [Ljava/lang/Object;

    aput-object v4, v3, v6

    const/4 v4, 0x0

    .line 286
    invoke-virtual {v0, v4, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->result:Ljava/lang/String;
    :try_end_28
    .catchall {:try_start_4 .. :try_end_28} :catchall_29

    goto :goto_2c

    :catchall_29
    move-exception v0

    .line 288
    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->error:Ljava/lang/Throwable;

    .line 290
    :goto_2c
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    sub-long v9, v3, v1

    .line 295
    iget-boolean v0, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->file:Z

    if-eqz v0, :cond_39

    const-string v0, "run-file"

    goto :goto_3b

    :cond_39
    const-string v0, "run"

    :goto_3b
    move-object v4, v0

    .line 296
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->error:Ljava/lang/Throwable;

    if-nez v0, :cond_53

    .line 297
    iget-object v5, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->requestId:Ljava/lang/String;

    iget-object v6, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->source:Ljava/lang/String;

    .line 298
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->result:Ljava/lang/String;

    if-nez v0, :cond_4a

    const-string v0, ""

    :cond_4a
    move-object v7, v0

    const-string v8, ""

    .line 297
    const-string v3, "ok"

    invoke-static/range {v1 .. v10}, Lorg/vekendian/nexus/link/LinkActivity;->record(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    goto :goto_6e

    .line 300
    :cond_53
    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkLua;->access$100(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v8

    .line 301
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->error:Ljava/lang/Throwable;

    invoke-static {v0, v8}, Lorg/vekendian/nexus/link/LinkLua;->access$200(Ljava/lang/Throwable;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_62

    .line 302
    const-string v0, "interrupted"

    goto :goto_64

    :cond_62
    const-string v0, "error"

    :goto_64
    move-object v3, v0

    .line 303
    iget-object v5, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->requestId:Ljava/lang/String;

    iget-object v6, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->source:Ljava/lang/String;

    const-string v7, ""

    invoke-static/range {v1 .. v10}, Lorg/vekendian/nexus/link/LinkActivity;->record(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    :goto_6e
    return-void
.end method

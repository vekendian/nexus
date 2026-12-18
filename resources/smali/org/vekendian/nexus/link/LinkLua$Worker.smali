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

    const-string p3, ""

    .line 279
    :cond_b
    iput-object p3, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->requestId:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public run()V
    .registers 11

    .line 283
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    .line 285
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

    .line 286
    invoke-virtual {v2, v4, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    iput-object v2, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->result:Ljava/lang/String;
    :try_end_28
    .catchall {:try_start_4 .. :try_end_28} :catchall_29

    goto :goto_2c

    :catchall_29
    move-exception v2

    .line 288
    iput-object v2, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->error:Ljava/lang/Throwable;

    .line 290
    :goto_2c
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    sub-long v8, v2, v0

    .line 295
    iget-boolean v2, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->file:Z

    if-eqz v2, :cond_39

    const-string v2, "run-file"

    goto :goto_3b

    :cond_39
    const-string v2, "run"

    :goto_3b
    move-object v3, v2

    .line 296
    iget-object v2, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->error:Ljava/lang/Throwable;

    if-nez v2, :cond_53

    .line 297
    iget-object v4, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->requestId:Ljava/lang/String;

    iget-object v5, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->source:Ljava/lang/String;

    .line 298
    iget-object v2, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->result:Ljava/lang/String;

    if-nez v2, :cond_4a

    const-string v2, ""

    :cond_4a
    move-object v6, v2

    const-string v2, "ok"

    const-string v7, ""

    .line 297
    invoke-static/range {v0 .. v9}, Lorg/vekendian/nexus/link/LinkActivity;->record(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    goto :goto_6d

    .line 300
    :cond_53
    invoke-static {v2}, Lorg/vekendian/nexus/link/LinkLua;->access$100(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v7

    .line 301
    iget-object v2, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->error:Ljava/lang/Throwable;

    invoke-static {v2, v7}, Lorg/vekendian/nexus/link/LinkLua;->access$200(Ljava/lang/Throwable;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_62

    const-string v2, "interrupted"

    goto :goto_64

    :cond_62
    const-string v2, "error"

    .line 303
    :goto_64
    iget-object v4, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->requestId:Ljava/lang/String;

    iget-object v5, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->source:Ljava/lang/String;

    const-string v6, ""

    invoke-static/range {v0 .. v9}, Lorg/vekendian/nexus/link/LinkActivity;->record(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    :goto_6d
    return-void
.end method

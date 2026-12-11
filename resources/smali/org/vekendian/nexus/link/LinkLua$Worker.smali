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

    .line 200
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 201
    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->source:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public run()V
    .registers 9

    .line 205
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    :try_start_4
    const-string v2, "lua"

    const/4 v3, 0x1

    new-array v4, v3, [Ljava/lang/Class;

    .line 207
    const-class v5, Ljava/lang/String;

    const/4 v6, 0x0

    aput-object v5, v4, v6

    invoke-static {v2, v4}, Lorg/vekendian/nexus/link/LinkLua;->access$000(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    const/4 v4, 0x0

    new-array v3, v3, [Ljava/lang/Object;

    iget-object v5, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->source:Ljava/lang/String;

    aput-object v5, v3, v6

    invoke-virtual {v2, v4, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    iput-object v2, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->result:Ljava/lang/String;
    :try_end_21
    .catchall {:try_start_4 .. :try_end_21} :catchall_22

    goto :goto_25

    :catchall_22
    move-exception v2

    .line 209
    iput-object v2, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->error:Ljava/lang/Throwable;

    .line 211
    :goto_25
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    sub-long v6, v2, v0

    .line 216
    iget-object v2, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->error:Ljava/lang/Throwable;

    if-nez v2, :cond_40

    .line 217
    iget-object v3, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->source:Ljava/lang/String;

    .line 218
    iget-object v2, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->result:Ljava/lang/String;

    if-nez v2, :cond_37

    const-string v2, ""

    :cond_37
    move-object v4, v2

    const-string v2, "ok"

    const-string v5, ""

    .line 217
    invoke-static/range {v0 .. v7}, Lorg/vekendian/nexus/link/LinkActivity;->record(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    goto :goto_58

    .line 220
    :cond_40
    invoke-static {v2}, Lorg/vekendian/nexus/link/LinkLua;->access$100(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v5

    .line 221
    iget-object v2, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->error:Ljava/lang/Throwable;

    invoke-static {v2, v5}, Lorg/vekendian/nexus/link/LinkLua;->access$200(Ljava/lang/Throwable;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_4f

    const-string v2, "interrupted"

    goto :goto_51

    :cond_4f
    const-string v2, "error"

    .line 223
    :goto_51
    iget-object v3, p0, Lorg/vekendian/nexus/link/LinkLua$Worker;->source:Ljava/lang/String;

    const-string v4, ""

    invoke-static/range {v0 .. v7}, Lorg/vekendian/nexus/link/LinkActivity;->record(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    :goto_58
    return-void
.end method

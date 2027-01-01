.class public final Lorg/vekendian/nexus/lua/NexusLua$Watch;
.super Ljava/lang/Object;
.source "NexusLua.java"


# The `watch` category: builds nexus.watch and registers one function
# object per operation. Mirrors NexusLua$Modules; the difference is that
# every op here is a plain string call (no install-table shapes), and
# dispatch lands in LuaBridge.callWatch via NexusLua$Watch$Fn.
#
# Registers: p0 = script path, p1 = the nexus table, p2 = the script
# environment (unused here; kept for the shared install shape).
# .locals 4 -> v0 watch table, v1 key, v2 function object, v3 op name.


.method public static install(Ljava/lang/String;Lluaj/LuaValue;Lluaj/LuaValue;)V
    .locals 4

    if-eqz p1, :done

    new-instance v0, Lluaj/LuaTable;

    invoke-direct {v0}, Lluaj/LuaTable;-><init>()V

    const-string v1, "set"

    new-instance v2, Lorg/vekendian/nexus/lua/NexusLua$Watch$Fn;

    const-string v3, "watch.set"

    invoke-direct {v2, p0, v3}, Lorg/vekendian/nexus/lua/NexusLua$Watch$Fn;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v1, v2}, Lluaj/LuaValue;->i2(Ljava/lang/String;Lluaj/LuaValue;)V

    const-string v1, "list"

    new-instance v2, Lorg/vekendian/nexus/lua/NexusLua$Watch$Fn;

    const-string v3, "watch.list"

    invoke-direct {v2, p0, v3}, Lorg/vekendian/nexus/lua/NexusLua$Watch$Fn;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v1, v2}, Lluaj/LuaValue;->i2(Ljava/lang/String;Lluaj/LuaValue;)V

    const-string v1, "events"

    new-instance v2, Lorg/vekendian/nexus/lua/NexusLua$Watch$Fn;

    const-string v3, "watch.events"

    invoke-direct {v2, p0, v3}, Lorg/vekendian/nexus/lua/NexusLua$Watch$Fn;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v1, v2}, Lluaj/LuaValue;->i2(Ljava/lang/String;Lluaj/LuaValue;)V

    const-string v1, "clear"

    new-instance v2, Lorg/vekendian/nexus/lua/NexusLua$Watch$Fn;

    const-string v3, "watch.clear"

    invoke-direct {v2, p0, v3}, Lorg/vekendian/nexus/lua/NexusLua$Watch$Fn;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v1, v2}, Lluaj/LuaValue;->i2(Ljava/lang/String;Lluaj/LuaValue;)V

    const-string v1, "watch"

    invoke-virtual {p1, v1, v0}, Lluaj/LuaValue;->i2(Ljava/lang/String;Lluaj/LuaValue;)V

    :done
    return-void
.end method

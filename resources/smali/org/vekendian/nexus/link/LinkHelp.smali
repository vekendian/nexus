.class public final Lorg/vekendian/nexus/link/LinkHelp;
.super Ljava/lang/Object;
.source "LinkHelp.java"


# static fields
.field private static final BODY:Ljava/lang/String; = "Nexus Link v1\nhttp://127.0.0.1:%d/v1\n\nAuth\n  Authorization: Bearer <token>\n  Only /v1/health is open. /v1/help, /v1/rules and /v1/run need the token.\n  The token is shown in Nexus > Settings > Nexus Link > Server.\n\nEndpoints\n  GET  /v1/health   liveness + the documentation URLs (no token)\n  GET  /v1/help     this text\n  GET  /v1/rules    the operating rules\n  POST /v1/run      body = Lua source (text/plain, <= 65536 bytes)\n\nMCP\n  If your client has the Nexus MCP server configured, use its tools\n  directly instead of driving curl. They are thin wrappers over this\n  API, so the same rules apply:\n    nexus_health          probe the link (no token needed)\n    nexus_help            this text\n    nexus_rules           /v1/rules\n    nexus_run             run one Lua chunk            {source}\n    nexus_run_file        run a local .lua file        {path}\n    nexus_target          attached package + target info\n    nexus_memory_search   gg.searchNumber -> addresses {value,type,ranges,limit}\n    nexus_memory_read     gg.getValues at an address    {address,type,count}\n    nexus_memory_write    gg.setValues                  {address,type,value}\n  Install or repair the config with:\n    bash install-mcp.sh --url http://127.0.0.1:%d --token <token>\n  Restart the client afterwards so the server appears in its MCP list.\n\nRun\n  curl -s --data-binary \'return gg.VERSION\' \\\n       -H \'Authorization: Bearer <token>\' \\\n       http://127.0.0.1:%d/v1/run\n\n  One Lua chunk per request. Its return value comes back as \"result\"\n  (tables are serialized). print() output is not returned.\n  The run is synchronous: the reply arrives when the chunk ends.\n  One run at a time; see /v1/rules.\n\nEnvironment\n  gg.*        full GameGuardian API (see the reference below)\n  nexus.*     nexus.version, nexus.modules.*\n  luajava.*   bindClass, newInstance, astable, toArray, createProxy, loadDex\n  package, require, debug, safe io/os\n\nErrors\n  409 {\"error\":\"script-running\",\"script\":\"<label>\",\"hint\":\"...\"}\n  409 {\"error\":\"stuck\",\"hint\":\"...\"}\n  401 wrong or missing token\n  400 body too large or malformed\n"


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static render(I)Ljava/lang/String;
    .registers 2

    const/4 v0, 0x0

    .line 80
    invoke-static {p0, v0}, Lorg/vekendian/nexus/link/LinkHelp;->render(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static render(ILjava/lang/String;)Ljava/lang/String;
    .registers 5

    const/4 v0, 0x3

    new-array v0, v0, [Ljava/lang/Object;

    .line 85
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/4 v2, 0x0

    aput-object v1, v0, v2

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/4 v2, 0x1

    aput-object v1, v0, v2

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    const/4 v1, 0x2

    aput-object p0, v0, v1

    const-string p0, "Nexus Link v1\nhttp://127.0.0.1:%d/v1\n\nAuth\n  Authorization: Bearer <token>\n  Only /v1/health is open. /v1/help, /v1/rules and /v1/run need the token.\n  The token is shown in Nexus > Settings > Nexus Link > Server.\n\nEndpoints\n  GET  /v1/health   liveness + the documentation URLs (no token)\n  GET  /v1/help     this text\n  GET  /v1/rules    the operating rules\n  POST /v1/run      body = Lua source (text/plain, <= 65536 bytes)\n\nMCP\n  If your client has the Nexus MCP server configured, use its tools\n  directly instead of driving curl. They are thin wrappers over this\n  API, so the same rules apply:\n    nexus_health          probe the link (no token needed)\n    nexus_help            this text\n    nexus_rules           /v1/rules\n    nexus_run             run one Lua chunk            {source}\n    nexus_run_file        run a local .lua file        {path}\n    nexus_target          attached package + target info\n    nexus_memory_search   gg.searchNumber -> addresses {value,type,ranges,limit}\n    nexus_memory_read     gg.getValues at an address    {address,type,count}\n    nexus_memory_write    gg.setValues                  {address,type,value}\n  Install or repair the config with:\n    bash install-mcp.sh --url http://127.0.0.1:%d --token <token>\n  Restart the client afterwards so the server appears in its MCP list.\n\nRun\n  curl -s --data-binary \'return gg.VERSION\' \\\n       -H \'Authorization: Bearer <token>\' \\\n       http://127.0.0.1:%d/v1/run\n\n  One Lua chunk per request. Its return value comes back as \"result\"\n  (tables are serialized). print() output is not returned.\n  The run is synchronous: the reply arrives when the chunk ends.\n  One run at a time; see /v1/rules.\n\nEnvironment\n  gg.*        full GameGuardian API (see the reference below)\n  nexus.*     nexus.version, nexus.modules.*\n  luajava.*   bindClass, newInstance, astable, toArray, createProxy, loadDex\n  package, require, debug, safe io/os\n\nErrors\n  409 {\"error\":\"script-running\",\"script\":\"<label>\",\"hint\":\"...\"}\n  409 {\"error\":\"stuck\",\"hint\":\"...\"}\n  401 wrong or missing token\n  400 body too large or malformed\n"

    invoke-static {p0, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    if-eqz p1, :cond_49

    .line 86
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_2b

    goto :goto_49

    .line 89
    :cond_2b
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "\nLua API\n\n"

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "\n"

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 87
    :cond_49
    :goto_49
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "\nLua API\n  (the in-app help text could not be read)\n"

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

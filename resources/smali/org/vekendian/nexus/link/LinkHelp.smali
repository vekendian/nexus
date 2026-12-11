.class public final Lorg/vekendian/nexus/link/LinkHelp;
.super Ljava/lang/Object;
.source "LinkHelp.java"


# static fields
.field private static final BODY:Ljava/lang/String; = "Nexus Link v1\nhttp://127.0.0.1:%d/v1\n\nAuth\n  Authorization: Bearer <token>\n  Only /v1/health is open. /v1/help, /v1/rules, /v1/run and /v1/run-file need the token.\n  The token is shown in Nexus > Settings > Nexus Link > Server.\n\nEndpoints\n  GET  /v1/health   liveness + the documentation URLs (no token)\n  GET  /v1/help     this text\n  GET  /v1/rules    the operating rules\n  POST /v1/run      body = Lua source (text/plain, <= 65536 bytes)\n  POST /v1/run-file body = absolute path to a script file on this device\n\nRun\n  curl -s --data-binary \'return gg.VERSION\' \\\n       -H \'Authorization: Bearer <token>\' \\\n       http://127.0.0.1:%d/v1/run\n\n  One Lua chunk per request. Its return value comes back as \"result\"\n  (tables are serialized). print() output is not returned.\n  The run is synchronous: the reply arrives when the chunk ends.\n  One run at a time; see /v1/rules.\n\nEnvironment\n  gg.*        full GameGuardian API\n  nexus.*     nexus.version, nexus.modules.*\n  package, require, debug, safe io/os\n\nErrors\n  409 {\"error\":\"script-running\",\"script\":\"<label>\",\"hint\":\"...\"}\n  409 {\"error\":\"stuck\",\"hint\":\"...\"}\n  401 wrong or missing token\n  400 body too large or malformed\n"


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static render(I)Ljava/lang/String;
    .registers 4

    const/4 v0, 0x2

    new-array v0, v0, [Ljava/lang/Object;

    .line 57
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/4 v2, 0x0

    aput-object v1, v0, v2

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    const/4 v1, 0x1

    aput-object p0, v0, v1

    const-string p0, "Nexus Link v1\nhttp://127.0.0.1:%d/v1\n\nAuth\n  Authorization: Bearer <token>\n  Only /v1/health is open. /v1/help, /v1/rules, /v1/run and /v1/run-file need the token.\n  The token is shown in Nexus > Settings > Nexus Link > Server.\n\nEndpoints\n  GET  /v1/health   liveness + the documentation URLs (no token)\n  GET  /v1/help     this text\n  GET  /v1/rules    the operating rules\n  POST /v1/run      body = Lua source (text/plain, <= 65536 bytes)\n  POST /v1/run-file body = absolute path to a script file on this device\n\nRun\n  curl -s --data-binary \'return gg.VERSION\' \\\n       -H \'Authorization: Bearer <token>\' \\\n       http://127.0.0.1:%d/v1/run\n\n  One Lua chunk per request. Its return value comes back as \"result\"\n  (tables are serialized). print() output is not returned.\n  The run is synchronous: the reply arrives when the chunk ends.\n  One run at a time; see /v1/rules.\n\nEnvironment\n  gg.*        full GameGuardian API\n  nexus.*     nexus.version, nexus.modules.*\n  package, require, debug, safe io/os\n\nErrors\n  409 {\"error\":\"script-running\",\"script\":\"<label>\",\"hint\":\"...\"}\n  409 {\"error\":\"stuck\",\"hint\":\"...\"}\n  401 wrong or missing token\n  400 body too large or malformed\n"

    invoke-static {p0, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

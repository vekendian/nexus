.class public final Lorg/vekendian/nexus/link/LinkHelp;
.super Ljava/lang/Object;
.source "LinkHelp.java"


# static fields
.field private static final BODY:Ljava/lang/String; = "Nexus Link v1\n%s://%s:%d/v1\n\nAuth\n  Authorization: Bearer <token>\n  Only /v1/health is open. /v1/help, /v1/rules, /v1/run and /v1/run-file need the token.\n  The token is shown in Nexus > Settings > Nexus Link > Server.\n  Wireless (Wi-Fi) mode serves the same routes over HTTPS on the phone\'s Wi-Fi address only, with the server certificate pinned by its SHA-256 fingerprint. Plain HTTP on a network address is never served; a client must pin the fingerprint shown in the Server dialog.\n\nEndpoints\n  GET  /v1/health   liveness + the documentation URLs (no token)\n  GET  /v1/help     this text\n  GET  /v1/rules    the operating rules\n  POST /v1/run      body = Lua source (text/plain, <= 65536 bytes)\n  POST /v1/run-file body = absolute path to a script file on this device\n  POST /v1/cancel     interrupt the running agent run (never a user script)\n  POST /v1/runs       async job: body = Lua source, ?kind=file|run&format=json&timeout_ms=N -> 202 {id}\n  GET  /v1/runs       job summaries\n  GET  /v1/runs/{id}  one job (status/result)\n  GET  /v1/runs/{id}/result\n  DELETE /v1/runs/{id}  cancel one job\n  POST /v1/watch      body = key=value lines: address=0x..|module=lib.so&offset=0x.., type=r|w|rw|x, len=1|2|4|8, backtrace=true, mode=count|sampled|full\n                      address/offset require 0x; bad type/len/mode/address -> 400 {\"ok\":false,\"error\":\"bad watch ...\"}\n  GET  /v1/watch      watch specs {id,address|module+offset,type,len,status,hits,lost}\n  GET  /v1/watch/{id}/events?since=N\n  DELETE /v1/watch/{id}\n  Run options: ?timeout_ms=N (504 on expiry), ?format=json on /v1/run (JSON result), X-Request-Id echoed in Activity\n\nRun\n  curl -s --data-binary \'return gg.VERSION\' \\\n       -H \'Authorization: Bearer <token>\' \\\n       %s://%s:%d/v1/run\n\n  One Lua chunk per request. Its return value comes back as \"result\"\n  (tables are serialized). print() output is not returned.\n  The run is synchronous: the reply arrives when the chunk ends.\n  One run at a time; see /v1/rules.\n\nEnvironment\n  gg.*        full GameGuardian API\n  nexus.*     nexus.version, nexus.modules.*\n  package, require, debug, safe io/os\n\nErrors\n  409 {\"error\":\"script-running\",\"script\":\"<label>\",\"hint\":\"...\"}\n  409 {\"error\":\"stuck\",\"hint\":\"...\"}\n  401 wrong or missing token\n  400 body too large or malformed\n"


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 18
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static render(I)Ljava/lang/String;
    .registers 3

    const-string v0, "127.0.0.1"

    const/4 v1, 0x0

    .line 72
    invoke-static {v0, p0, v1}, Lorg/vekendian/nexus/link/LinkHelp;->render(Ljava/lang/String;IZ)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static render(Ljava/lang/String;IZ)Ljava/lang/String;
    .registers 6

    if-eqz p2, :cond_5

    const-string p2, "https"

    goto :goto_7

    :cond_5
    const-string p2, "http"

    :goto_7
    const/4 v0, 0x6

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    aput-object p2, v0, v1

    const/4 v1, 0x1

    aput-object p0, v0, v1

    const/4 v1, 0x2

    .line 77
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    aput-object v2, v0, v1

    const/4 v1, 0x3

    aput-object p2, v0, v1

    const/4 p2, 0x4

    aput-object p0, v0, p2

    const/4 p0, 0x5

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    aput-object p1, v0, p0

    const-string p0, "Nexus Link v1\n%s://%s:%d/v1\n\nAuth\n  Authorization: Bearer <token>\n  Only /v1/health is open. /v1/help, /v1/rules, /v1/run and /v1/run-file need the token.\n  The token is shown in Nexus > Settings > Nexus Link > Server.\n  Wireless (Wi-Fi) mode serves the same routes over HTTPS on the phone\'s Wi-Fi address only, with the server certificate pinned by its SHA-256 fingerprint. Plain HTTP on a network address is never served; a client must pin the fingerprint shown in the Server dialog.\n\nEndpoints\n  GET  /v1/health   liveness + the documentation URLs (no token)\n  GET  /v1/help     this text\n  GET  /v1/rules    the operating rules\n  POST /v1/run      body = Lua source (text/plain, <= 65536 bytes)\n  POST /v1/run-file body = absolute path to a script file on this device\n  POST /v1/cancel     interrupt the running agent run (never a user script)\n  POST /v1/runs       async job: body = Lua source, ?kind=file|run&format=json&timeout_ms=N -> 202 {id}\n  GET  /v1/runs       job summaries\n  GET  /v1/runs/{id}  one job (status/result)\n  GET  /v1/runs/{id}/result\n  DELETE /v1/runs/{id}  cancel one job\n  POST /v1/watch      body = key=value lines: address=0x..|module=lib.so&offset=0x.., type=r|w|rw|x, len=1|2|4|8, backtrace=true, mode=count|sampled|full\n                      address/offset require 0x; bad type/len/mode/address -> 400 {\"ok\":false,\"error\":\"bad watch ...\"}\n  GET  /v1/watch      watch specs {id,address|module+offset,type,len,status,hits,lost}\n  GET  /v1/watch/{id}/events?since=N\n  DELETE /v1/watch/{id}\n  Run options: ?timeout_ms=N (504 on expiry), ?format=json on /v1/run (JSON result), X-Request-Id echoed in Activity\n\nRun\n  curl -s --data-binary \'return gg.VERSION\' \\\n       -H \'Authorization: Bearer <token>\' \\\n       %s://%s:%d/v1/run\n\n  One Lua chunk per request. Its return value comes back as \"result\"\n  (tables are serialized). print() output is not returned.\n  The run is synchronous: the reply arrives when the chunk ends.\n  One run at a time; see /v1/rules.\n\nEnvironment\n  gg.*        full GameGuardian API\n  nexus.*     nexus.version, nexus.modules.*\n  package, require, debug, safe io/os\n\nErrors\n  409 {\"error\":\"script-running\",\"script\":\"<label>\",\"hint\":\"...\"}\n  409 {\"error\":\"stuck\",\"hint\":\"...\"}\n  401 wrong or missing token\n  400 body too large or malformed\n"

    invoke-static {p0, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

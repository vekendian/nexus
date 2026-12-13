.class final Lorg/vekendian/nexus/link/LinkPrompt;
.super Ljava/lang/Object;
.source "LinkPrompt.java"


# static fields
.field static final RAW_BASE:Ljava/lang/String; = "https://raw.githubusercontent.com/vekendian/nexus/main"

.field static final REPO:Ljava/lang/String; = "https://github.com/vekendian/nexus.git"


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 33
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static line(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;
    .registers 5

    .line 42
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Install and verify the Nexus Link MCP server from its remote installer \u2014 run this command exactly as written, then confirm the check passes: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 46
    const-string v1, "curl -fsSL https://raw.githubusercontent.com/vekendian/nexus/main/install-mcp.sh | bash -s -- --from-url https://raw.githubusercontent.com/vekendian/nexus/main/nexus_mcp.py "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    const-string v1, "--url http://"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p0, 0x3a

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, " --token "

    .line 56
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, " --check"

    .line 57
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method static usage(Ljava/lang/String;I)Ljava/lang/String;
    .registers 4

    .line 69
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Use the installed Nexus MCP server (tools named nexus_*): start with nexus_health, then nexus_target to see the attached process. For memory work call nexus_run with one Lua chunk and return its value (print output is not returned); add timeout_ms for long searches and format=json for structured results. If a run says a user script is running, ask me to stop it: never retry in a loop and never stop it yourself. For long work use nexus_run_async, then nexus_run_status and nexus_run_result. Nexus Link: http://"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 81
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p0, 0x3a

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 82
    const-string p0, " \u2014 the token is already in your MCP config; do not ask me for it and do not print it."

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.class public final Lorg/vekendian/nexus/link/LinkRules;
.super Ljava/lang/Object;
.source "LinkRules.java"


# static fields
.field private static final BODY:Ljava/lang/String; = "Nexus Link v1 - operating rules\n\n1. One command per request. Send exactly one Lua chunk per POST /v1/run.\n2. One run at a time. A new run interrupts the previous agent run; do not\n   expect a long run to survive.\n3. A user script has priority. If POST /v1/run returns 409 script-running,\n   ask the user to stop that script, then retry. Do not retry in a loop and\n   never try to stop a user script yourself.\n4. Interrupts only land where the script checks them (gg.sleep, blocking\n   calls). Avoid unbounded loops; a run that ignores the interrupt turns the\n   next request into 409 stuck.\n5. A run has full gg.* access. Treat the token as control of this device\n   session and do not share it.\n6. require resolves through GameGuardian\'s package library. Do not assume it\n   can load a local file path.\n7. Paths must be absolute.\n8. Loopback only. Do not attempt to reach the listener from another host.\n9. print() output is not returned; return a value instead.\n"


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static render()Ljava/lang/String;
    .registers 1

    .line 41
    const-string v0, "Nexus Link v1 - operating rules\n\n1. One command per request. Send exactly one Lua chunk per POST /v1/run.\n2. One run at a time. A new run interrupts the previous agent run; do not\n   expect a long run to survive.\n3. A user script has priority. If POST /v1/run returns 409 script-running,\n   ask the user to stop that script, then retry. Do not retry in a loop and\n   never try to stop a user script yourself.\n4. Interrupts only land where the script checks them (gg.sleep, blocking\n   calls). Avoid unbounded loops; a run that ignores the interrupt turns the\n   next request into 409 stuck.\n5. A run has full gg.* access. Treat the token as control of this device\n   session and do not share it.\n6. require resolves through GameGuardian\'s package library. Do not assume it\n   can load a local file path.\n7. Paths must be absolute.\n8. Loopback only. Do not attempt to reach the listener from another host.\n9. print() output is not returned; return a value instead.\n"

    return-object v0
.end method

package org.vekendian.nexus.link;

/**
 * The {@code /v1/rules} text.
 *
 * <p>The contract an agent is expected to have read before it runs anything.
 * It exists because every rule here was a way an agent could hang or fight the
 * user: two chunks in one request, a retry loop against a busy script, a run
 * that ignores its interrupt, a token pasted into a chat log.
 *
 * <p>Java for the same reason as {@link LinkHelp}: English protocol text, one
 * copy, read by the server and the tests together.
 */
public final class LinkRules {

    private LinkRules() {
    }

    private static final String BODY =
            "Nexus Link v1 - operating rules\n"
            + "\n"
            + "1. One command per request. Send exactly one Lua chunk per POST /v1/run.\n"
            + "2. One run at a time. A new run interrupts the previous agent run; do not\n"
            + "   expect a long run to survive.\n"
            + "3. A user script has priority. If POST /v1/run returns 409 script-running,\n"
            + "   ask the user to stop that script, then retry. Do not retry in a loop and\n"
            + "   never try to stop a user script yourself.\n"
            + "4. Interrupts only land where the script checks them (gg.sleep, blocking\n"
            + "   calls). Avoid unbounded loops; a run that ignores the interrupt turns the\n"
            + "   next request into 409 stuck.\n"
            + "5. A run has full gg.* access. Treat the token as control of this device\n"
            + "   session and do not share it.\n"
            + "6. require resolves through GameGuardian's package library. Do not assume it\n"
            + "   can load a local file path.\n"
            + "7. Paths must be absolute.\n"
            + "8. Loopback only. Do not attempt to reach the listener from another host.\n"
            + "9. print() output is not returned; return a value instead.\n";

    /** No port in this text: the rules are the same on every listener. */
    public static String render() {
        return BODY;
    }
}

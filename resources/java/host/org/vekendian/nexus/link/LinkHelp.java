package org.vekendian.nexus.link;

/**
 * The {@code /v1/help} text.
 *
 * <p>Protocol documentation, not UI copy: it is in Java rather than
 * {@code nexus_strings.xml} because it is English by contract (an agent parses
 * it), it carries no translation, and the duplicate-wording test must not
 * govern it. The server, the tests and the dialog read this one string.
 *
 * <p>{@link #render(int)} substitutes the live port, so a document fetched from
 * the listener always names the address it was fetched from.
 */
public final class LinkHelp {

    private LinkHelp() {
    }

    private static final String BODY =
            "Nexus Link v1\n"
            + "http://127.0.0.1:%d/v1\n"
            + "\n"
            + "Auth\n"
            + "  Authorization: Bearer <token>\n"
            + "  Only /v1/health is open. /v1/help, /v1/rules, /v1/run and /v1/run-file need the token.\n"
            + "  The token is shown in Nexus > Settings > Nexus Link > Server.\n"
            + "\n"
            + "Endpoints\n"
            + "  GET  /v1/health   liveness + the documentation URLs (no token)\n"
            + "  GET  /v1/help     this text\n"
            + "  GET  /v1/rules    the operating rules\n"
            + "  POST /v1/run      body = Lua source (text/plain, <= 65536 bytes)\n"
            + "  POST /v1/run-file body = absolute path to a script file on this device\n"
            + "\n"
            + "Run\n"
            + "  curl -s --data-binary 'return gg.VERSION' \\\n"
            + "       -H 'Authorization: Bearer <token>' \\\n"
            + "       http://127.0.0.1:%d/v1/run\n"
            + "\n"
            + "  One Lua chunk per request. Its return value comes back as \"result\"\n"
            + "  (tables are serialized). print() output is not returned.\n"
            + "  The run is synchronous: the reply arrives when the chunk ends.\n"
            + "  One run at a time; see /v1/rules.\n"
            + "\n"
            + "Environment\n"
            + "  gg.*        full GameGuardian API\n"
            + "  nexus.*     nexus.version, nexus.modules.*\n"
            + "  package, require, debug, safe io/os\n"
            + "\n"
            + "Errors\n"
            + "  409 {\"error\":\"script-running\",\"script\":\"<label>\",\"hint\":\"...\"}\n"
            + "  409 {\"error\":\"stuck\",\"hint\":\"...\"}\n"
            + "  401 wrong or missing token\n"
            + "  400 body too large or malformed\n";

    public static String render(int port) {
        return String.format(BODY, port, port);
    }
}

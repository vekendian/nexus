package org.vekendian.nexus.link;

/**
 * The {@code /v1/help} text.
 *
 * <p>Protocol documentation, not UI copy: it is in Java rather than
 * {@code nexus_strings.xml} because it is English by contract (an agent parses
 * it), it carries no translation, and the duplicate-wording test must not
 * govern it. The server, the tests and the dialog read this one string.
 *
 * <p>{@code render(host, port, wireless)} substitutes the live address, so a
 * document fetched from the listener always names the address it was fetched
 * from, in the scheme that listener actually serves (http on loopback,
 * https on Wi-Fi).
 */
public final class LinkHelp {

    private LinkHelp() {
    }

    private static final String BODY =
            "Nexus Link v1\n"
            + "%s://%s:%d/v1\n"
            + "\n"
            + "Auth\n"
            + "  Authorization: Bearer <token>\n"
            + "  Only /v1/health is open. /v1/help, /v1/rules, /v1/run and /v1/run-file need the token.\n"
            + "  The token is shown in Nexus > Settings > Nexus Link > Server.\n"
            + "  Wireless (Wi-Fi) mode serves the same routes over HTTPS on the phone's Wi-Fi address only, with the server certificate pinned by its SHA-256 fingerprint. Plain HTTP on a network address is never served; a client must pin the fingerprint shown in the Server dialog.\n"
            + "\n"
            + "Endpoints\n"
            + "  GET  /v1/health   liveness + the documentation URLs (no token)\n"
            + "  GET  /v1/help     this text\n"
            + "  GET  /v1/rules    the operating rules\n"
            + "  POST /v1/run      body = Lua source (text/plain, <= 65536 bytes)\n"
            + "  POST /v1/run-file body = absolute path to a script file on this device\n"
            + "  POST /v1/cancel     interrupt the running agent run (never a user script)\n"
            + "  POST /v1/runs       async job: body = Lua source, ?kind=file|run&format=json&timeout_ms=N -> 202 {id}\n"
            + "  GET  /v1/runs       job summaries\n"
            + "  GET  /v1/runs/{id}  one job (status/result)\n"
            + "  GET  /v1/runs/{id}/result\n"
            + "  DELETE /v1/runs/{id}  cancel one job\n"
            + "  POST /v1/watch      body = key=value lines: address=0x..|module=lib.so&offset=0x.., type=r|w|rw|x, len=1|2|4|8, backtrace=true, mode=count|sampled|full\n"
            + "                      address/offset require 0x; bad type/len/mode/address -> 400 {\"ok\":false,\"error\":\"bad watch ...\"}\n"
            + "  GET  /v1/watch      watch specs {id,address|module+offset,type,len,status,hits,lost}\n"
            + "  GET  /v1/watch/{id}/events?since=N\n"
            + "  DELETE /v1/watch/{id}\n"
            + "  Run options: ?timeout_ms=N (504 on expiry), ?format=json on /v1/run (JSON result), X-Request-Id echoed in Activity\n"
            + "\n"
            + "Run\n"
            + "  curl -s --data-binary 'return gg.VERSION' \\\n"
            + "       -H 'Authorization: Bearer <token>' \\\n"
            + "       %s://%s:%d/v1/run\n"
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
        return render("127.0.0.1", port, false);
    }

    public static String render(String host, int port, boolean wireless) {
        String scheme = wireless ? "https" : "http";
        return String.format(BODY, scheme, host, port, scheme, host, port);
    }
}

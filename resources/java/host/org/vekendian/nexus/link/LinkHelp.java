package org.vekendian.nexus.link;

/**
 * The {@code /v1/help} text.
 *
 * <p>Protocol documentation, not UI copy: it is in Java rather than
 * {@code nexus_strings.xml} because it is English by contract (an agent parses
 * it), it carries no translation, and the duplicate-wording test must not
 * govern it. The server, the tests and the dialog read this one string.
 *
 * <p>{@link #render(int, String)} substitutes the live port, so a document
 * fetched from the listener always names the address it was fetched from, and
 * appends the same Lua surface the in-app help shows. That surface is passed in
 * rather than copied here: {@code nexus_str_lua_help} is the one place the
 * {@code gg.*} and {@code nexus.*} reference is written, so an agent reading
 * {@code /v1/help} learns what exists without probing for it and the two
 * documents cannot drift apart.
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
            + "  Only /v1/health is open. /v1/help, /v1/rules and /v1/run need the token.\n"
            + "  The token is shown in Nexus > Settings > Nexus Link > Server.\n"
            + "\n"
            + "Endpoints\n"
            + "  GET  /v1/health   liveness + the documentation URLs (no token)\n"
            + "  GET  /v1/help     this text\n"
            + "  GET  /v1/rules    the operating rules\n"
            + "  POST /v1/run      body = Lua source (text/plain, <= 65536 bytes)\n"
            + "\n"
            + "MCP\n"
            + "  If your client has the Nexus MCP server configured, use its tools\n"
            + "  directly instead of driving curl. They are thin wrappers over this\n"
            + "  API, so the same rules apply:\n"
            + "    nexus_health          probe the link (no token needed)\n"
            + "    nexus_help            this text\n"
            + "    nexus_rules           /v1/rules\n"
            + "    nexus_run             run one Lua chunk            {source}\n"
            + "    nexus_run_file        run a local .lua file        {path}\n"
            + "    nexus_target          attached package + target info\n"
            + "    nexus_memory_search   gg.searchNumber -> addresses {value,type,ranges,limit}\n"
            + "    nexus_memory_read     gg.getValues at an address    {address,type,count}\n"
            + "    nexus_memory_write    gg.setValues                  {address,type,value}\n"
            + "  Install or repair the config with:\n"
            + "    bash install-mcp.sh --url http://127.0.0.1:%d --token <token>\n"
            + "  Restart the client afterwards so the server appears in its MCP list.\n"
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
            + "  gg.*        full GameGuardian API (see the reference below)\n"
            + "  nexus.*     nexus.version, nexus.modules.*\n"
            + "  luajava.*   bindClass, newInstance, astable, toArray, createProxy, loadDex\n"
            + "  package, require, debug, safe io/os\n"
            + "\n"
            + "Errors\n"
            + "  409 {\"error\":\"script-running\",\"script\":\"<label>\",\"hint\":\"...\"}\n"
            + "  409 {\"error\":\"stuck\",\"hint\":\"...\"}\n"
            + "  401 wrong or missing token\n"
            + "  400 body too large or malformed\n";

    /** Protocol text alone; used where no resource is reachable. */
    public static String render(int port) {
        return render(port, null);
    }

    /** Protocol text plus the Lua reference, when the host could read it. */
    public static String render(int port, String luaReference) {
        String body = String.format(BODY, port, port, port);
        if (luaReference == null || luaReference.trim().length() == 0) {
            return body + "\nLua API\n  (the in-app help text could not be read)\n";
        }
        return body + "\nLua API\n\n" + luaReference.trim() + "\n";
    }
}

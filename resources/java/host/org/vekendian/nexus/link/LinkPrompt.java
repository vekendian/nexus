package org.vekendian.nexus.link;

/**
 * The two lines a user hands an agent.
 *
 * <p>The <b>install prompt</b> ({@link #line}) is what gets the MCP server
 * installed on a machine with no checkout: it leads with the intent so a
 * chat model reads it as an instruction rather than a command fragment,
 * then runs the remote installer by URL — curl-piped with an explicit
 * {@code --from-url}, so the agent needs neither git nor a clone, and the
 * copy that lands is the same file the installer itself came from. The
 * token is in the line on purpose, which is why the dialog labels the
 * block and copies it rather than printing it into a log.
 *
 * <p>The <b>usage prompt</b> ({@link #usage}) is for after the install:
 * how to drive the tools that are now in the agent's client config. It
 * deliberately carries no token — the config already has it, and a prompt
 * pasted into a chat is no place to repeat a secret.
 *
 * <p>{@link #REPO} and {@link #RAW_BASE} mirror {@code REPO_URL} and
 * {@code RAW_BASE} in {@code install-mcp.sh}; {@code tests/test_link.py}
 * asserts the constants and the lead sentence match, so the dialog and
 * the script cannot drift apart.
 */
final class LinkPrompt {

    /** Keep in sync with REPO_URL in install-mcp.sh. */
    static final String REPO = "https://github.com/vekendian/nexus.git";

    /** Keep in sync with RAW_BASE in install-mcp.sh. */
    static final String RAW_BASE = "https://raw.githubusercontent.com/vekendian/nexus/main";

    private LinkPrompt() {
    }

    /**
     * @param address the bound address, e.g. {@code 127.0.0.1}
     * @param port    the listening port
     * @param token   the bearer token
     */
    static String line(String address, int port, String token) {
        return line(address, port, token, null);
    }

    /**
     * @param fingerprint the TLS certificate fingerprint in wireless mode
     *                    (https, pinned), or null/empty for loopback http
     */
    static String line(String address, int port, String token, String fingerprint) {
        StringBuilder out = new StringBuilder();
        // Keep this lead in sync with prompt_line() in install-mcp.sh.
        out.append("Install and verify the Nexus Link MCP server from its remote installer — run this command exactly as written, then confirm the check passes: ");
        if (RAW_BASE.length() > 0) {
            out.append("curl -fsSL ").append(RAW_BASE).append("/install-mcp.sh")
               .append(" | bash -s -- --from-url ").append(RAW_BASE)
               .append("/nexus_mcp.py ");
        } else if (REPO.length() > 0) {
            out.append("git clone ").append(REPO)
               .append(" /tmp/nexus-mcp && bash /tmp/nexus-mcp/install-mcp.sh ");
        } else {
            out.append("bash install-mcp.sh ");
        }
        boolean secure = fingerprint != null && fingerprint.length() > 0;
        out.append("--url ").append(secure ? "https://" : "http://")
           .append(address).append(':').append(port)
           .append(" --token ").append(token);
        if (secure) {
            out.append(" --tls-fingerprint ").append(fingerprint);
        }
        out.append(" --check");
        return out.toString();
    }

    /**
     * The after-install prompt: how to use the nexus_* tools. No token —
     * the MCP client config written by the installer already carries it.
     *
     * @param address the bound address, e.g. {@code 127.0.0.1}
     * @param port    the listening port
     */
    static String usage(String address, int port) {
        return usage(address, port, false);
    }

    static String usage(String address, int port, boolean secure) {
        StringBuilder out = new StringBuilder();
        // Keep this wording in sync with usage_prompt() in install-mcp.sh.
        out.append("Use the installed Nexus MCP server (tools named nexus_*): "
                + "start with nexus_health, then nexus_target to see the "
                + "attached process. For memory work call nexus_run with one "
                + "Lua chunk and return its value (print output is not "
                + "returned); add timeout_ms for long searches and "
                + "format=json for structured results. If a run says a user "
                + "script is running, ask me to stop it: never retry in a "
                + "loop and never stop it yourself. For long work use "
                + "nexus_run_async, then nexus_run_status and "
                + "nexus_run_result. Nexus Link: ");
        out.append(secure ? "https://" : "http://");
        out.append(address).append(':').append(port);
        out.append(" — the token is already in your MCP config; do not ask "
                + "me for it and do not print it.");
        return out.toString();
    }
}

package org.vekendian.nexus.link;

/**
 * The single line the user hands an agent.
 *
 * <p>One line, because that is what a person pastes into a chat window, and
 * because the same string has to work when it is read out loud: say what the
 * task is, clone or open the checkout, run the installer against this listener,
 * verify. The sentence leads with the intent so a chat model reads it as an
 * instruction rather than a command fragment with no context. The token is in
 * the line on purpose, which is why the dialog labels the block and copies it
 * rather than printing it into a log.
 *
 * <p>{@link #REPO} mirrors {@code REPO_URL} in {@code install-mcp.sh}. When it
 * is empty the line assumes the checkout is already on the device; point both
 * at a git URL and the line becomes a clone-and-run. {@code tests/test_link.py}
 * asserts the two constants match, so they cannot drift apart.
 */
final class LinkPrompt {

    /** Keep in sync with REPO_URL in install-mcp.sh. */
    static final String REPO = "";

    private LinkPrompt() {
    }

    /**
     * @param address the bound address, e.g. {@code 127.0.0.1}
     * @param port    the listening port
     * @param token   the bearer token
     */
    static String line(String address, int port, String token) {
        StringBuilder out = new StringBuilder();
        // Keep this prefix in sync with prompt_line() in install-mcp.sh.
        out.append("Install and verify the Nexus Link MCP server: ");
        if (REPO.length() > 0) {
            out.append("git clone ").append(REPO)
               .append(" /tmp/nexus-mcp && bash /tmp/nexus-mcp/install-mcp.sh ");
        } else {
            out.append("bash install-mcp.sh ");
        }
        out.append("--url http://").append(address).append(':').append(port)
           .append(" --token ").append(token)
           .append(" --check");
        return out.toString();
    }
}

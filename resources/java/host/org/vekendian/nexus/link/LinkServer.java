package org.vekendian.nexus.link;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * The loopback listener: four routes, one request per connection.
 *
 * <p>Small on purpose. It exists so an agent beside Nexus can run a Lua chunk
 * without a Lua library, an extension jar or LAN access, which means the
 * surface is one authenticated POST and three GETs. Anything larger would be a
 * second API to keep in step with {@code gg.*}.
 *
 * <p>Hardening is the part that is not obvious:
 * <ul>
 *   <li>bound to {@link #LOOPBACK}, so it cannot be
 *       reached from the network even by accident;</li>
 *   <li>an {@code Origin} header is refused, because a browser on the device
 *       could otherwise POST here from a page the user is looking at;</li>
 *   <li>{@code Transfer-Encoding} is refused and {@code Content-Length} is
 *       required, so the body length is never a guess;</li>
 *   <li>the body cap and the header cap are both enforced before allocation;</li>
 *   <li>the token is compared in constant time, and only {@code /v1/health} is
 *       open, so a probe cannot be turned into a run.</li>
 * </ul>
 */
public final class LinkServer {

    public static final int VERSION = 1;

    private static final int MAX_BODY = 65536;
    private static final int MAX_HEAD = 8192;
    private static final int TIMEOUT_MS = 15000;

    /** The only address this server ever binds. */
    public static final String LOOPBACK = "127.0.0.1";
    private static final int BACKLOG = 8;

    private static final String HINT_TOKEN =
            "Send Authorization: Bearer <token>. The token is in "
            + "Nexus > Settings > Nexus Link > Server.";
    private static final String HINT_BUSY =
            "Ask the user to stop the running script, then retry.";
    private static final String HINT_STUCK =
            "The previous agent run ignored the interrupt. Stop it from "
            + "GameGuardian, then retry.";

    private final String token;
    private final LinkLua lua = new LinkLua();

    private volatile ServerSocket socket;
    private volatile boolean running;

    public LinkServer(String token) {
        this.token = token;
    }

    /** Bind and start accepting. Port 0 lets the OS choose. */
    public void start(int port) throws IOException {
        ServerSocket bound = new ServerSocket();
        bound.setReuseAddress(true);
        // The IPv4 literal, not getLoopbackAddress(): that can resolve to ::1
        // on a dual-stack device, and then the dialog's "127.0.0.1" is a lie
        // and an agent dialling IPv4 finds nothing listening.
        bound.bind(new InetSocketAddress(InetAddress.getByName(LOOPBACK), port), BACKLOG);
        socket = bound;
        running = true;
        Thread acceptor = new Thread(new Runnable() {
            public void run() {
                accept();
            }
        }, "nexus-link-accept");
        acceptor.setDaemon(true);
        acceptor.start();
    }

    public int port() {
        ServerSocket bound = socket;
        return bound == null ? 0 : bound.getLocalPort();
    }

    /** The address actually bound, so the dialog cannot print another one. */
    public String address() {
        ServerSocket bound = socket;
        if (bound == null) {
            return LOOPBACK;
        }
        InetAddress address = bound.getInetAddress();
        return address == null ? LOOPBACK : address.getHostAddress();
    }

    public boolean running() {
        return running;
    }

    public void stop() {
        running = false;
        ServerSocket bound = socket;
        socket = null;
        if (bound != null) {
            try {
                bound.close();
            } catch (IOException ignored) {
                // closing is how the accept loop is told to stop; a failure here
                // means it is already gone.
            }
        }
        lua.stop();
    }

    private void accept() {
        while (running) {
            ServerSocket bound = socket;
            if (bound == null) {
                return;
            }
            try {
                final Socket client = bound.accept();
                Thread handler = new Thread(new Runnable() {
                    public void run() {
                        serve(client);
                    }
                }, "nexus-link-http");
                handler.setDaemon(true);
                handler.start();
            } catch (IOException e) {
                if (!running) {
                    return;
                }
                // A failed accept on a live socket is transient (fd pressure,
                // a reset before the handshake). Keep listening.
            }
        }
    }

    // ------------------------------------------------------------ one call ---

    private void serve(Socket client) {
        try {
            client.setSoTimeout(TIMEOUT_MS);
            InputStream in = client.getInputStream();
            OutputStream out = client.getOutputStream();
            String request = readLine(in, MAX_HEAD);
            if (request == null) {
                return;
            }
            Map<String, String> headers = new HashMap<String, String>();
            int seen = request.length();
            while (true) {
                String line = readLine(in, MAX_HEAD);
                if (line == null) {
                    return;
                }
                seen += line.length();
                if (seen > MAX_HEAD) {
                    send(out, 400, "{\"ok\":false,\"error\":\"headers-too-large\"}", null);
                    return;
                }
                if (line.length() == 0) {
                    break;
                }
                int colon = line.indexOf(':');
                if (colon > 0) {
                    headers.put(line.substring(0, colon).trim().toLowerCase(Locale.US),
                            line.substring(colon + 1).trim());
                }
            }
            route(request, headers, in, out);
        } catch (Throwable t) {
            // A connection that dies mid-request is the client's problem, not
            // the listener's: never let it stop the accept loop.
        } finally {
            try {
                client.close();
            } catch (IOException ignored) {
                // already closed
            }
        }
    }

    private void route(String request, Map<String, String> headers,
                       InputStream in, OutputStream out) throws IOException {
        String[] parts = request.split(" ");
        if (parts.length < 2) {
            send(out, 400, "{\"ok\":false,\"error\":\"malformed-request\"}", null);
            return;
        }
        String method = parts[0].toUpperCase(Locale.US);
        String path = parts[1];
        int query = path.indexOf('?');
        if (query >= 0) {
            path = path.substring(0, query);
        }
        if (headers.containsKey("origin")) {
            send(out, 403, "{\"ok\":false,\"error\":\"origin-not-allowed\"}", null);
            return;
        }
        if (headers.containsKey("transfer-encoding")) {
            send(out, 400, "{\"ok\":false,\"error\":\"content-length-required\"}", null);
            return;
        }
        if ("/v1/health".equals(path)) {
            if (!"GET".equals(method)) {
                send(out, 405, "{\"ok\":false,\"error\":\"method-not-allowed\"}", null);
                return;
            }
            send(out, 200, "{\"ok\":true,\"link\":\"nexus\",\"version\":" + VERSION
                    + ",\"help\":\"/v1/help\",\"rules\":\"/v1/rules\""
                    + ",\"auth\":\"bearer\"}", null);
            return;
        }
        if (!authorised(headers)) {
            send(out, 401, "{\"ok\":false,\"error\":\"token-required\",\"hint\":\""
                    + HINT_TOKEN + "\"}", "Bearer");
            return;
        }
        if ("/v1/help".equals(path) || "/v1/rules".equals(path)) {
            if (!"GET".equals(method)) {
                send(out, 405, "{\"ok\":false,\"error\":\"method-not-allowed\"}", null);
                return;
            }
            String text = "/v1/help".equals(path)
                    ? LinkHelp.render(port()) : LinkRules.render();
            send(out, 200, text, null, "text/plain; charset=utf-8");
            return;
        }
        if ("/v1/run".equals(path) || "/v1/run-file".equals(path)) {
            if (!"POST".equals(method)) {
                send(out, 405, "{\"ok\":false,\"error\":\"method-not-allowed\"}", null);
                return;
            }
            run(headers, in, out, "/v1/run-file".equals(path));
            return;
        }
        send(out, 404, "{\"ok\":false,\"error\":\"not-found\"}", null);
    }

    /**
     * One run request. For {@code /v1/run} the body is the chunk; for
     * {@code /v1/run-file} it is a device path the listener opens itself,
     * so the file's bytes never cross this socket at all.
     */
    private void run(Map<String, String> headers, InputStream in, OutputStream out,
                     boolean file) throws IOException {
        String raw = headers.get("content-length");
        if (raw == null) {
            send(out, 400, "{\"ok\":false,\"error\":\"content-length-required\"}", null);
            return;
        }
        int length;
        try {
            length = Integer.parseInt(raw.trim());
        } catch (NumberFormatException e) {
            send(out, 400, "{\"ok\":false,\"error\":\"content-length-invalid\"}", null);
            return;
        }
        if (length < 0 || length > MAX_BODY) {
            send(out, 400, "{\"ok\":false,\"error\":\"body-too-large\",\"limit\":"
                    + MAX_BODY + "}", null);
            return;
        }
        byte[] body = readBody(in, length);
        if (body == null) {
            send(out, 400, "{\"ok\":false,\"error\":\"body-truncated\"}", null);
            return;
        }
        String source;
        try {
            source = new String(body, "UTF-8");
        } catch (IOException e) {
            source = new String(body);
        }
        long started = System.currentTimeMillis();
        try {
            String result = file ? lua.runFile(source) : lua.run(source);
            send(out, 200, "{\"ok\":true,\"result\":" + quote(result)
                    + ",\"ms\":" + (System.currentTimeMillis() - started) + "}", null);
        } catch (LinkBusy busy) {
            if (LinkBusy.STUCK.equals(busy.kind)) {
                send(out, 409, "{\"error\":\"stuck\",\"hint\":\"" + HINT_STUCK + "\"}", null);
            } else {
                send(out, 409, "{\"error\":\"script-running\",\"script\":" + quote(busy.label)
                        + ",\"hint\":\"" + HINT_BUSY + "\"}", null);
            }
        } catch (Throwable t) {
            send(out, 500, "{\"ok\":false,\"error\":" + quote(message(t)) + "}", null);
        }
    }

    private boolean authorised(Map<String, String> headers) {
        if (token == null || token.length() == 0) {
            return false;
        }
        String given = headers.get("authorization");
        if (given == null) {
            return false;
        }
        String prefix = "Bearer ";
        if (!given.regionMatches(true, 0, prefix, 0, prefix.length())) {
            return false;
        }
        return constantTimeEquals(token, given.substring(prefix.length()).trim());
    }

    /** Length-independent compare, so a wrong token leaks nothing by timing. */
    private static boolean constantTimeEquals(String a, String b) {
        if (a.length() != b.length()) {
            return false;
        }
        int diff = 0;
        for (int i = 0; i < a.length(); i++) {
            diff |= a.charAt(i) ^ b.charAt(i);
        }
        return diff == 0;
    }

    private static String message(Throwable t) {
        String text = t.getMessage();
        return text == null || text.length() == 0 ? t.getClass().getName() : text;
    }

    // ------------------------------------------------------------ plumbing ---

    /**
     * A JSON string literal.
     *
     * <p>Hand-rolled because org.json is not on the compile classpath here and
     * the payload is one string plus one number. Control characters become
     * \\u00XX, which is what keeps a Lua error containing a newline from
     * breaking the document.
     */
    static String quote(String value) {
        if (value == null) {
            return "null";
        }
        StringBuilder out = new StringBuilder(value.length() + 16);
        out.append('"');
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            switch (c) {
                case '"':
                    out.append("\\\"");
                    break;
                case '\\':
                    out.append("\\\\");
                    break;
                case '\n':
                    out.append("\\n");
                    break;
                case '\r':
                    out.append("\\r");
                    break;
                case '\t':
                    out.append("\\t");
                    break;
                default:
                    if (c < 0x20) {
                        String hex = Integer.toHexString(c);
                        out.append("\\u");
                        for (int pad = hex.length(); pad < 4; pad++) {
                            out.append('0');
                        }
                        out.append(hex);
                    } else {
                        out.append(c);
                    }
            }
        }
        out.append('"');
        return out.toString();
    }

    private void send(OutputStream out, int status, String body, String challenge)
            throws IOException {
        send(out, status, body, challenge, "application/json; charset=utf-8");
    }

    private void send(OutputStream out, int status, String body, String challenge,
                      String contentType) throws IOException {
        byte[] bytes = body.getBytes("UTF-8");
        StringBuilder head = new StringBuilder(160);
        head.append("HTTP/1.1 ").append(status).append(' ').append(reason(status)).append("\r\n");
        head.append("Content-Type: ").append(contentType).append("\r\n");
        head.append("Content-Length: ").append(bytes.length).append("\r\n");
        head.append("Connection: close\r\n");
        head.append("Cache-Control: no-store\r\n");
        if (challenge != null) {
            head.append("WWW-Authenticate: ").append(challenge).append("\r\n");
        }
        head.append("\r\n");
        out.write(head.toString().getBytes("UTF-8"));
        out.write(bytes);
        out.flush();
    }

    private static String reason(int status) {
        switch (status) {
            case 200:
                return "OK";
            case 400:
                return "Bad Request";
            case 401:
                return "Unauthorized";
            case 403:
                return "Forbidden";
            case 404:
                return "Not Found";
            case 405:
                return "Method Not Allowed";
            case 409:
                return "Conflict";
            default:
                return "Internal Server Error";
        }
    }

    /**
     * One header or request line, read as bytes.
     *
     * <p>Byte level on purpose: a BufferedReader would read ahead into the body
     * and the Content-Length bytes would then be short by however much it
     * buffered. Latin-1 keeps the header text intact without a decoder guess.
     */
    private static String readLine(InputStream in, int limit) throws IOException {
        ByteArrayOutputStream line = new ByteArrayOutputStream(80);
        int c;
        while ((c = in.read()) != -1) {
            if (c == '\n') {
                byte[] bytes = line.toByteArray();
                int end = bytes.length;
                if (end > 0 && bytes[end - 1] == '\r') {
                    end--;
                }
                return new String(bytes, 0, end, "ISO-8859-1");
            }
            if (line.size() >= limit) {
                return null;
            }
            line.write(c);
        }
        return line.size() == 0 ? null : new String(line.toByteArray(), "ISO-8859-1");
    }

    private static byte[] readBody(InputStream in, int length) throws IOException {
        byte[] body = new byte[length];
        int read = 0;
        while (read < length) {
            int n = in.read(body, read, length - read);
            if (n < 0) {
                return null;
            }
            read += n;
        }
        return body;
    }
}

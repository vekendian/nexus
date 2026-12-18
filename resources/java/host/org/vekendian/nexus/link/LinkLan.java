package org.vekendian.nexus.link;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;

import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.Locale;

/**
 * Which address wireless mode binds, and which peers it serves.
 *
 * <p>Wireless mode never binds {@code 0.0.0.0}. It binds one specific
 * site-local IPv4 address of a Wi-Fi-like interface, chosen by
 * {@link #pickBest(List)}: {@code wlan*} first, then hotspot {@code ap*},
 * then {@code eth*}, then anything that is not a tunnel or a cellular
 * interface. Tunnel ({@code tun}/{@code tap}/{@code ipsec}) and cellular
 * ({@code rmnet}/{@code ccmni}/{@code pdp}) addresses are never picked:
 * a VPN tunnel address would expose the listener past the local network,
 * and a carrier address is not a Wi-Fi network the user chose to trust.
 * When nothing qualifies the caller fails closed -- wireless mode reports
 * the problem and listens nowhere, rather than falling back to a wider
 * bind or quietly claiming to be wireless on loopback.
 *
 * <p>Candidates come from three sources, because no single one is
 * reliable on every Android build: ConnectivityManager's Wi-Fi transports
 * (the sanctioned API; needs ACCESS_NETWORK_STATE, which GameGuardian
 * already declares), {@code NetworkInterface} enumeration (the only
 * source that sees a hotspot AP interface), and direct by-name probes.
 * On-device evidence drove this: enumeration from inside the app listed
 * cellular interfaces but no {@code wlan0} at all, so an enumeration-only
 * picker refused wireless mode with Wi-Fi on. Every source is optional --
 * a failure or absence in one just contributes no candidates -- and
 * {@link #lastNote()} records what each source saw so a refusal can say
 * why instead of guessing.
 *
 * <p>{@link #isPrivateOrLocal(InetAddress)} is the peer filter for the
 * wireless listener: a connection whose source is a public address is
 * dropped, so even a router port-forward or a publicly addressed hotspot
 * cannot turn the listener into an internet service. CGNAT space
 * ({@code 100.64.0.0/10}, e.g. a Tailscale node) counts as local.
 */
final class LinkLan {

    private LinkLan() {
    }

    static final class Candidate {
        final String name;
        final InetAddress address;

        Candidate(String name, InetAddress address) {
            this.name = name;
            this.address = address;
        }
    }

    private static volatile String lastNote = "";

    /** What the last {@link #pick(Context)} saw, per source (diagnostics). */
    static String lastNote() {
        return lastNote;
    }

    /** The preferred Wi-Fi IPv4 address, or null when there is none. */
    static InetAddress pick(Context context) {
        List<Candidate> candidates = new ArrayList<Candidate>();
        int fromConnectivity = collectFromConnectivityManager(context, candidates);
        int fromEnumeration = collectFromEnumeration(candidates);
        int fromByName = candidates.isEmpty() ? collectByName(candidates) : 0;
        InetAddress best = pickBest(candidates);
        lastNote = "connectivity=" + fromConnectivity
                + " enumeration=" + fromEnumeration
                + " byName=" + fromByName
                + " candidates=" + candidates.size()
                + (best == null ? "" : " picked=" + best.getHostAddress());
        return best;
    }

    private static boolean isBindableLan(InetAddress address) {
        return address instanceof Inet4Address
                && !address.isLoopbackAddress()
                && !address.isAnyLocalAddress()
                && address.isSiteLocalAddress();
    }

    /**
     * Wi-Fi transports from ConnectivityManager. A network whose
     * capabilities say TRANSPORT_WIFI is a connected Wi-Fi network by
     * definition, whatever interface enumeration chose to show.
     */
    private static int collectFromConnectivityManager(Context context,
                                                      List<Candidate> out) {
        if (context == null) {
            return 0;
        }
        try {
            ConnectivityManager manager = (ConnectivityManager)
                    context.getSystemService(Context.CONNECTIVITY_SERVICE);
            if (manager == null) {
                return 0;
            }
            int added = 0;
            for (Network network : manager.getAllNetworks()) {
                NetworkCapabilities caps = manager.getNetworkCapabilities(network);
                if (caps == null
                        || !caps.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)) {
                    continue;
                }
                LinkProperties properties = manager.getLinkProperties(network);
                if (properties == null) {
                    continue;
                }
                for (LinkAddress link : properties.getLinkAddresses()) {
                    InetAddress address = link.getAddress();
                    if (isBindableLan(address)) {
                        // Named wlan0: the transport, not the string, is
                        // the evidence, and it outranks every guess.
                        out.add(new Candidate("wlan0", address));
                        added++;
                    }
                }
            }
            return added;
        } catch (Throwable t) {
            return 0;
        }
    }

    /**
     * Interface enumeration. Deliberately no up-flag requirement: the flag
     * is unreliable for wlan interfaces on some builds, and a stale
     * address on a down interface simply fails its bind, which the caller
     * reports -- fail-closed either way.
     */
    private static int collectFromEnumeration(List<Candidate> out) {
        int added = 0;
        try {
            Enumeration<NetworkInterface> interfaces =
                    NetworkInterface.getNetworkInterfaces();
            while (interfaces != null && interfaces.hasMoreElements()) {
                NetworkInterface iface = interfaces.nextElement();
                if (isLoopback(iface)) {
                    continue;
                }
                added += collectFromInterface(iface, out);
            }
        } catch (Throwable t) {
            // No interface list is the same answer as an empty one here;
            // the other sources may still contribute.
        }
        return added;
    }

    /** Last resort when the first two sources saw nothing: ask by name. */
    private static int collectByName(List<Candidate> out) {
        int added = 0;
        String[] names = {"wlan0", "ap0", "eth0", "swlan0", "softap0"};
        for (String name : names) {
            try {
                NetworkInterface iface = NetworkInterface.getByName(name);
                if (iface != null && !isLoopback(iface)) {
                    added += collectFromInterface(iface, out);
                }
            } catch (Throwable ignored) {
                // Absent is absent; try the next name.
            }
        }
        return added;
    }

    private static int collectFromInterface(NetworkInterface iface,
                                            List<Candidate> out) {
        int added = 0;
        try {
            Enumeration<InetAddress> addresses = iface.getInetAddresses();
            while (addresses.hasMoreElements()) {
                InetAddress address = addresses.nextElement();
                if (isBindableLan(address)) {
                    out.add(new Candidate(iface.getName(), address));
                    added++;
                }
            }
        } catch (Throwable ignored) {
            // One unreadable interface loses no others.
        }
        return added;
    }

    private static boolean isLoopback(NetworkInterface iface) {
        try {
            return iface.isLoopback();
        } catch (Throwable t) {
            return false;
        }
    }

    /** Lowest rank wins; ties keep the first candidate seen. */
    static InetAddress pickBest(List<Candidate> candidates) {
        InetAddress best = null;
        int bestRank = Integer.MAX_VALUE;
        for (Candidate candidate : candidates) {
            int rank = rank(candidate.name);
            if (rank < bestRank) {
                bestRank = rank;
                best = candidate.address;
            }
        }
        return bestRank == Integer.MAX_VALUE ? null : best;
    }

    /** Smaller is more trusted. {@code MAX_VALUE} means never pick it. */
    static int rank(String name) {
        if (name == null) {
            return 3;
        }
        String lower = name.toLowerCase(Locale.US);
        if (lower.startsWith("wlan")) {
            return 0;
        }
        if (lower.startsWith("ap")) {
            return 1;
        }
        if (lower.startsWith("eth")) {
            return 2;
        }
        if (lower.startsWith("tun") || lower.startsWith("tap")
                || lower.startsWith("ipsec") || lower.startsWith("ppp")
                || lower.startsWith("rmnet") || lower.startsWith("ccmni")
                || lower.startsWith("pdp") || lower.startsWith("docker")
                || lower.startsWith("veth") || lower.startsWith("br-")) {
            return Integer.MAX_VALUE;
        }
        return 3;
    }

    /**
     * True for loopback, RFC1918, link-local, CGNAT (100.64.0.0/10) and
     * IPv6 unique-local sources -- everything that can plausibly be on the
     * user's own network, and nothing the public internet can source from.
     */
    static boolean isPrivateOrLocal(InetAddress address) {
        if (address == null) {
            return false;
        }
        if (address.isLoopbackAddress() || address.isAnyLocalAddress()
                || address.isLinkLocalAddress() || address.isSiteLocalAddress()) {
            return true;
        }
        byte[] bytes = address.getAddress();
        if (bytes.length == 4) {
            int first = bytes[0] & 0xff;
            int second = bytes[1] & 0xff;
            return first == 100 && second >= 64 && second <= 127;
        }
        if (bytes.length == 16) {
            int first = bytes[0] & 0xff;
            return (first & 0xfe) == 0xfc; // fc00::/7 unique-local
        }
        return false;
    }
}

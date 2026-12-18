package org.vekendian.nexus.link;

import java.io.IOException;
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

    /** The preferred Wi-Fi IPv4 address, or null when there is none. */
    static InetAddress pick() {
        List<Candidate> candidates = new ArrayList<Candidate>();
        try {
            Enumeration<NetworkInterface> interfaces = NetworkInterface.getNetworkInterfaces();
            while (interfaces != null && interfaces.hasMoreElements()) {
                NetworkInterface iface = interfaces.nextElement();
                if (!isUsable(iface)) {
                    continue;
                }
                Enumeration<InetAddress> addresses = iface.getInetAddresses();
                while (addresses.hasMoreElements()) {
                    InetAddress address = addresses.nextElement();
                    if (address instanceof Inet4Address
                            && !address.isLoopbackAddress()
                            && !address.isAnyLocalAddress()
                            && address.isSiteLocalAddress()) {
                        candidates.add(new Candidate(iface.getName(), address));
                    }
                }
            }
        } catch (IOException ignored) {
            // No interface list is the same answer as an empty one: no bind.
        }
        return pickBest(candidates);
    }

    private static boolean isUsable(NetworkInterface iface) {
        try {
            return iface.isUp() && !iface.isLoopback();
        } catch (IOException e) {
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

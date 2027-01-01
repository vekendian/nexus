package org.vekendian.nexus.link;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.net.InetAddress;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLServerSocketFactory;

/**
 * The wireless listener's TLS identity: one self-signed certificate per
 * install, generated on the device and kept in a PKCS12 keystore in the
 * app's private files directory.
 *
 * <p>Why TLS at all: wireless mode exposes a listener that runs Lua with
 * full {@code gg.*} access to whatever can reach it on the network. The
 * bearer token alone is not enough over plain HTTP -- anyone who can see
 * the Wi-Fi traffic (a rogue access point, a man-in-the-middle on a shared
 * network) could read the token, read every result, or inject a run into
 * an authenticated connection. TLS gives confidentiality and integrity,
 * and the client pins this certificate's SHA-256 fingerprint (shown in
 * the Server dialog) so a different server cannot impersonate the phone.
 * There is deliberately no code path that falls back to plain HTTP or to
 * unverified TLS when any part of this fails.
 *
 * <p>The certificate is regenerated when the bound Wi-Fi address changes
 * (its SAN list names the addresses it was issued for), which changes the
 * fingerprint; the dialog shows the new one and a pinned client refuses
 * the old pin with a clear "certificate changed" error instead of
 * trusting a new key silently.
 *
 * <p>X.509 encoding is hand-built DER below because Android exposes no
 * public certificate-generation API; the encoding is the standard
 * RFC 5280 {@code TBSCertificate} and is verified by parsing the result
 * with {@code openssl x509} in the test harness that exercises this
 * class on a desktop JVM (it touches no Android types).
 */
final class LinkTls {

    static final String ALIAS = "nexus-link";
    private static final String STORE_FILE = "nexus_link_tls.p12";
    private static final long DAY_MS = 24L * 60L * 60L * 1000L;
    private static final long VALIDITY_MS = 10L * 365L * DAY_MS;

    private LinkTls() {
    }

    /** A ready server identity: socket factory plus pinning fingerprint. */
    static final class Loaded {
        final SSLServerSocketFactory factory;
        final String fingerprint;

        Loaded(SSLServerSocketFactory factory, String fingerprint) {
            this.factory = factory;
            this.fingerprint = fingerprint;
        }
    }

    /**
     * Load the stored identity, generating a fresh key and certificate
     * when there is none or when {@code sanIp} differs from the address
     * the stored certificate was issued for ({@code previouslyStoredSanIp}
     * is the caller's persisted record of that address).
     */
    static Loaded loadOrCreate(File dir, char[] password, String sanIp,
                               String previouslyStoredSanIp) throws Exception {
        File store = new File(dir, STORE_FILE);
        KeyStore keyStore = KeyStore.getInstance("PKCS12");
        boolean haveStore = store.isFile();
        if (haveStore) {
            try {
                InputStream in = new FileInputStream(store);
                try {
                    keyStore.load(in, password);
                } finally {
                    in.close();
                }
            } catch (Exception unreadable) {
                // A store that will not load (corruption, a password that
                // no longer matches) must not wedge wireless mode forever.
                // Regenerating changes the fingerprint, which pinned
                // clients refuse until the user re-pins from the dialog --
                // failing closed, never silently trusting a new key.
                haveStore = false;
                keyStore.load(null, password);
            }
        } else {
            keyStore.load(null, password);
        }
        boolean reusable = haveStore
                && sanIp != null && sanIp.equals(previouslyStoredSanIp)
                && keyStore.containsAlias(ALIAS);
        Certificate certificate;
        if (reusable) {
            certificate = keyStore.getCertificate(ALIAS);
        } else {
            KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
            generator.initialize(2048, new SecureRandom());
            KeyPair keyPair = generator.generateKeyPair();
            certificate = selfSigned(keyPair, sanIp);
            keyStore.setKeyEntry(ALIAS, keyPair.getPrivate(), password,
                    new Certificate[]{certificate});
            if (!dir.isDirectory() && !dir.mkdirs()) {
                throw new IOException("could not create keystore directory " + dir);
            }
            OutputStream out = new FileOutputStream(store);
            try {
                keyStore.store(out, password);
            } finally {
                out.close();
            }
        }
        KeyManagerFactory managers =
                KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
        managers.init(keyStore, password);
        SSLContext context = SSLContext.getInstance("TLS");
        context.init(managers.getKeyManagers(), null, new SecureRandom());
        return new Loaded(context.getServerSocketFactory(), fingerprint(certificate));
    }

    /** SHA-256 of the DER certificate, colon-separated uppercase hex. */
    static String fingerprint(Certificate certificate) throws Exception {
        byte[] digest = MessageDigest.getInstance("SHA-256")
                .digest(certificate.getEncoded());
        StringBuilder out = new StringBuilder(digest.length * 3);
        for (int i = 0; i < digest.length; i++) {
            if (i > 0) {
                out.append(':');
            }
            int value = digest[i] & 0xff;
            out.append(Character.forDigit(value >> 4, 16));
            out.append(Character.forDigit(value & 0xf, 16));
        }
        return out.toString().toUpperCase(Locale.US);
    }

    // ----------------------------------------------------- self-signed ---

    static Certificate selfSigned(KeyPair keyPair, String sanIp) throws Exception {
        byte[] signatureAlg = sequence(
                oid("1.2.840.113549.1.1.11"), tlv(0x05, new byte[0]));
        byte[] name = sequence(set(sequence(
                oid("2.5.4.3"), utf8("Nexus Link"))));
        Date now = new Date();
        byte[] validity = sequence(
                utcTime(new Date(now.getTime() - DAY_MS)),
                utcTime(new Date(now.getTime() + VALIDITY_MS)));
        byte[] extensions = explicit(3, sequence(
                sequence(oid("2.5.29.19"), bool(true),
                        octetString(sequence())),
                sequence(oid("2.5.29.15"), bool(true),
                        octetString(bitString(new byte[]{(byte) 0xa0}, 5))),
                sequence(oid("2.5.29.17"), octetString(sequence(
                        contextPrimitive(7, InetAddress.getByName("127.0.0.1").getAddress()),
                        contextPrimitive(7, InetAddress.getByName(sanIp).getAddress()))))));
        BigInteger serial = new BigInteger(63, new SecureRandom()).add(BigInteger.ONE);
        byte[] tbs = sequence(
                explicit(0, integer(BigInteger.valueOf(2))),
                integer(serial),
                signatureAlg,
                name,
                validity,
                name,
                keyPair.getPublic().getEncoded(),
                extensions);
        Signature signer = Signature.getInstance("SHA256withRSA");
        signer.initSign(keyPair.getPrivate(), new SecureRandom());
        signer.update(tbs);
        byte[] certificate = sequence(
                tbs, signatureAlg, bitString(signer.sign(), 0));
        return CertificateFactory.getInstance("X.509")
                .generateCertificate(new ByteArrayInputStream(certificate));
    }

    // ------------------------------------------------------------ DER -----

    private static byte[] tlv(int tag, byte[] content) {
        ByteArrayOutputStream out = new ByteArrayOutputStream(content.length + 6);
        out.write(tag);
        writeLength(out, content.length);
        out.write(content, 0, content.length);
        return out.toByteArray();
    }

    private static void writeLength(ByteArrayOutputStream out, int length) {
        if (length < 0x80) {
            out.write(length);
            return;
        }
        int bytes = 0;
        for (int value = length; value > 0; value >>= 8) {
            bytes++;
        }
        out.write(0x80 | bytes);
        for (int shift = (bytes - 1) * 8; shift >= 0; shift -= 8) {
            out.write((length >> shift) & 0xff);
        }
    }

    private static byte[] concat(byte[]... parts) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        for (byte[] part : parts) {
            out.write(part, 0, part.length);
        }
        return out.toByteArray();
    }

    private static byte[] sequence(byte[]... parts) {
        return tlv(0x30, concat(parts));
    }

    private static byte[] set(byte[]... parts) {
        return tlv(0x31, concat(parts));
    }

    /** [n] EXPLICIT: tag 0xa0+n wrapping the content as one TLV. */
    private static byte[] explicit(int number, byte[] content) {
        return tlv(0xa0 + number, content);
    }

    /** [n] primitive, e.g. a SAN iPAddress ([7] with the address bytes). */
    private static byte[] contextPrimitive(int number, byte[] content) {
        return tlv(0x80 + number, content);
    }

    private static byte[] integer(BigInteger value) {
        return tlv(0x02, value.toByteArray());
    }

    private static byte[] utf8(String value) throws IOException {
        return tlv(0x0c, value.getBytes("UTF-8"));
    }

    private static byte[] utcTime(Date date) throws IOException {
        SimpleDateFormat format = new SimpleDateFormat("yyMMddHHmmss'Z'", Locale.US);
        format.setTimeZone(TimeZone.getTimeZone("UTC"));
        return tlv(0x17, format.format(date).getBytes("ASCII"));
    }

    private static byte[] bool(boolean value) {
        return tlv(0x01, new byte[]{value ? (byte) 0xff : 0});
    }

    private static byte[] octetString(byte[] content) {
        return tlv(0x04, content);
    }

    private static byte[] bitString(byte[] data, int unusedBits) {
        byte[] content = new byte[data.length + 1];
        content[0] = (byte) unusedBits;
        System.arraycopy(data, 0, content, 1, data.length);
        return tlv(0x03, content);
    }

    private static byte[] oid(String dotted) {
        String[] parts = dotted.split("\\.");
        ByteArrayOutputStream content = new ByteArrayOutputStream();
        content.write(Integer.parseInt(parts[0]) * 40 + Integer.parseInt(parts[1]));
        for (int i = 2; i < parts.length; i++) {
            long value = Long.parseLong(parts[i]);
            byte[] encoded = new byte[10];
            int count = 0;
            long remaining = value;
            do {
                encoded[count++] = (byte) (remaining & 0x7f);
                remaining >>>= 7;
            } while (remaining > 0);
            for (int j = count - 1; j >= 0; j--) {
                int b = encoded[j] & 0xff;
                if (j != 0) {
                    b |= 0x80;
                }
                content.write(b);
            }
        }
        return tlv(0x06, content.toByteArray());
    }
}

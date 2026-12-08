package org.vekendian.nexus.link;

/**
 * A run that did not happen, with the reason the agent needs.
 *
 * <p>Two kinds, and they are not the same advice. {@code script} means the user
 * is running something: the agent must ask, not retry. {@code stuck} means the
 * previous agent run ignored its interrupt, which only the user can clear. Both
 * map to a 409 on the wire; the server chooses the body from {@link #kind}.
 */
public class LinkBusy extends RuntimeException {

    public static final String SCRIPT = "script";
    public static final String STUCK = "stuck";

    /** {@link #SCRIPT} or {@link #STUCK}. */
    public final String kind;

    /**
     * The blocking script's label, never null. Empty means a script with no
     * name, which is still a script: an empty label must not read as "free".
     */
    public final String label;

    public LinkBusy(String kind, String label) {
        super(kind + ":" + (label == null ? "" : label));
        this.kind = kind;
        this.label = label == null ? "" : label;
    }
}

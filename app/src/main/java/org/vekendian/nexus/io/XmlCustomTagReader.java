package org.vekendian.nexus.io;

import org.xmlpull.v1.XmlPullParser;

/** Parses a custom (non built-in) value tag for the XML preferences reader in this package. */
public interface XmlCustomTagReader {
    Object readValue(XmlPullParser parser, String tagName);
}

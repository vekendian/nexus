package org.vekendian.nexus.io;

import android.util.Xml;


import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

import org.vekendian.nexus.core.GgNoop;


public abstract class PrefsXmlReader {
    public static final HashMap readMapXml(InputStream inputStream) throws XmlPullParserException {
        XmlPullParser parser = Xml.newPullParser();
        parser.setInput(inputStream, "UTF-8");try {

        return (HashMap) getEventType(parser, new String[1]);
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
    }

    private static final boolean[] getName2(XmlPullParser parser, String endTag, String[] nameOut) throws XmlPullParserException, IOException {
        try {
            int count = Integer.parseInt(parser.getAttributeValue(null, "num"));
            parser.next();
            boolean[] values = new boolean[count];
            int eventType = parser.getEventType();
            int index = 0;
            do {
                if (eventType == 2) {
                    if (!parser.getName().equals("item")) {
                        throw new XmlPullParserException("Expected item tag at: " + parser.getName());
                    }
                    try {
                        values[index] = Boolean.valueOf(parser.getAttributeValue(null, "value")).booleanValue();
                    } catch (NullPointerException unused) {
                        throw new XmlPullParserException("Need value attribute in item");
                    } catch (NumberFormatException e) {
                        throw new XmlPullParserException("Not a number in value attribute in item");
                    }
                } else if (eventType == 3) {
                    if (parser.getName().equals(endTag)) {
                        return values;
                    }
                    if (!parser.getName().equals("item")) {
                        throw new XmlPullParserException("Expected " + endTag + " end tag at: " + parser.getName());
                    }
                    index++;
                }
                eventType = parser.next();
            } while (eventType != 1);
            throw new XmlPullParserException("Document ended before " + endTag + " end tag");
        } catch (NullPointerException e) {
            throw new XmlPullParserException("Need num attribute in string-array");
        } catch (NumberFormatException e) {
            throw new XmlPullParserException("Not a number in num attribute in string-array");
        }
    }

    private static final double[] getName3(XmlPullParser parser, String endTag, String[] nameOut) throws XmlPullParserException, IOException {
        try {
            int count = Integer.parseInt(parser.getAttributeValue(null, "num"));
            parser.next();
            double[] values = new double[count];
            int eventType = parser.getEventType();
            int index = 0;
            do {
                if (eventType == 2) {
                    if (!parser.getName().equals("item")) {
                        throw new XmlPullParserException("Expected item tag at: " + parser.getName());
                    }
                    try {
                        values[index] = Double.parseDouble(parser.getAttributeValue(null, "value"));
                    } catch (NullPointerException unused) {
                        throw new XmlPullParserException("Need value attribute in item");
                    } catch (NumberFormatException e) {
                        throw new XmlPullParserException("Not a number in value attribute in item");
                    }
                } else if (eventType == 3) {
                    if (parser.getName().equals(endTag)) {
                        return values;
                    }
                    if (!parser.getName().equals("item")) {
                        throw new XmlPullParserException("Expected " + endTag + " end tag at: " + parser.getName());
                    }
                    index++;
                }
                eventType = parser.next();
            } while (eventType != 1);
            throw new XmlPullParserException("Document ended before " + endTag + " end tag");
        } catch (NullPointerException e) {
            throw new XmlPullParserException("Need num attribute in double-array");
        } catch (NumberFormatException e) {
            throw new XmlPullParserException("Not a number in num attribute in double-array");
        }
    }

    private static final int[] getName4(XmlPullParser parser, String endTag, String[] nameOut) throws XmlPullParserException, IOException {
        try {
            int count = Integer.parseInt(parser.getAttributeValue(null, "num"));
            parser.next();
            int[] values = new int[count];
            int eventType = parser.getEventType();
            int index = 0;
            do {
                if (eventType == 2) {
                    if (!parser.getName().equals("item")) {
                        throw new XmlPullParserException("Expected item tag at: " + parser.getName());
                    }
                    try {
                        values[index] = Integer.parseInt(parser.getAttributeValue(null, "value"));
                    } catch (NullPointerException unused) {
                        throw new XmlPullParserException("Need value attribute in item");
                    } catch (NumberFormatException e) {
                        throw new XmlPullParserException("Not a number in value attribute in item");
                    }
                } else if (eventType == 3) {
                    if (parser.getName().equals(endTag)) {
                        return values;
                    }
                    if (!parser.getName().equals("item")) {
                        throw new XmlPullParserException("Expected " + endTag + " end tag at: " + parser.getName());
                    }
                    index++;
                }
                eventType = parser.next();
            } while (eventType != 1);
            throw new XmlPullParserException("Document ended before " + endTag + " end tag");
        } catch (NullPointerException e) {
            throw new XmlPullParserException("Need num attribute in byte-array");
        } catch (NumberFormatException e) {
            throw new XmlPullParserException("Not a number in num attribute in byte-array");
        }
    }

    private static final ArrayList getName5(XmlPullParser parser, String endTag, String[] nameOut, XmlCustomTagReader callback) throws XmlPullParserException, IOException {
        ArrayList list = new ArrayList();
        int eventType = parser.getEventType();
        do {
            if (eventType == 2) {
                list.add(getName10(parser, nameOut, callback));
            } else if (eventType == 3) {
                if (parser.getName().equals(endTag)) {
                    return list;
                }
                throw new XmlPullParserException("Expected " + endTag + " end tag at: " + parser.getName());
            }
            eventType = parser.next();
        } while (eventType != 1);
        throw new XmlPullParserException("Document ended before " + endTag + " end tag");
    }

    private static final long[] getName6(XmlPullParser parser, String endTag, String[] nameOut) throws XmlPullParserException, IOException {
        try {
            int count = Integer.parseInt(parser.getAttributeValue(null, "num"));
            parser.next();
            long[] values = new long[count];
            int eventType = parser.getEventType();
            int index = 0;
            do {
                if (eventType == 2) {
                    if (!parser.getName().equals("item")) {
                        throw new XmlPullParserException("Expected item tag at: " + parser.getName());
                    }
                    try {
                        values[index] = Long.parseLong(parser.getAttributeValue(null, "value"));
                    } catch (NullPointerException unused) {
                        throw new XmlPullParserException("Need value attribute in item");
                    } catch (NumberFormatException e) {
                        throw new XmlPullParserException("Not a number in value attribute in item");
                    }
                } else if (eventType == 3) {
                    if (parser.getName().equals(endTag)) {
                        return values;
                    }
                    if (!parser.getName().equals("item")) {
                        throw new XmlPullParserException("Expected " + endTag + " end tag at: " + parser.getName());
                    }
                    index++;
                }
                eventType = parser.next();
            } while (eventType != 1);
            throw new XmlPullParserException("Document ended before " + endTag + " end tag");
        } catch (NullPointerException e) {
            throw new XmlPullParserException("Need num attribute in long-array");
        } catch (NumberFormatException e) {
            throw new XmlPullParserException("Not a number in num attribute in long-array");
        }
    }

    private static final HashMap getName7(XmlPullParser parser, String endTag, String[] nameOut, XmlCustomTagReader callback) throws XmlPullParserException, IOException {
        HashMap map = new HashMap();
        int eventType = parser.getEventType();
        do {
            if (eventType == 2) {
                /* the original dex reads the name out of strArr *after* the
                   value has been parsed: k() fills strArr[0] with the name of
                   the element that was just read.  When the read of
                   strArr[0] is written in front of the call, java evaluates
                   the argument first and the map gets the name of the
                   *previous* element - every entry of a copied preferences
                   file would then carry the value of its predecessor (the
                   memory editor format for example would end up as a
                   string). */
                Object value = getName10(parser, nameOut, callback);
                map.put(nameOut[0], value);
            } else if (eventType == 3) {
                if (parser.getName().equals(endTag)) {
                    return map;
                }
                throw new XmlPullParserException("Expected " + endTag + " end tag at: " + parser.getName());
            }
            eventType = parser.next();
        } while (eventType != 1);
        throw new XmlPullParserException("Document ended before " + endTag + " end tag");
    }

    private static final Object getAttributeValue(XmlPullParser parser, String tagName) throws XmlPullParserException {
        try {
            if (tagName.equals("int")) {
                return Integer.valueOf(Integer.parseInt(parser.getAttributeValue(null, "value")));
            }
            if (tagName.equals("long")) {
                return Long.valueOf(parser.getAttributeValue(null, "value"));
            }
            if (tagName.equals("float")) {
                return Float.valueOf(parser.getAttributeValue(null, "value"));
            }
            if (tagName.equals("double")) {
                return Double.valueOf(parser.getAttributeValue(null, "value"));
            }
            if (tagName.equals("boolean")) {
                return Boolean.valueOf(parser.getAttributeValue(null, "value"));
            }
            return null;
        } catch (NullPointerException unused) {
            throw new XmlPullParserException("Need value attribute in <" + tagName + '>');
        } catch (NumberFormatException e) {
            throw new XmlPullParserException("Not a number in value attribute in <" + tagName + '>');
        }
    }

    private static final HashSet getName8(XmlPullParser parser, String endTag, String[] nameOut, XmlCustomTagReader callback) throws XmlPullParserException, IOException {
        HashSet set = new HashSet();
        int eventType = parser.getEventType();
        do {
            if (eventType == 2) {
                set.add(getName10(parser, nameOut, callback));
            } else if (eventType == 3) {
                if (parser.getName().equals(endTag)) {
                    return set;
                }
                throw new XmlPullParserException("Expected " + endTag + " end tag at: " + parser.getName());
            }
            eventType = parser.next();
        } while (eventType != 1);
        throw new XmlPullParserException("Document ended before " + endTag + " end tag");
    }

    private static final String[] getName9(XmlPullParser parser, String endTag, String[] nameOut) throws XmlPullParserException, IOException {
        try {
            int count = Integer.parseInt(parser.getAttributeValue(null, "num"));
            parser.next();
            String[] values = new String[count];
            int eventType = parser.getEventType();
            int index = 0;
            do {
                if (eventType == 2) {
                    if (!parser.getName().equals("item")) {
                        throw new XmlPullParserException("Expected item tag at: " + parser.getName());
                    }
                    try {
                        values[index] = parser.getAttributeValue(null, "value");
                    } catch (NullPointerException unused) {
                        throw new XmlPullParserException("Need value attribute in item");
                    } catch (NumberFormatException e) {
                        throw new XmlPullParserException("Not a number in value attribute in item");
                    }
                } else if (eventType == 3) {
                    if (parser.getName().equals(endTag)) {
                        return values;
                    }
                    if (!parser.getName().equals("item")) {
                        throw new XmlPullParserException("Expected " + endTag + " end tag at: " + parser.getName());
                    }
                    index++;
                }
                eventType = parser.next();
            } while (eventType != 1);
            throw new XmlPullParserException("Document ended before " + endTag + " end tag");
        } catch (NullPointerException e) {
            throw new XmlPullParserException("Need num attribute in string-array");
        } catch (NumberFormatException e) {
            throw new XmlPullParserException("Not a number in num attribute in string-array");
        }
    }

    private static final Object getName10(XmlPullParser parser, String[] nameOut, XmlCustomTagReader callback) throws XmlPullParserException, IOException {
        int next;
        Object primitiveValue = null;
        String valueName = parser.getAttributeValue(null, "name");
        String name = parser.getName();
        if (!name.equals("null")) {
            if (name.equals("string")) {
                String text = "";
                while (true) {
                    int event = parser.next();
                    if (event == 1) {
                        throw new XmlPullParserException("Unexpected end of document in <string>");
                    }
                    if (event == 3) {
                        if (parser.getName().equals("string")) {
                            nameOut[0] = valueName;
                            return text;
                        }
                        throw new XmlPullParserException("Unexpected end tag in <string>: " + parser.getName());
                    }
                    if (event == 4) {
                        text = text + parser.getText();
                    } else if (event == 2) {
                        throw new XmlPullParserException("Unexpected start tag in <string>: " + parser.getName());
                    }
                }
            } else {
                primitiveValue = getAttributeValue(parser, name);
                if (primitiveValue == null) {
                    if (name.equals("int-array")) {
                        int[] intArray = getName4(parser, "int-array", nameOut);
                        nameOut[0] = valueName;
                        return intArray;
                    }
                    if (name.equals("long-array")) {
                        long[] longArray = getName6(parser, "long-array", nameOut);
                        nameOut[0] = valueName;
                        return longArray;
                    }
                    if (name.equals("double-array")) {
                        double[] doubleArray = getName3(parser, "double-array", nameOut);
                        nameOut[0] = valueName;
                        return doubleArray;
                    }
                    if (name.equals("string-array")) {
                        String[] stringArray = getName9(parser, "string-array", nameOut);
                        nameOut[0] = valueName;
                        return stringArray;
                    }
                    if (name.equals("boolean-array")) {
                        boolean[] booleanArray = getName2(parser, "boolean-array", nameOut);
                        nameOut[0] = valueName;
                        return booleanArray;
                    }
                    if (name.equals("map")) {
                        parser.next();
                        HashMap map = getName7(parser, "map", nameOut, callback);
                        nameOut[0] = valueName;
                        return map;
                    }
                    if (name.equals("list")) {
                        parser.next();
                        ArrayList list = getName5(parser, "list", nameOut, callback);
                        nameOut[0] = valueName;
                        return list;
                    }
                    if (name.equals("set")) {
                        parser.next();
                        HashSet set = getName8(parser, "set", nameOut, callback);
                        nameOut[0] = valueName;
                        return set;
                    }
                    if (callback != null) {
                        Object customValue = callback.readValue(parser, name);
                        nameOut[0] = valueName;
                        return customValue;
                    }
                    throw new XmlPullParserException("Unknown tag: " + name);
                }
            }
        }
        do {
            next = parser.next();
            if (next == 1) {
                throw new XmlPullParserException("Unexpected end of document in <" + name + '>');
            }
            if (next == 3) {
                if (parser.getName().equals(name)) {
                    nameOut[0] = valueName;
                    return primitiveValue;
                }
                throw new XmlPullParserException("Unexpected end tag in <" + name + ">: " + parser.getName());
            }
            if (next == 4) {
                throw new XmlPullParserException("Unexpected text in <" + name + ">: " + parser.getName());
            }
        } while (next != 2);
        throw new XmlPullParserException("Unexpected start tag in <" + name + ">: " + parser.getName());
    }

    private static final Object getEventType(XmlPullParser parser, String[] nameOut) throws XmlPullParserException, IOException {
        int eventType = parser.getEventType();
        while (eventType != 2) {
            if (eventType == 3) {
                throw new XmlPullParserException("Unexpected end tag at: " + parser.getName());
            }
            if (eventType == 4) {
                throw new XmlPullParserException("Unexpected text: " + parser.getText());
            }
            eventType = parser.next();
            if (eventType == 1) {
                throw new XmlPullParserException("Unexpected end of document");
            }
        }
        return getName10(parser, nameOut, null);
    }
}

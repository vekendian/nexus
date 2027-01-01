package org.vekendian.nexus.core;

final class ClickEditCharAt {

    final String text;

    final int intValue;

    int intValue2 = 0;

    String text2;

    public ClickEditCharAt(String value, int dataType, String comment) {
        this.text = value;
        this.intValue = dataType;
        this.text2 = comment;
    }

    public boolean equals(Object obj) {
        if (obj instanceof ClickEditCharAt) {
            ClickEditCharAt other = (ClickEditCharAt) obj;
            if (this.intValue == other.intValue && this.text.equals(other.text)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hash = this.intValue2;
        if (hash == 0) {
            hash = this.text.hashCode();
            String value = "#$@$#" + this.intValue;
            int length = value.length();
            for (int i = 0; i < length; i++) {
                hash = (hash * 31) + value.charAt(i);
            }
            this.intValue2 = hash;
        }
        return hash;
    }

    public String toString() {
        return this.text;
    }
}

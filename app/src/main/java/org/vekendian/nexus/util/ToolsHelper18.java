package org.vekendian.nexus.util;

/** Cached application info for a process: uid, package, label, native lib dir and system/game flags. */
public class ToolsHelper18 {

    public int intValue;

    public int intValue2;

    public String text;

    public String text2;

    public String text3 = "";

    public boolean flag = false;

    public boolean flag2 = false;
    public boolean flag3 = false;

    public ToolsHelper18(int uid, String packageName) {
        this.intValue = uid;
        this.text = packageName;
        this.text2 = packageName;
        this.intValue2 = uid;
    }

    public String toString() {
        return "AppInfo [uid=" + intValue + ", pkg=" + text + ", name=" + text2 + ", isSystem=" + flag + ", isGame=" + flag2 + ']';
    }
}

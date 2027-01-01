package org.vekendian.nexus.script;


import java.io.IOException;
import java.io.Writer;

import org.vekendian.nexus.core.WriteHelper;


/** Groups of {@code gg.*} constants plus helpers that write argument values into the script debug log. */
public class Script$Consts {

    public Script$Const[] scriptConstArray = null;

    public Script$Const[] scriptConstArray2 = null;

    public Script$Const[] scriptConstArray3 = null;

    public Script$Const[] scriptConstArray4 = null;

    public Script$Const[] scriptConstArray5 = null;

    public Script$Const[] scriptConstArray6 = null;

    public Script$Const[] scriptConstArray7 = null;
    public Script$Const[] scriptConstArray8 = null;
    public Script$Const[] scriptConstArray9 = null;
    Script$Const[] scriptConstArray10 = null;

    Script$Consts() {
    }

    /** Writes {@code flags} as "gg.A | gg.B", appending the numeric remainder of unknown bits. */
    public static boolean isWrite(Writer writer, Script$Const[] consts, int flags) {
        try {
            boolean noneMatched = true;
            for (Script$Const constant : consts) {
                int constValue = constant.intValue;
                if ((flags & constValue) == constValue) {
                    writer.write(constant.text);
                    flags &= ~constValue;
                    if (flags != 0) {
                        writer.write(" | ");
                    }
                    noneMatched = false;
                }
            }
            if (noneMatched || flags != 0) {
                writer.write(Integer.toString(flags));
            }
            return true;
        } catch (IOException e) {
            WriteHelper.getS("Writer fail", e);
            return false;
        }
    }

    /** Writes an address in hex ("0x..."), except 0 and -1 which are written in decimal. */
    public static boolean isWrite2(Writer writer, long value) {
        String text;
        try {
            if (value == 0 || value == -1) {
                text = Long.toString(value);
            } else {
                writer.write("0x");
                text = Long.toHexString(value);
            }
            writer.write(text);
            return true;
        } catch (IOException e) {
            WriteHelper.getS("Writer fail", e);
            return false;
        }
    }

    public static boolean isWriter(Writer writer, String text) {
        return isWrite3(writer, Script.getE3(text));
    }

    /** Writes {@code text} as a quoted Lua string literal (quotes escaped unless the text is huge). */
    public static boolean isWrite3(Writer writer, String text) {
        try {
            writer.write("\"");
            if (text.length() <= 65535) {
                text = text.replace("\"", "\\\"");
            }
            writer.write(text);
            writer.write("\"");
            return true;
        } catch (IOException e) {
            WriteHelper.getS("Writer fail", e);
            return false;
        }
    }
}

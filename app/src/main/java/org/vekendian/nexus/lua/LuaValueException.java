package org.vekendian.nexus.lua;


import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;

import org.vekendian.nexus.core.WriteHelper;


/** Lua runtime error; can carry a Lua error value, a source location and the offending source line. */
public class LuaValueException extends RuntimeException {

    protected int intValue3;

    protected String text3;

    protected String text4;

    protected int intValue4;

    protected String text5;

    protected Throwable throwable;

    LuaValue luaValue4;
    protected String text6;
    public String text7;

    public LuaValueException(String message) {
        super(message);
        text7 = null;
        intValue3 = 1;
    }

    public LuaValueException(String message, int level) {
        super(message);
        text7 = null;
        intValue3 = level;
    }

    public LuaValueException(String fileName, int line, String message) {
        super(message);
        text7 = null;
        intValue3 = 1;
        text4 = fileName;
        intValue4 = line;
        runD();
    }

    public LuaValueException(String message, Throwable throwable) {
        super(message);
        text7 = null;
        this.throwable = throwable;
        intValue3 = 1;
    }

    public LuaValueException(Throwable throwable) {
        super("vm error: " + throwable);
        text7 = null;
        this.throwable = throwable;
        intValue3 = 1;
    }

    public LuaValueException(LuaValue value) {
        super(value.getIndexOf4());
        text7 = null;
        luaValue4 = value;
        intValue3 = 1;
    }

    /** Returns the "file:line" location followed by the quoted source line, read from the file (or the chunk text). */
    private String describeLocationWithSource() {
        String fileName = text4;
        if (fileName == null || intValue4 < 0)
            return text3 + '\n';
        String sourceLine;
        try {
            int lineNumber = 1;
            if (fileName.length() > 0 && fileName.charAt(0) == '@')
                fileName = fileName.substring(1);
            File file = new File(fileName);
            BufferedReader reader = new BufferedReader(new InputStreamReader(file.exists() ? new BufferedInputStream(new FileInputStream(file)) : new ByteArrayInputStream(fileName.getBytes())));
            while (lineNumber < intValue4 && reader.readLine() != null)
                lineNumber++;
            sourceLine = lineNumber == intValue4 ? truncate(reader.readLine()) : "failed read line";
        } catch (Throwable e) {
            WriteHelper.getL("Failed read source", e);
            sourceLine = "failed read source";
        }
        return text3 + "\n`" + sourceLine + '`';
    }

    private String truncate(String line) {
        if (line == null || line.length() <= 124)
            return line;
        return line.substring(0, 124) + "...";
    }

    public LuaValue getMessage2() {
        if (luaValue4 != null)
            return luaValue4;
        String message = getMessage();
        if (message != null)
            return LuaValue.getLuaString11(message);
        return null;
    }

    public void runD() {
        text3 = truncate(text4) + ":" + intValue4;
    }

    @Override
    public Throwable getCause() {
        return throwable;
    }

    @Override
    public String getMessage() {
        String fullMessage = text5;
        String prefix = text7;
        if (fullMessage != null) {
            if (prefix == null || fullMessage.startsWith(prefix))
                return fullMessage;
            return prefix + fullMessage;
        }
        String message = text6;
        if (message == null)
            message = super.getMessage();
        if (message == null)
            return null;
        boolean addPrefix = prefix != null && !message.startsWith(prefix);
        if (text3 != null)
            return (addPrefix ? prefix : "") + describeLocationWithSource() + '\n' + message;
        return addPrefix ? prefix + message : message;
    }
}

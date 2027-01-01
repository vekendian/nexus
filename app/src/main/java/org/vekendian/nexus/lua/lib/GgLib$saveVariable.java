package org.vekendian.nexus.lua.lib;


import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.RandomAccessFile;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.vekendian.nexus.core.GgNoop;
import org.vekendian.nexus.lua.Globals;
import org.vekendian.nexus.lua.LuaString;
import org.vekendian.nexus.lua.LuaTable;
import org.vekendian.nexus.lua.LuaTable2;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.Varargs;


public final class GgLib$saveVariable extends VarArgFunction {
    static final String[] STRING_ARRAY = {"address", "value", "flags", "name", "freeze", "freezeType", "freezeFrom", "freezeTo"};
    final Globals globals5;
    Writer writer2;
    Map map6;
    List list2;
    final Integer integer = 0;

    public GgLib$saveVariable(Globals globals) {
        this.globals5 = globals;
    }

    private void handleLuaTable2(LuaTable table) {
        if (((Integer) this.map6.put(table, this.integer)) == null && (table instanceof LuaTable)) {
            LuaTable2 iterator = table.getXmS3();
            while (iterator.isC()) {
                int part = 0;
                while (part < 2) {
                    LuaValue element = part == 0 ? iterator.getLuaValue() : iterator.getLuaValue2();
                    if (element instanceof LuaTable) {
                        handleLuaTable2((LuaTable) element);
                    }
                    part++;
                }
            }
        }
    }

    private void runWrite() throws IOException {
        LuaValue key = null;
        String[] commonStrings = STRING_ARRAY;
        Writer writer = this.writer2;
        List tables = this.list2;
        Map tableIds = this.map6;
        Iterator tableIterator = tables.iterator();
        int tableId = 0;
        while (tableIterator.hasNext()) {
            boolean needsHeader = true;
            tableId++;
            LuaTable2 iterator = ((LuaTable) tableIterator.next()).getXmS3();
            while (iterator.isC()) {
                int arrayIndex = iterator.getA();
                LuaValue value = iterator.getLuaValue2();
                if (value instanceof LuaTable) {
                    key = arrayIndex != 0 ? null : iterator.getLuaValue();
                } else if (arrayIndex == 0) {
                    key = iterator.getLuaValue();
                    if (!(key instanceof LuaTable)) {
                    }
                }
                if (needsHeader) {
                    writer.write("\nt=v[");
                    writer.write(Integer.toString(tableId));
                    writer.write(93);
                    needsHeader = false;
                }
                writer.write("\nt[");
                if (key == null) {
                    writer.write(Integer.toString(arrayIndex));
                } else {
                    handleWrite3(writer, commonStrings, tableIds, key);
                }
                writer.write("]=");
                handleWrite3(writer, commonStrings, tableIds, value);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b2  */
    private void runWrite2() throws IOException {
        LuaValue value;
        String[] commonStrings = STRING_ARRAY;
        this.writer2.write("local ");
        int commonCount = commonStrings.length;
        int tableId = 0;
        for (int index = 0; index < commonCount; index++) {
            this.writer2.write((char) (index + 97));
            this.writer2.write(44);
        }
        this.writer2.write("v,t=");
        for (String common : commonStrings) {
            this.writer2.write(39);
            this.writer2.write(common);
            this.writer2.write("',");
        }
        this.writer2.write("nil\nv={");
        Writer writer = this.writer2;
        Map tableIds = this.map6;
        for (LuaTable table : (Collection<LuaTable>) this.list2) {
            int nextArrayIndex = 1;
            tableId++;
            tableIds.put(table, Integer.valueOf(tableId));
            writer.write("{");
            LuaTable2 iterator = table.getXmS3();
            while (iterator.isC()) {
                int arrayIndex = iterator.getA();
                if (arrayIndex == 0) {
                    LuaValue key = iterator.getLuaValue();
                    if (!(key instanceof LuaTable)) {
                        writer.write("[");
                        handleWrite3(writer, commonStrings, tableIds, key);
                    }
                } else {
                    if (arrayIndex != nextArrayIndex) {
                        writer.write("[");
                        writer.write(Integer.toString(arrayIndex));
                    } else {
                        nextArrayIndex++;
                    }
                    value = iterator.getLuaValue2();
                    if (value instanceof LuaTable) {
                        writer.write("nil");
                    } else {
                        handleWrite3(writer, commonStrings, tableIds, value);
                    }
                    writer.write(";");
                }
                writer.write("]=");
                value = iterator.getLuaValue2();
                if (value instanceof LuaTable) {
                    writer.write("nil");
                } else {
                    handleWrite3(writer, commonStrings, tableIds, value);
                }
                writer.write(";");
            }
            writer.write("};");
        }
        writer.write("}");
    }

    private void handleWrite3(Writer writer, String[] commonStrings, Map tableIds, LuaValue value) throws IOException {
        if (value instanceof LuaTable) {
            writer.write("v[");
            writer.write(Integer.toString(((Integer) tableIds.get(value)).intValue()));
            writer.write(93);
        } else {
            if (!(value instanceof LuaString)) {
                writer.write(value.getIndexOf4());
                return;
            }
            String text = value.getIndexOf4();
            int commonCount = commonStrings.length;
            for (int index = 0; index < commonCount; index++) {
                if (text.equals(commonStrings[index])) {
                    writer.write(index + 97);
                    return;
                }
            }
            getCharAt3(writer, text);
        }
    }

    /* JADX WARN: Switch 'out' block B:18:0x0038 for B:9:0x001d already processed. Defaulting to fallback option. */
    private Appendable getCharAt3(Appendable out, String text) throws IOException {
        if (out == null) {
            out = new StringBuilder();
        }
        out.append('\'');
        int textLength = text.length();
        for (int index = 0; index < textLength; index++) {
            char ch = text.charAt(index);
            if (ch != '\'' && ch != '\\') {
                switch (ch) {
                    case 7:
                        ch = 'a';
                        out.append('\\');
                        break;
                    case '\b':
                        ch = 'b';
                        out.append('\\');
                        break;
                    case '\t':
                        ch = 't';
                        out.append('\\');
                        break;
                    case '\n':
                        ch = 'n';
                        out.append('\\');
                        break;
                    case 11:
                        ch = 'v';
                        out.append('\\');
                        break;
                    case '\f':
                        ch = 'f';
                        out.append('\\');
                        break;
                    case '\r':
                        ch = 'r';
                        out.append('\\');
                        break;
                }
            } else {
                out.append('\\');
            }
            out.append(ch);
        }
        out.append('\'');
        return out;
    }

    private void handleWrite4(LuaValue value, RandomAccessFile file) {
        try {
            BufferedWriter out = new BufferedWriter(new OutputStreamWriter(new GgLibWriteOutputStream(this, file)), 65536);
            this.writer2 = out;
            if (value instanceof LuaTable) {
                this.map6 = new HashMap();
                handleLuaTable2((LuaTable) value);
                this.list2 = new ArrayList(this.map6.keySet());
                runWrite2();
                runWrite();
                out.write("\nreturn v[" + this.map6.get(value) + "]\n");
                this.map6 = null;
            } else {
                if (value instanceof LuaString) {
                    out.write("return ");
                    getCharAt3(out, value.getIndexOf4());
                } else {
                    out.write("return ");
                    out.write(value.getIndexOf4());
                }
                out.write(10);
            }
            out.close();
            this.writer2 = null;
            this.map6 = null;
            this.list2 = null;
        } catch (Throwable e) {
            this.writer2 = null;
            this.map6 = null;
            this.list2 = null;try {

            throw e;
} catch (Throwable e2) {
    throw GgNoop.<RuntimeException>rethrow(e2);
}
        }
    }

    @Override
    public Varargs invoke(Varargs args) {
        LuaValue value = args.getLuaValue37(1);
        String pathname = args.getE(2);
        this.globals5.handleL3(pathname);
        try {
            RandomAccessFile file = GgNoopHelper.applyLength(new File(pathname), this.globals5.callbackE);
            if (file == null) {
                this.globals5.runS3();
                return LuaValue.getLuaString11("File '" + pathname + "' can not be written");
            }
            try {
                handleWrite4(value, file);
                try {
                    file.close();
                } catch (IOException unused) {
                }
                this.globals5.runS3();
                return LuaValue.LUA_VALUE5;
            } catch (Throwable e) {
                try {
                    LuaString errorMessage = LuaValue.getLuaString11(e.toString());
                    try {
                        file.close();
                    } catch (IOException e3) {
                    }
                    this.globals5.runS3();
                    return errorMessage;
                } catch (Throwable e3) {
                    try {
                        file.close();
                    } catch (IOException e4) {
                    }
                    this.globals5.runS3();
                    throw e3;
                }
            }
        } catch (IOException e) {
            this.globals5.runS3();
            return LuaValue.getLuaString11(e.toString());
        }
    }
}

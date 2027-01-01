package org.vekendian.nexus.lua;

import android.content.Context;


import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.io.PushbackInputStream;
import java.nio.channels.FileChannel;

import org.vekendian.nexus.lua.asm.LasmParser;
import org.vekendian.nexus.lua.lib.BaseLib;
import org.vekendian.nexus.lua.lib.BaseLibGgNoopInputStream;
import org.vekendian.nexus.lua.lib.CallbackE;
import org.vekendian.nexus.lua.lib.CallbackF;
import org.vekendian.nexus.lua.lib.DebugLib;
import org.vekendian.nexus.lua.lib.PackageLib;
import org.vekendian.nexus.lua.support.LasmParseException;
import org.vekendian.nexus.util.Tools;


public class Globals extends LuaTable {
    public CallbackE callbackE;
    public CallbackF callbackF;
    public BaseLib baseLib;
    public PackageLib packageLib;
    public DebugLib debugLib5;
    public GlobalsLuaFunctionCallback globalsLuaFunctionCallback;
    public GlobalsCallback globalsCallback;
    public GlobalsCallback2 globalsCallback2;
    public boolean flag5 = true;
    public int intValue14 = 0;
    public long longValue4 = 0;
    public int intValue15 = 0;
    public PrintStream printStream3 = System.out;
    public PrintStream printStream4 = System.err;
    public LuaThread luaThread2 = new LuaThread(this);
    private String text10 = null;

    public void handleL3(String fileName) {
        int openFiles = this.intValue14;
        int newOpenFiles = openFiles + 1;
        this.intValue14 = newOpenFiles;
        if (newOpenFiles < 1024) {
            return;
        }
        this.intValue14 = openFiles;
        throw new LuaValueException("Too many open files: " + newOpenFiles + "; last: " + fileName);
    }

    public void handleM3(long bytesWritten) {
        long totalWritten = this.longValue4 + bytesWritten;
        this.longValue4 = totalWritten;
        if (totalWritten < 1073741824) {
            return;
        }
        Context context = Tools.getContext2();
        throw new LuaValueException("Too many write to files: " + Tools.getFormatFileSize(context, this.longValue4) + "; last: " + Tools.getFormatFileSize(context, bytesWritten));
    }

    public LuaStringHelper4 getLuaStringHelper(InputStream inputStream, String chunkName) {
        if (this.globalsCallback == null) {
            LuaValue.getLuaValue19("No compiler.");
        }
        return this.globalsCallback.compile(GlobalsUnreadInputStream.getGlobalsUnreadInput(inputStream).getGlobalsUnreadInput2(true), chunkName);
    }

    public LuaValue getLuaValue(InputStream inputStream, String chunkName, String mode, LuaValue env) {
        try {
            try {
                LuaFunction function = this.globalsLuaFunctionCallback.load(getChannel2(inputStream, chunkName, mode), chunkName, env);
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
                return function;
            } catch (EOFException e) {
                LuaValue truncatedError = LuaValue.getLuaValue20("truncated precompiled chunk", e);
                try {
                    inputStream.close();
                } catch (IOException e2) {
                }
                return truncatedError;
            } catch (LuaValueException e) {
                throw e;
            } catch (Exception e) {
                LuaValue loadError = LuaValue.getLuaValue20("load " + chunkName + ": " + e, e);
                try {
                    inputStream.close();
                } catch (IOException e2) {
                }
                return loadError;
            }
        } catch (Throwable e) {
            try {
                inputStream.close();
            } catch (IOException e2) {
            }
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0073 A[PHI: r0
      0x0073: PHI (r0v15 long) = (r0v14 long), (r0v17 long) binds: [B:25:0x0071, B:20:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.io.PushbackInputStream, luaj.Globals$c] */
    /* JADX WARN: Type inference failed for: r9v0, types: [luaj.Globals] */
    public LuaStringHelper4 getChannel2(InputStream inputStream, String chunkName, String mode) throws IOException {
        InputStream source;
        long jPosition;
        if (mode.indexOf(98) >= 0) {
            if (this.globalsCallback2 == null) {
                LuaValue.getLuaValue19("No undumper.");
            }
            byte[] header = new byte[4];
            int headerLength = inputStream.read(header);
            byte firstByte = header[0];
            byte[] signature = ExpectedFoundHelper.BYTE_ARRAY;
            if (firstByte == signature[0] && header[1] == signature[1] && header[2] == signature[2] && header[3] == signature[3]) {
                LuaStringHelper4 prototype = this.globalsCallback2.getRethrow(inputStream, chunkName);
                if (inputStream instanceof BaseLibGgNoopInputStream) {
                    BaseLibGgNoopInputStream noopStream = (BaseLibGgNoopInputStream) inputStream;
                    InputStream innerStream = noopStream.getInputStream();
                    if (innerStream instanceof FileInputStream) {
                        jPosition = noopStream.getLongValue();
                        if (jPosition < ((FileInputStream) innerStream).getChannel().size()) {
                            prototype.intValue15 = (int) jPosition;
                        }
                    }
                } else if (inputStream instanceof FileInputStream) {
                    FileChannel channel = ((FileInputStream) inputStream).getChannel();
                    jPosition = channel.position();
                    if (jPosition < channel.size()) {
                        prototype.intValue15 = (int) jPosition;
                    }
                }
                return prototype;
            }
            if (headerLength > 0) {
                inputStream = GlobalsUnreadInputStream.getGlobalsUnreadInput(inputStream);
                ((PushbackInputStream) inputStream).unread(header, 0, headerLength);
            }
        }
        if (mode.indexOf(116) < 0) {
            throw new LuaValueException("attempt to load a text chunk (mode is '" + mode + "'");
        }
        byte[] prefix = new byte[61];
        int prefixLength = inputStream.read(prefix);
        if (prefixLength > 0) {
            GlobalsUnreadInputStream globalsUnreadInput = GlobalsUnreadInputStream.getGlobalsUnreadInput(inputStream);
            globalsUnreadInput.unread(prefix, 0, prefixLength);
            source = globalsUnreadInput;
        }
        else {
            source = inputStream;
        }
        if (new String(prefix).equals("; --[=========[ Lua assembler file generated by GameGuardian ")) {
            try {
                return new LasmParser(source).parseChunk();
            } catch (LasmParseException e) {
                throw new LuaValueException("Failed assemble: " + e.getMessage(), e);
            }
        }
        byte prefixFirstByte = prefix[0];
        byte[] binarySignature = ExpectedFoundHelper.BYTE_ARRAY;
        if (prefixFirstByte != binarySignature[0] || prefix[1] != binarySignature[1] || prefix[2] != binarySignature[2] || prefix[3] != binarySignature[3]) {
            return getLuaStringHelper(source, chunkName);
        }
        throw new LuaValueException("attempt to load a binary chunk (mode is '" + mode + "')");
    }

    public LuaValue getAbsolutePath2(String fileName) {
        try {
            InputStream inputStream = this.callbackF.getInputStream(fileName);
            String absolutePath = getCharAt2(fileName).getAbsolutePath();
            LuaValue chunk = getLuaValue(inputStream, '@' + absolutePath, "bt", this);
            if (chunk instanceof LuaClosure) {
                ((LuaClosure) chunk).text12 = absolutePath;
            }
            return chunk;
        } catch (Exception e) {
            return LuaValue.getLuaValue20("load " + fileName + ": " + e, e);
        }
    }

    public File getCharAt2(String pathname) {
        String parent = this.text10;
        return (parent == null || (pathname.length() != 0 && pathname.charAt(0) == '/')) ? new File(pathname) : new File(parent, pathname);
    }

    public void runS3() {
        int openFiles = this.intValue14;
        if (openFiles > 0) {
            this.intValue14 = openFiles - 1;
        }
    }

    public void setText10(String directory) {
        this.text10 = directory;
    }

    @Override
    public Globals getThis12() {
        return this;
    }
}

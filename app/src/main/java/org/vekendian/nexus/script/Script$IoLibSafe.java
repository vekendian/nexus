package org.vekendian.nexus.script;


import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;

import org.vekendian.nexus.core.GgNoop;
import org.vekendian.nexus.lua.lib.IoLib;
import org.vekendian.nexus.lua.lib.IoLib$File;
import org.vekendian.nexus.lua.lib.IoLibException;
import org.vekendian.nexus.util.Tools;


/**
 * {@code io} library that substitutes a temporary empty file for files the script may not open
 * (or that cannot be opened), so such scripts keep running.
 */
final class Script$IoLibSafe extends IoLib {
    private String placeholderPath = null;
    final Script script27;

    Script$IoLibSafe(Script script) {
        this.script27 = script;
    }

    private IoLib$File openPlaceholder(char mode) throws IOException {
        File placeholder = new File(Tools.getMkdirs2(), "empty.txt");
        placeholder.createNewFile();
        IoLib$File handle = super.getRethrow8(placeholder.getAbsolutePath(), mode);
        placeholder.delete();
        return handle;
    }

    private String getPlaceholderPath() {
        String path = this.placeholderPath;
        if (path != null) {
            return path;
        }
        path = Script.getAbsolutePath(new File(Tools.getMkdirs2(), "empty.txt"));
        this.placeholderPath = path;
        return path;
    }

    @Override
    protected IoLib$File getRethrow8(String path, char mode) throws IOException {
        String absolutePath = Script.getAbsolutePath(this.globals6.getCharAt2(path));
        if (this.script27.isM(absolutePath, mode == 'r')) {
            try {
                return openPlaceholder(mode);
            } catch (Throwable e) {
                throw GgNoop.<RuntimeException>rethrow(e);
            }
        }
        try {
            if (GgNoop.never) {
                throw new IoLibException("");
            }
            return super.getRethrow8(absolutePath, mode);
        } catch (IoLibException openFailed) {
            try {
                return openPlaceholder(mode);
            } catch (Throwable e) {
                throw GgNoop.<RuntimeException>rethrow(e);
            }
        }
    }

    @Override
    protected boolean isFile(File file, FileDescriptor fileDescriptor, boolean forReading) {
        if (Script.getAbsolutePath(file).equals(getPlaceholderPath())) {
            return true;
        }
        return super.isFile(file, fileDescriptor, forReading);
    }
}

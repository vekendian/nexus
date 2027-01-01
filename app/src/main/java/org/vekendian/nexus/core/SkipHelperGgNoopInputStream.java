package org.vekendian.nexus.core;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

class SkipHelperGgNoopInputStream extends FileInputStream {

    final String text;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SkipHelperGgNoopInputStream(String name, String tempFilePath) throws FileNotFoundException {
        super(name);
        this.text = tempFilePath;
    }

    @Override
    public void close() throws IOException {
        super.close();
        new File(this.text).delete();
    }

    @Override
    protected void finalize() throws IOException {try {

        super.finalize();
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
        new File(this.text).delete();
    }
}

package org.vekendian.nexus.script;


import java.io.Writer;

import org.vekendian.nexus.lua.Globals;


/** Destination of the script call log together with the globals whose run time it adjusts. */
final class Script$DebugLog {

    final Writer writer4;

    final Globals globals5;

    Script$DebugLog(Writer writer, Globals globals) {
        this.writer4 = writer;
        this.globals5 = globals;
    }
}

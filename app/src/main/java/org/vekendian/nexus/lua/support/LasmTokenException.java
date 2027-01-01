package org.vekendian.nexus.lua.support;

/** Lua assembler error reported at a specific token (semantic errors such as bad operands). */
public class LasmTokenException extends LasmParseException {
    public LasmTokenException(LasmToken token, String message) {
        super(message);
        this.fVar3 = token;
    }

    public LasmTokenException(LasmToken token, String message, Throwable cause) {
        super(message, cause);
        this.fVar3 = token;
    }
}

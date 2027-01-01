package org.vekendian.nexus.core;

public class AsmFailedException extends NumberFormatException {

    public String text2;

    public String text3;

    public AsmFailedException(String message) {
        super(message);
    }
}

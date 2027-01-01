package org.vekendian.nexus.core;

class ManualInstallException extends RuntimeException {
    public ManualInstallException(String message) {
        super(message);
    }

    public ManualInstallException(String message, Throwable cause) {
        super(message, cause);
    }
}

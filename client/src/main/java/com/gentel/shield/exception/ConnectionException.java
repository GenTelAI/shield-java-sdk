package com.gentel.shield.exception;

public class ConnectionException extends ShieldException {
    public ConnectionException() {
        super(1002, "Connection Error");
    }

    public ConnectionException(String message) {
        super(1002, message);
    }
}

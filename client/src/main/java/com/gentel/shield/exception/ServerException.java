package com.gentel.shield.exception;


public class ServerException extends ShieldException {
    public ServerException() {
        super(1100, "Shield Server Exception");
    }

    public ServerException(String message) {
        super(1100, message);
    }

    public ServerException(Integer code, String message) {
        super(code, message);
    }
}

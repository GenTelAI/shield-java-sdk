package com.gentel.shield.exception;

public class BadRequestException extends ShieldException {
    public BadRequestException() {
        super(1001, "Bad Request");
    }
}

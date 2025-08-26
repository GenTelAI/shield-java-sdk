package com.gentel.shield.exception;

import lombok.Getter;

@Getter
public class ShieldException extends RuntimeException {

    private Integer code = 0;

    public ShieldException() {
        super();
    }

    public ShieldException(Integer code, String message) {
        super(message);
        this.code = code;
    }
}

package com.gentel.shield.core;

import lombok.Getter;

@Getter
public enum Format {
    PLAIN("PLAIN"),
    BASE64("BASE64"),
    URL("URL");

    private final String name;

    private Format(String name) {
        this.name = name;
    }
}

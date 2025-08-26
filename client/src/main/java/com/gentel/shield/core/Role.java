package com.gentel.shield.core;

import lombok.Getter;

@Getter
public enum Role {
    DEVELOPER("developer"),
    SYSTEM("system"),
    USER("user"),
    ASSISTANT("assistant"),
    TOOL("tool"),
    FUNCTION("function");

    private final String name;

    private Role(String name) {
        this.name = name;
    }
}

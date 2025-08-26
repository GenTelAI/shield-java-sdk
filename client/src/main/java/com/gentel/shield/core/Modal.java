package com.gentel.shield.core;

import lombok.Getter;

@Getter
public enum Modal {
    TEXT("text"),
    IMAGE("image"),
    AUDIO("audio"),
    VIDEO("video");

    private final String name;

    private Modal(String name) {
        this.name = name;
    }
}

package com.gentel.shield.core;

import lombok.Getter;

@Getter
public enum RiskLevel {
    NONE("NONE"),
    SUSPECTED("SUSPECTED"),
    RISK("RISK"),
    UNKNOWN("UNKNOWN");

    private final String name;

    private RiskLevel(String name) {
        this.name = name;
    }
}

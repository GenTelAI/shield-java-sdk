package com.gentel.shield.core;

import lombok.Getter;

@Getter
public enum HttpRiskLevel {
    NO_RISK("NO_RISK"),
    RISK("RISK"),
    SUSPECTED("SUSPECTED"),
    ERROR("ERROR");

    private final String name;

    private HttpRiskLevel(String name) {
        this.name = name;
    }

    public RiskLevel toRiskLevel() {
        RiskLevel level = null;
        switch (this) {
            case NO_RISK:
                level = RiskLevel.NONE;
                break;
            case RISK:
                level = RiskLevel.RISK;
                break;
            case SUSPECTED:
                level = RiskLevel.SUSPECTED;
                break;
            case ERROR:
                level = RiskLevel.UNKNOWN;
                break;
            default:
                level = RiskLevel.UNKNOWN;
                break;
        }

        return level;
    }
}

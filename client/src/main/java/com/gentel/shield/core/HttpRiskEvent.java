package com.gentel.shield.core;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HttpRiskEvent {
    @JsonProperty("risk_level")
    private HttpRiskLevel level;

    @JsonProperty("risk_name")
    private String name;
}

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
public class Risk {
    @JsonProperty("name")
    private String name;

    @JsonProperty("level")
    private RiskLevel level;
}

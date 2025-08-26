package com.gentel.shield.core;

import java.util.ArrayList;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShieldResponse {
    @JsonProperty("sanitized")
    private String sanitized;

    @JsonProperty("risks")
    private ArrayList<Risk> risks;
}

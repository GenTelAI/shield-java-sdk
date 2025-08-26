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
public class ShieldRequest {
    @JsonProperty("modal")
    private Modal Modal;

    @JsonProperty("format")
    private Format format;

    @JsonProperty("role")
    private Role role;

    @JsonProperty("content")
    private String content;
}

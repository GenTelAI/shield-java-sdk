package com.gentel.shield.core;

import java.time.Instant;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GenericResponse<T> {
    @Builder.Default
    @JsonProperty("code")
    private Integer code = 0;

    @Builder.Default
    @JsonProperty("message")
    private String message = "success";

    @Builder.Default
    @JsonProperty("time")
	private Instant time = Instant.now();

    @Builder.Default
    @JsonProperty("data")
    private T data = null;
}

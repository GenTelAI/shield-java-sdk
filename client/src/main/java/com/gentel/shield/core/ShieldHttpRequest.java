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
public class ShieldHttpRequest {
    @JsonProperty("upload_type")
    private String type;

    @JsonProperty("image")
    private String image;

    @JsonProperty("text")
    private String text;

    @JsonProperty("role")
    private String role;

    public static ShieldHttpRequest fromShieldRequest(ShieldRequest sr) {
        ShieldHttpRequest shr = new ShieldHttpRequest();

        if (sr.getFormat() == Format.BASE64) {
            shr.type = sr.getFormat().getName();
        } else if (sr.getFormat() == Format.URL) {
            shr.type = sr.getFormat().getName();
        }

        if (sr.getModal() == Modal.IMAGE) {
            shr.image = sr.getContent();
        } else {
            shr.text = sr.getContent();
        }

        shr.role = sr.getRole().getName();

        return shr;
    }
}

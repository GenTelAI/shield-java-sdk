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
public class ShieldHttpResponse {
    @JsonProperty("defense_content")
    private String content;

    @JsonProperty("event_risk_level")
    private HttpRiskLevel level;

    @JsonProperty("risk_event")
    private ArrayList<HttpRiskEvent> events;

    public ShieldResponse toShieldResponse() {
        ShieldResponse sr = new ShieldResponse();

        sr.setSanitized(this.content);
        ArrayList<Risk> risks = new ArrayList<>();
        for (HttpRiskEvent httpRiskEvent : events) {
            risks.add(Risk.builder().name(httpRiskEvent.getName()).level(httpRiskEvent.getLevel().toRiskLevel()).build());
        }
        sr.setRisks(risks);

        return sr;
    }
}

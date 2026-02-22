package com.tcm.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AIInsightsResponse {

    private List<SuggestedRegressionTest> suggestedRegressionTests;
    private List<RiskAnalysisItem> riskAnalysis;
    private List<String> recommendations;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SuggestedRegressionTest {
        private Long id;
        private String title;
        private String reason;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class RiskAnalysisItem {
        private String module;
        private int score;
        private String level; // High, Medium, Low
    }
}

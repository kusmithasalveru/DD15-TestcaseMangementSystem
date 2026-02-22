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
public class BDDRunResponse {

    private String runId;
    private int totalScenarios;
    private int passed;
    private int failed;
    private int skipped;
    private String reportUrl;
    private List<ScenarioResult> scenarios;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ScenarioResult {
        private String scenarioName;
        private String status;
        private Long executionTimeMs;
    }
}

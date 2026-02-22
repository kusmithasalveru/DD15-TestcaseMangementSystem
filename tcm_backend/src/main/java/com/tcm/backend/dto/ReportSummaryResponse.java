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
public class ReportSummaryResponse {

    private double passRatePercent;
    private double failRatePercent;
    private long executionCount;
    private List<DaySummary> lastFiveDaysSummary;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class DaySummary {
        private String date;
        private long passCount;
        private long failCount;
    }
}

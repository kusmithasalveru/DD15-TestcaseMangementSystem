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
public class DashboardStatsResponse {

    private long totalTestCases;
    private long passedCount;
    private long failedCount;
    private long pendingCount;
    private List<ExecutionResponse> recentExecutions;
}

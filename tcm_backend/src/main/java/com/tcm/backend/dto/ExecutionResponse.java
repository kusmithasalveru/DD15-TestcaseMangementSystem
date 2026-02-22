package com.tcm.backend.dto;

import com.tcm.backend.entity.TestCaseStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExecutionResponse {

    private Long id;
    private Long testCaseId;
    private String testCaseTitle;
    private TestCaseStatus executionStatus;
    private String executedBy;
    private Instant executionDate;
    private String notes;
}

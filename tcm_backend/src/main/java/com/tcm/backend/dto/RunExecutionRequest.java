package com.tcm.backend.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RunExecutionRequest {

    /**
     * Test case IDs to run. If null or empty, run all (or first N for demo).
     */
    private List<@NotNull Long> testCaseIds;

    private String notes;
}

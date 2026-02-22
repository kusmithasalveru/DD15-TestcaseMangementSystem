package com.tcm.backend.dto;

import com.tcm.backend.entity.Priority;
import com.tcm.backend.entity.TestCaseStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TestCaseRequest {

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Module is required")
    private String module;

    private String preconditions;

    @NotBlank(message = "Steps are required")
    private String steps;

    @NotBlank(message = "Expected result is required")
    private String expectedResult;

    @NotNull(message = "Priority is required")
    private Priority priority;

    /** Optional: for updates (e.g. set Pass/Fail/Pending from Manage Test Cases). */
    private TestCaseStatus status;
}

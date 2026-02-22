package com.tcm.backend.dto;

import com.tcm.backend.entity.Priority;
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
public class TestCaseResponse {

    private Long id;
    private String title;
    private String module;
    private String preconditions;
    private String steps;
    private String expectedResult;
    private Priority priority;
    private TestCaseStatus status;
    private Instant createdAt;
    private Instant updatedAt;
}

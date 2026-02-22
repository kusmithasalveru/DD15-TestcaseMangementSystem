package com.tcm.backend.tdd.service;

import com.tcm.backend.dto.ExecutionResponse;
import com.tcm.backend.dto.RunExecutionRequest;
import com.tcm.backend.entity.Execution;
import com.tcm.backend.entity.TestCase;
import com.tcm.backend.entity.TestCaseStatus;
import com.tcm.backend.exception.BadRequestException;
import com.tcm.backend.exception.ResourceNotFoundException;
import com.tcm.backend.repository.ExecutionRepository;
import com.tcm.backend.repository.TestCaseRepository;
import com.tcm.backend.serviceImpl.ExecutionServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * TDD unit tests for ExecutionService.
 */
@ExtendWith(MockitoExtension.class)
class ExecutionServiceTest {

    @Mock
    private ExecutionRepository executionRepository;

    @Mock
    private TestCaseRepository testCaseRepository;

    @InjectMocks
    private ExecutionServiceImpl executionService;

    private TestCase testCase;
    private RunExecutionRequest request;

    @BeforeEach
    void setUp() {
        testCase = TestCase.builder()
                .id(1L)
                .title("Login Test")
                .module("Auth")
                .status(TestCaseStatus.PENDING)
                .build();
        request = new RunExecutionRequest();
        request.setTestCaseIds(List.of(1L));
    }

    @Test
    @DisplayName("Run executions should update test case status and save execution")
    void runExecutions_shouldSaveResults() {
        when(testCaseRepository.findById(1L)).thenReturn(Optional.of(testCase));
        when(testCaseRepository.save(any(TestCase.class))).thenReturn(testCase);
        Execution saved = Execution.builder()
                .id(1L)
                .testCaseId(1L)
                .executionStatus(TestCaseStatus.PASSED)
                .executedBy("tester")
                .executionDate(Instant.now())
                .build();
        when(executionRepository.save(any(Execution.class))).thenReturn(saved);

        List<ExecutionResponse> results = executionService.runExecutions(request, "tester");

        assertThat(results).isNotEmpty();
        verify(testCaseRepository).findById(1L);
        verify(testCaseRepository).save(any(TestCase.class));
        verify(executionRepository, atLeastOnce()).save(any(Execution.class));
    }

    @Test
    @DisplayName("Run executions should throw when test case not found")
    void runExecutions_shouldThrowWhenTestCaseNotFound() {
        when(testCaseRepository.findById(999L)).thenReturn(Optional.empty());
        request.setTestCaseIds(List.of(999L));

        assertThatThrownBy(() -> executionService.runExecutions(request, "tester"))
                .isInstanceOf(ResourceNotFoundException.class);
        verify(testCaseRepository).findById(999L);
    }

    @Test
    @DisplayName("Get execution history should return list")
    void getExecutionHistory_shouldReturnList() {
        Execution exec = Execution.builder()
                .id(1L)
                .testCaseId(1L)
                .testCase(testCase)
                .executionStatus(TestCaseStatus.PASSED)
                .executedBy("tester")
                .executionDate(Instant.now())
                .build();
        when(executionRepository.findAllByOrderByExecutionDateDesc(any()))
                .thenReturn(List.of(exec));

        List<ExecutionResponse> history = executionService.getExecutionHistory(10);

        assertThat(history).hasSize(1);
        verify(executionRepository).findAllByOrderByExecutionDateDesc(any());
    }
}

package com.tcm.backend.serviceImpl;

import com.tcm.backend.dto.ExecutionResponse;
import com.tcm.backend.dto.RunExecutionRequest;
import com.tcm.backend.entity.Execution;
import com.tcm.backend.entity.TestCase;
import com.tcm.backend.entity.TestCaseStatus;
import com.tcm.backend.exception.BadRequestException;
import com.tcm.backend.exception.ResourceNotFoundException;
import com.tcm.backend.repository.ExecutionRepository;
import com.tcm.backend.repository.TestCaseRepository;
import com.tcm.backend.service.ExecutionService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class ExecutionServiceImpl implements ExecutionService {

    private final ExecutionRepository executionRepository;
    private final TestCaseRepository testCaseRepository;
    private final Random random = new Random();

    @Override
    @Transactional
    public List<ExecutionResponse> runExecutions(RunExecutionRequest request, String executedBy) {
        List<Long> ids = request.getTestCaseIds() != null && !request.getTestCaseIds().isEmpty()
                ? request.getTestCaseIds()
                : testCaseRepository.findAll(PageRequest.of(0, 50)).stream().map(TestCase::getId).toList();

        if (ids.isEmpty()) {
            throw new BadRequestException("No test cases to execute");
        }

        List<ExecutionResponse> results = new ArrayList<>();
        for (Long testCaseId : ids) {
            TestCase tc = testCaseRepository.findById(testCaseId)
                    .orElseThrow(() -> new ResourceNotFoundException("TestCase", testCaseId));
            // Simulate: ~70% pass, ~30% fail
            TestCaseStatus result = random.nextDouble() < 0.7 ? TestCaseStatus.PASSED : TestCaseStatus.FAILED;
            tc.setStatus(result);
            testCaseRepository.save(tc);

            Execution execution = Execution.builder()
                    .testCaseId(testCaseId)
                    .executionStatus(result)
                    .executedBy(executedBy)
                    .notes(request.getNotes())
                    .build();
            execution = executionRepository.save(execution);
            results.add(toResponse(execution, tc.getTitle()));
        }
        return results;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ExecutionResponse> getExecutionHistory(int limit) {
        List<Execution> list = executionRepository.findAllByOrderByExecutionDateDesc(PageRequest.of(0, limit));
        return list.stream()
                .map(e -> toResponse(e, e.getTestCase() != null ? e.getTestCase().getTitle() : "Test Case #" + e.getTestCaseId()))
                .toList();
    }

    private ExecutionResponse toResponse(Execution e, String testCaseTitle) {
        return ExecutionResponse.builder()
                .id(e.getId())
                .testCaseId(e.getTestCaseId())
                .testCaseTitle(testCaseTitle)
                .executionStatus(e.getExecutionStatus())
                .executedBy(e.getExecutedBy())
                .executionDate(e.getExecutionDate())
                .notes(e.getNotes())
                .build();
    }
}

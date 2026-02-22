package com.tcm.backend.serviceImpl;

import com.tcm.backend.dto.DashboardStatsResponse;
import com.tcm.backend.dto.ExecutionResponse;
import com.tcm.backend.repository.ExecutionRepository;
import com.tcm.backend.repository.TestCaseRepository;
import com.tcm.backend.entity.Execution;
import com.tcm.backend.entity.TestCaseStatus;
import com.tcm.backend.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final TestCaseRepository testCaseRepository;
    private final ExecutionRepository executionRepository;

    @Override
    @Transactional(readOnly = true)
    public DashboardStatsResponse getStats() {
        long total = testCaseRepository.count();
        long passed = testCaseRepository.countByStatus(TestCaseStatus.PASSED);
        long failed = testCaseRepository.countByStatus(TestCaseStatus.FAILED);
        long pending = testCaseRepository.countByStatus(TestCaseStatus.PENDING);

        List<Execution> recent = executionRepository.findAllByOrderByExecutionDateDesc(PageRequest.of(0, 10));
        List<ExecutionResponse> recentResponses = recent.stream()
                .map(this::toExecutionResponse)
                .collect(Collectors.toList());

        return DashboardStatsResponse.builder()
                .totalTestCases(total)
                .passedCount(passed)
                .failedCount(failed)
                .pendingCount(pending)
                .recentExecutions(recentResponses)
                .build();
    }

    private ExecutionResponse toExecutionResponse(Execution e) {
        String title = e.getTestCase() != null ? e.getTestCase().getTitle() : "Test Case #" + e.getTestCaseId();
        return ExecutionResponse.builder()
                .id(e.getId())
                .testCaseId(e.getTestCaseId())
                .testCaseTitle(title)
                .executionStatus(e.getExecutionStatus())
                .executedBy(e.getExecutedBy())
                .executionDate(e.getExecutionDate())
                .notes(e.getNotes())
                .build();
    }
}

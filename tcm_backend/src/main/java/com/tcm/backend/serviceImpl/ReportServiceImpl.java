package com.tcm.backend.serviceImpl;

import com.tcm.backend.dto.ReportSummaryResponse;
import com.tcm.backend.entity.Execution;
import com.tcm.backend.entity.TestCaseStatus;
import com.tcm.backend.repository.ExecutionRepository;
import com.tcm.backend.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {

    private final ExecutionRepository executionRepository;

    @Override
    @Transactional(readOnly = true)
    public ReportSummaryResponse getSummary() {
        Instant fiveDaysAgo = LocalDate.now().minusDays(5).atStartOfDay(ZoneOffset.UTC).toInstant();
        List<Execution> recent = executionRepository.findExecutionsSince(fiveDaysAgo);

        long passCount = recent.stream().filter(e -> e.getExecutionStatus() == TestCaseStatus.PASSED).count();
        long failCount = recent.stream().filter(e -> e.getExecutionStatus() == TestCaseStatus.FAILED).count();
        long total = passCount + failCount;
        double passRate = total > 0 ? (passCount * 100.0 / total) : 0;
        double failRate = total > 0 ? (failCount * 100.0 / total) : 0;

        Map<String, List<Execution>> byDate = recent.stream()
                .collect(Collectors.groupingBy((Execution e) -> LocalDate.ofInstant(e.getExecutionDate(), ZoneOffset.UTC)
                        .format(DateTimeFormatter.ISO_LOCAL_DATE)));

        List<ReportSummaryResponse.DaySummary> lastFiveDays = new ArrayList<>();
        for (int i = 4; i >= 0; i--) {
            String date = LocalDate.now().minusDays(i).format(DateTimeFormatter.ISO_LOCAL_DATE);
            List<Execution> dayExecutions = byDate.getOrDefault(date, List.of());
            long p = dayExecutions.stream().filter(e -> e.getExecutionStatus() == TestCaseStatus.PASSED).count();
            long f = dayExecutions.stream().filter(e -> e.getExecutionStatus() == TestCaseStatus.FAILED).count();
            lastFiveDays.add(new ReportSummaryResponse.DaySummary(date, p, f));
        }

        return ReportSummaryResponse.builder()
                .passRatePercent(Math.round(passRate * 100.0) / 100.0)
                .failRatePercent(Math.round(failRate * 100.0) / 100.0)
                .executionCount(recent.size())
                .lastFiveDaysSummary(lastFiveDays)
                .build();
    }
}

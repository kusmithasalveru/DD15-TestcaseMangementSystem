package com.tcm.backend.serviceImpl;

import com.tcm.backend.dto.AIInsightsResponse;
import com.tcm.backend.entity.TestCase;
import com.tcm.backend.repository.TestCaseRepository;
import com.tcm.backend.service.AIInsightsService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Mock AI insights: suggests regression tests and risk analysis from existing data.
 */
@Service
@RequiredArgsConstructor
public class AIInsightsServiceImpl implements AIInsightsService {

    private final TestCaseRepository testCaseRepository;

    @Override
    @Transactional(readOnly = true)
    public AIInsightsResponse getInsights() {
        List<TestCase> all = testCaseRepository.findAll(PageRequest.of(0, 100)).getContent();

        List<AIInsightsResponse.SuggestedRegressionTest> suggested = new ArrayList<>();
        for (TestCase tc : all.stream().limit(5).toList()) {
            String reason = "Core flow".equals(tc.getModule()) ? "Critical path" : "Recently updated module";
            suggested.add(new AIInsightsResponse.SuggestedRegressionTest(tc.getId(), tc.getTitle(), reason));
        }
        if (suggested.isEmpty()) {
            suggested.add(new AIInsightsResponse.SuggestedRegressionTest(1L, "User Login with valid credentials", "Core auth flow"));
            suggested.add(new AIInsightsResponse.SuggestedRegressionTest(2L, "Password reset flow", "Security critical"));
        }

        Map<String, Long> moduleCounts = all.stream()
                .collect(Collectors.groupingBy(TestCase::getModule, Collectors.counting()));
        List<AIInsightsResponse.RiskAnalysisItem> riskAnalysis = new ArrayList<>();
        moduleCounts.forEach((module, count) -> {
            int score = (int) Math.min(95, 50 + count * 10);
            String level = score >= 70 ? "High" : score >= 40 ? "Medium" : "Low";
            riskAnalysis.add(new AIInsightsResponse.RiskAnalysisItem(module, score, level));
        });
        if (riskAnalysis.isEmpty()) {
            riskAnalysis.add(new AIInsightsResponse.RiskAnalysisItem("Authentication", 85, "High"));
            riskAnalysis.add(new AIInsightsResponse.RiskAnalysisItem("Reports", 45, "Medium"));
        }

        List<String> recommendations = List.of(
                "Run full regression on Authentication module after last deploy.",
                "Consider adding E2E tests for export flows."
        );

        return AIInsightsResponse.builder()
                .suggestedRegressionTests(suggested)
                .riskAnalysis(riskAnalysis)
                .recommendations(recommendations)
                .build();
    }
}

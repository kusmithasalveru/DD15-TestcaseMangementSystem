package com.tcm.backend.serviceImpl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tcm.backend.dto.BDDRunResponse;
import com.tcm.backend.entity.BDDExecutionResult;
import com.tcm.backend.repository.BDDExecutionResultRepository;
import com.tcm.backend.service.BDDTestRunService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * Runs BDD tests by invoking Maven Surefire, then parses Cucumber JSON report and persists results.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class BDDTestRunServiceImpl implements BDDTestRunService {

    private final BDDExecutionResultRepository repository;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Value("${app.bdd.maven.home:}")
    private String mavenHome;

    @Override
    public BDDRunResponse runBDDTests() {
        String runId = UUID.randomUUID().toString();
        List<BDDExecutionResult> saved = new ArrayList<>();
        int total = 0, passed = 0, failed = 0, skipped = 0;

        try {
            ProcessBuilder pb = new ProcessBuilder();
            String userDir = System.getProperty("user.dir");
            boolean isWindows = System.getProperty("os.name").toLowerCase().contains("win");
            if (isWindows) {
                pb.command("cmd", "/c", "mvn", "test", "-Dtest=CucumberTestRunner", "-q");
            } else {
                pb.command("mvn", "test", "-Dtest=CucumberTestRunner", "-q");
            }
            pb.directory(new File(userDir));
            pb.redirectErrorStream(true);
            Process process = pb.start();
            boolean finished = process.waitFor(5, TimeUnit.MINUTES);
            if (!finished) {
                process.destroyForcibly();
                log.warn("BDD test run timed out");
            }

            Path jsonReport = Path.of(userDir, "target", "cucumber-reports", "cucumber-report.json");
            if (Files.exists(jsonReport)) {
                JsonNode root = objectMapper.readTree(jsonReport.toFile());
                for (JsonNode feature : root) {
                    if (!feature.has("elements")) continue;
                    for (JsonNode element : feature.get("elements")) {
                        String type = element.has("type") ? element.get("type").asText() : "";
                        if (!"scenario".equalsIgnoreCase(type) && !"scenario_outline".equalsIgnoreCase(type)) continue;
                        String name = element.has("name") ? element.get("name").asText() : "Unknown";
                        String status = "PASSED";
                        long durationNs = 0;
                        String errorMsg = null;
                        if (element.has("steps")) {
                            for (JsonNode step : element.get("steps")) {
                                JsonNode res = step.has("result") ? step.get("result") : null;
                                if (res != null && res.has("duration")) durationNs += res.get("duration").asLong();
                                if (res != null && res.has("status")) {
                                    String s = res.get("status").asText().toLowerCase();
                                    if ("failed".equals(s)) {
                                        status = "FAILED";
                                        if (res.has("error_message")) errorMsg = res.get("error_message").asText();
                                    } else if ("skipped".equals(s) || "pending".equals(s)) {
                                        if (!"FAILED".equals(status)) status = "SKIPPED";
                                    }
                                }
                            }
                        }
                        total++;
                        if ("PASSED".equals(status)) passed++;
                        else if ("FAILED".equals(status)) failed++;
                        else skipped++;
                        BDDExecutionResult resultEntity = BDDExecutionResult.builder()
                                .scenarioName(name)
                                .status(status)
                                .executionTimeMs(durationNs / 1_000_000)
                                .executedAt(Instant.now())
                                .runId(runId)
                                .errorMessage(errorMsg)
                                .build();
                        resultEntity = repository.save(resultEntity);
                        saved.add(resultEntity);
                    }
                }
            }
        } catch (Exception e) {
            log.error("BDD test run failed", e);
            failed++;
            total++;
            BDDExecutionResult err = repository.save(BDDExecutionResult.builder()
                    .scenarioName("BDD Run")
                    .status("FAILED")
                    .runId(runId)
                    .executedAt(Instant.now())
                    .errorMessage(e.getMessage())
                    .build());
            saved.add(err);
        }

        List<BDDRunResponse.ScenarioResult> scenarioResults = saved.stream()
                .map(r -> new BDDRunResponse.ScenarioResult(
                        r.getScenarioName(),
                        r.getStatus(),
                        r.getExecutionTimeMs()))
                .toList();

        return BDDRunResponse.builder()
                .runId(runId)
                .totalScenarios(total)
                .passed(passed)
                .failed(failed)
                .skipped(skipped)
                .reportUrl("/reports/cucumber-report.html")
                .scenarios(scenarioResults)
                .build();
    }
}

package com.tcm.backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

/**
 * Stores result of one BDD scenario execution (from Cucumber run).
 */
@Entity
@Table(name = "bdd_execution_results")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BDDExecutionResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "scenario_name", nullable = false, length = 500)
    private String scenarioName;

    @Column(nullable = false, length = 20)
    private String status; // PASSED, FAILED, SKIPPED

    @Column(name = "execution_time_ms")
    private Long executionTimeMs;

    @Column(name = "executed_at", nullable = false)
    private Instant executedAt;

    @Column(name = "run_id", length = 100)
    private String runId; // optional: group results from same /run-bdd call

    @Column(name = "error_message", columnDefinition = "TEXT")
    private String errorMessage;

    @PrePersist
    protected void onCreate() {
        if (executedAt == null) executedAt = Instant.now();
    }
}

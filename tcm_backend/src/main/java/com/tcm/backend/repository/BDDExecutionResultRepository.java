package com.tcm.backend.repository;

import com.tcm.backend.entity.BDDExecutionResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BDDExecutionResultRepository extends JpaRepository<BDDExecutionResult, Long> {

    List<BDDExecutionResult> findByRunIdOrderByExecutedAtDesc(String runId);
}

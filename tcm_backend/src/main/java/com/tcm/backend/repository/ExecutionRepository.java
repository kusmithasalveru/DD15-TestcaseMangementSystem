package com.tcm.backend.repository;

import com.tcm.backend.entity.Execution;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

@Repository
public interface ExecutionRepository extends JpaRepository<Execution, Long> {

    List<Execution> findAllByOrderByExecutionDateDesc(Pageable pageable);

    List<Execution> findByTestCaseIdOrderByExecutionDateDesc(Long testCaseId, Pageable pageable);

    @Query("SELECT e FROM Execution e WHERE e.executionDate >= :since ORDER BY e.executionDate DESC")
    List<Execution> findExecutionsSince(Instant since);
}

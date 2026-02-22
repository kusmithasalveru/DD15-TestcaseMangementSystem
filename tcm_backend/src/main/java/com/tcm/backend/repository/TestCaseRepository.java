package com.tcm.backend.repository;

import com.tcm.backend.entity.TestCase;
import com.tcm.backend.entity.TestCaseStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface TestCaseRepository extends JpaRepository<TestCase, Long> {

    long countByStatus(TestCaseStatus status);

    @Query("SELECT t FROM TestCase t WHERE " +
           "(:search IS NULL OR :search = '' OR LOWER(t.title) LIKE LOWER(CONCAT('%', :search, '%')) OR LOWER(t.module) LIKE LOWER(CONCAT('%', :search, '%'))) " +
           "AND (:status IS NULL OR t.status = :status)")
    Page<TestCase> findBySearchAndStatus(@Param("search") String search,
                                         @Param("status") TestCaseStatus status,
                                         Pageable pageable);
}

package com.tcm.backend.service;

import com.tcm.backend.dto.TestCaseRequest;
import com.tcm.backend.dto.TestCaseResponse;
import com.tcm.backend.entity.TestCaseStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TestCaseService {

    TestCaseResponse create(TestCaseRequest request);

    Page<TestCaseResponse> findAll(String search, TestCaseStatus status, Pageable pageable);

    TestCaseResponse findById(Long id);

    TestCaseResponse update(Long id, TestCaseRequest request);

    void deleteById(Long id);
}

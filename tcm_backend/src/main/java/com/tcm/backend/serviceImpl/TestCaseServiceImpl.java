package com.tcm.backend.serviceImpl;

import com.tcm.backend.dto.TestCaseRequest;
import com.tcm.backend.dto.TestCaseResponse;
import com.tcm.backend.entity.TestCase;
import com.tcm.backend.entity.TestCaseStatus;
import com.tcm.backend.exception.ResourceNotFoundException;
import com.tcm.backend.repository.TestCaseRepository;
import com.tcm.backend.service.TestCaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TestCaseServiceImpl implements TestCaseService {

    private final TestCaseRepository testCaseRepository;

    @Override
    @Transactional
    public TestCaseResponse create(TestCaseRequest request) {
        TestCase entity = TestCase.builder()
                .title(request.getTitle())
                .module(request.getModule())
                .preconditions(request.getPreconditions())
                .steps(request.getSteps())
                .expectedResult(request.getExpectedResult())
                .priority(request.getPriority())
                .status(TestCaseStatus.PENDING)
                .build();
        entity = testCaseRepository.save(entity);
        return toResponse(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TestCaseResponse> findAll(String search, TestCaseStatus status, Pageable pageable) {
        String searchTerm = (search != null && search.trim().isEmpty()) ? null : search;
        return testCaseRepository.findBySearchAndStatus(searchTerm, status, pageable)
                .map(this::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public TestCaseResponse findById(Long id) {
        TestCase tc = testCaseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("TestCase", id));
        return toResponse(tc);
    }

    @Override
    @Transactional
    public TestCaseResponse update(Long id, TestCaseRequest request) {
        TestCase entity = testCaseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("TestCase", id));
        entity.setTitle(request.getTitle());
        entity.setModule(request.getModule());
        entity.setPreconditions(request.getPreconditions());
        entity.setSteps(request.getSteps());
        entity.setExpectedResult(request.getExpectedResult());
        entity.setPriority(request.getPriority());
        if (request.getStatus() != null) {
            entity.setStatus(request.getStatus());
        }
        entity = testCaseRepository.save(entity);
        return toResponse(entity);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (!testCaseRepository.existsById(id)) {
            throw new ResourceNotFoundException("TestCase", id);
        }
        testCaseRepository.deleteById(id);
    }

    private TestCaseResponse toResponse(TestCase tc) {
        return TestCaseResponse.builder()
                .id(tc.getId())
                .title(tc.getTitle())
                .module(tc.getModule())
                .preconditions(tc.getPreconditions())
                .steps(tc.getSteps())
                .expectedResult(tc.getExpectedResult())
                .priority(tc.getPriority())
                .status(tc.getStatus())
                .createdAt(tc.getCreatedAt())
                .updatedAt(tc.getUpdatedAt())
                .build();
    }
}

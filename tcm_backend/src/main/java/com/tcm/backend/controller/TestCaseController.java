package com.tcm.backend.controller;

import com.tcm.backend.dto.TestCaseRequest;
import com.tcm.backend.dto.TestCaseResponse;
import com.tcm.backend.entity.TestCaseStatus;
import com.tcm.backend.service.TestCaseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/testcases")
@RequiredArgsConstructor
public class TestCaseController {

    private final TestCaseService testCaseService;

    @PostMapping
    public ResponseEntity<TestCaseResponse> create(@Valid @RequestBody TestCaseRequest request) {
        TestCaseResponse created = testCaseService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public ResponseEntity<Page<TestCaseResponse>> getAll(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) TestCaseStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<TestCaseResponse> result = testCaseService.findAll(search, status, pageable);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TestCaseResponse> getById(@PathVariable Long id) {
        TestCaseResponse response = testCaseService.findById(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TestCaseResponse> update(@PathVariable Long id,
                                                  @Valid @RequestBody TestCaseRequest request) {
        TestCaseResponse updated = testCaseService.update(id, request);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        testCaseService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

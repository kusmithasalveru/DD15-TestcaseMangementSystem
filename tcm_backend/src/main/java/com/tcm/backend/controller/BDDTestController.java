package com.tcm.backend.controller;

import com.tcm.backend.dto.BDDRunResponse;
import com.tcm.backend.service.BDDTestRunService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Triggers BDD (Cucumber) test run and returns summary.
 * Requires authentication (JWT).
 */
@RestController
@RequestMapping("/api/tests")
@RequiredArgsConstructor
public class BDDTestController {

    private final BDDTestRunService bddTestRunService;

    @PostMapping("/run-bdd")
    public ResponseEntity<BDDRunResponse> runBDD() {
        BDDRunResponse response = bddTestRunService.runBDDTests();
        return ResponseEntity.ok(response);
    }
}

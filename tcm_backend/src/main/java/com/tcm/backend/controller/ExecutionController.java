package com.tcm.backend.controller;

import com.tcm.backend.dto.ExecutionResponse;
import com.tcm.backend.dto.RunExecutionRequest;
import com.tcm.backend.service.ExecutionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/executions")
@RequiredArgsConstructor
public class ExecutionController {

    private final ExecutionService executionService;

    @PostMapping("/run")
    public ResponseEntity<List<ExecutionResponse>> run(@Valid @RequestBody RunExecutionRequest request,
                                                       Authentication authentication) {
        String executedBy = authentication != null ? authentication.getName() : "system";
        List<ExecutionResponse> results = executionService.runExecutions(request, executedBy);
        return ResponseEntity.ok(results);
    }

    @GetMapping("/history")
    public ResponseEntity<List<ExecutionResponse>> history(
            @RequestParam(defaultValue = "20") int limit) {
        List<ExecutionResponse> history = executionService.getExecutionHistory(limit);
        return ResponseEntity.ok(history);
    }
}

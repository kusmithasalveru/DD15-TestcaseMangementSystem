package com.tcm.backend.controller;

import com.tcm.backend.dto.AIInsightsResponse;
import com.tcm.backend.service.AIInsightsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai-insights")
@RequiredArgsConstructor
public class AIInsightsController {

    private final AIInsightsService aiInsightsService;

    @GetMapping
    public ResponseEntity<AIInsightsResponse> getInsights() {
        AIInsightsResponse insights = aiInsightsService.getInsights();
        return ResponseEntity.ok(insights);
    }
}

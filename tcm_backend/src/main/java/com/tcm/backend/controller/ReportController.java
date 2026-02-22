package com.tcm.backend.controller;

import com.tcm.backend.dto.ReportSummaryResponse;
import com.tcm.backend.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/summary")
    public ResponseEntity<ReportSummaryResponse> getSummary() {
        ReportSummaryResponse summary = reportService.getSummary();
        return ResponseEntity.ok(summary);
    }
}

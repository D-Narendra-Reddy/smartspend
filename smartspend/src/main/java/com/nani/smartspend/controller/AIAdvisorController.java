package com.nani.smartspend.controller;

import com.nani.smartspend.service.AIAdvisorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
public class AIAdvisorController {

    private final AIAdvisorService aiAdvisorService;

    @PostMapping("/ask")
    public ResponseEntity<String> askAdvisor(@RequestParam String question) {
        return ResponseEntity.ok(aiAdvisorService.askAdvisor(question));
    }

    @GetMapping("/monthly-summary")
    public ResponseEntity<String> getMonthlySummary() {
        return ResponseEntity.ok(aiAdvisorService.generateMonthlySummary());
    }
}
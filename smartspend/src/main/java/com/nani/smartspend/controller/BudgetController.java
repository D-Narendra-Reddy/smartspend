package com.nani.smartspend.controller;

import com.nani.smartspend.model.Budget;
import com.nani.smartspend.service.BudgetService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/budgets")
@RequiredArgsConstructor
public class BudgetController {

    private final BudgetService budgetService;

    @PostMapping
    public ResponseEntity<Budget> setBudget(@RequestBody Budget budget) {
        return ResponseEntity.ok(budgetService.setBudget(budget));
    }

    @GetMapping
    public ResponseEntity<List<Budget>> getBudgets(
            @RequestParam int month,
            @RequestParam int year) {
        return ResponseEntity.ok(budgetService.getBudgets(month, year));
    }

    @GetMapping("/status")
    public ResponseEntity<Map<String, String>> getBudgetStatus(
            @RequestParam int month,
            @RequestParam int year) {
        return ResponseEntity.ok(budgetService.getBudgetStatus(month, year));
    }
}
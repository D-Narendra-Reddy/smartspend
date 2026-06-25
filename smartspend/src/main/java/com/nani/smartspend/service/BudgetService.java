package com.nani.smartspend.service;

import com.nani.smartspend.model.*;
import com.nani.smartspend.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
@RequiredArgsConstructor
public class BudgetService {

    private final BudgetRepository budgetRepository;
    private final TransactionRepository transactionRepository;

    public Budget setBudget(Budget budget) {
        return budgetRepository.save(budget);
    }

    public List<Budget> getBudgets(int month, int year) {
        return budgetRepository.findByMonthAndYear(month, year);
    }

    // Check which categories exceeded budget
    public Map<String, String> getBudgetStatus(int month, int year) {
        List<Budget> budgets = budgetRepository.findByMonthAndYear(month, year);
        List<Object[]> expenses = transactionRepository.getTotalExpenseByCategory();

        Map<Category, Double> expenseMap = new HashMap<>();
        for (Object[] row : expenses) {
            expenseMap.put((Category) row[0], (Double) row[1]);
        }

        Map<String, String> status = new LinkedHashMap<>();
        for (Budget b : budgets) {
            double spent = expenseMap.getOrDefault(b.getCategory(), 0.0);
            String statusMsg = spent > b.getMonthlyLimit()
                    ? String.format("❌ EXCEEDED by ₹%.2f", spent - b.getMonthlyLimit())
                    : String.format("✅ Within limit. Remaining: ₹%.2f", b.getMonthlyLimit() - spent);
            status.put(b.getCategory().name(), statusMsg);
        }
        return status;
    }
}
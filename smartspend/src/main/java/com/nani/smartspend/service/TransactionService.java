package com.nani.smartspend.service;

import com.nani.smartspend.model.*;
import com.nani.smartspend.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.*;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public Transaction addTransaction(Transaction transaction) {
        return transactionRepository.save(transaction);
    }

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    public Transaction getById(Long id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
    }

    public void deleteTransaction(Long id) {
        transactionRepository.deleteById(id);
    }

    public List<Transaction> getByDateRange(LocalDate start, LocalDate end) {
        return transactionRepository.findByDateBetween(start, end);
    }

    public Map<String, Double> getSummary() {
        Double income = transactionRepository.getTotalIncome();
        Double expense = transactionRepository.getTotalExpense();
        income = income != null ? income : 0.0;
        expense = expense != null ? expense : 0.0;

        Map<String, Double> summary = new LinkedHashMap<>();
        summary.put("totalIncome", income);
        summary.put("totalExpense", expense);
        summary.put("netSavings", income - expense);
        return summary;
    }

    public List<Object[]> getExpenseByCategory() {
        return transactionRepository.getTotalExpenseByCategory();
    }
}
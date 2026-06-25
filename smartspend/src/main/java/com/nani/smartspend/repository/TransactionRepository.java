package com.nani.smartspend.repository;

import com.nani.smartspend.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByType(String type);

    List<Transaction> findByCategory(Category category);

    List<Transaction> findByDateBetween(LocalDate start, LocalDate end);

    @Query("SELECT t.category, SUM(t.amount) FROM Transaction t " +
            "WHERE t.type = 'EXPENSE' GROUP BY t.category")
    List<Object[]> getTotalExpenseByCategory();

    @Query("SELECT SUM(t.amount) FROM Transaction t WHERE t.type = 'INCOME'")
    Double getTotalIncome();

    @Query("SELECT SUM(t.amount) FROM Transaction t WHERE t.type = 'EXPENSE'")
    Double getTotalExpense();
}
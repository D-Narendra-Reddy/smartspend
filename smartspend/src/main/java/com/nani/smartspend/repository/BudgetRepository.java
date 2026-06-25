package com.nani.smartspend.repository;

import com.nani.smartspend.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.*;

@Repository
public interface BudgetRepository extends JpaRepository<Budget, Long> {
    Optional<Budget> findByCategoryAndMonthAndYear(Category category, int month, int year);
    List<Budget> findByMonthAndYear(int month, int year);
}
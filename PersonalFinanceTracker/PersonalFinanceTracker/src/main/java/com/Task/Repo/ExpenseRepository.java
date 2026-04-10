package com.Task.Repo;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Task.Entity.Expense;
import com.Task.Entity.User;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    
    List<Expense> findByUserAndTransactionDateBetweenOrderByTransactionDateDesc(
        User user, LocalDate startDate, LocalDate endDate);
    
    List<Expense> findByUserOrderByTransactionDateDesc(User user);
    
    List<Expense> findByUserAndCategoryOrderByTransactionDateDesc(User user, String category);
    
    List<Expense> findByUserAndTransactionDate(User user, LocalDate transactionDate);
    
    Long countByUserAndCategory(User user, String category);
}

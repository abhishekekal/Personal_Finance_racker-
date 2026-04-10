package com.Task.Repo;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Task.Entity.Budget;
import com.Task.Entity.User;

import java.util.List;
import java.util.Optional;

@Repository
public interface BudgetRepository extends JpaRepository<Budget, Long> {
    
    List<Budget> findByUserAndMonthYear(User user, String monthYear);
    
    Optional<Budget> findByUserAndCategoryAndMonthYear(User user, String category, String monthYear);
    
    List<Budget> findByUser(User user);
}

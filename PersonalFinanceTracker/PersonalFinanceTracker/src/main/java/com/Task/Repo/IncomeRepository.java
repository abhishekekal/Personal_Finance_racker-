package com.Task.Repo;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Task.Entity.Income;
import com.Task.Entity.User;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface IncomeRepository extends JpaRepository<Income, Long> {
    
    List<Income> findByUserAndIncomeDateBetweenOrderByIncomeDateDesc(
        User user, LocalDate startDate, LocalDate endDate);
    
    List<Income> findByUserOrderByIncomeDateDesc(User user);
    
    List<Income> findByUserAndSource(User user, String source);
    List<Income> findByUserAndRecurring(User user, boolean recurring);
}
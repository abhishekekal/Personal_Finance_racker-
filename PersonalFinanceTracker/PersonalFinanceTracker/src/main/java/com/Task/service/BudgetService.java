package com.Task.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Task.Entity.Budget;
import com.Task.Entity.Expense;
import com.Task.Entity.User;
import com.Task.Repo.BudgetRepository;
import com.Task.Repo.ExpenseRepository;
import com.Task.dto.BudgetRequest;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
public class BudgetService {
    
    @Autowired
    private BudgetRepository budgetRepository;
    
    @Autowired
    private ExpenseRepository expenseRepository;
    
    public Budget setBudget(User user, BudgetRequest request) {
        Optional<Budget> existingBudget = budgetRepository.findByUserAndCategoryAndMonthYear(
            user, request.getCategory(), request.getMonthYear());
        
        if (existingBudget.isPresent()) {
            Budget budget = existingBudget.get();
            budget.setBudgetAmount(request.getBudgetAmount());
            return budgetRepository.save(budget);
        } else {
            Budget budget = new Budget();
            budget.setCategory(request.getCategory());
            budget.setBudgetAmount(request.getBudgetAmount());
            budget.setMonthYear(request.getMonthYear());
            budget.setUser(user);
            return budgetRepository.save(budget);
        }
    }
    
    public List<Map<String, Object>> getBudgetsWithProgress(User user, String monthYear) {
        List<Budget> budgets = budgetRepository.findByUserAndMonthYear(user, monthYear);
        List<Map<String, Object>> budgetsWithProgress = new ArrayList<>();
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
        LocalDate startDate = LocalDate.parse(monthYear + "-01", DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        LocalDate endDate = startDate.plusMonths(1).minusDays(1);
        
        List<Expense> allExpenses = expenseRepository.findByUserAndTransactionDateBetweenOrderByTransactionDateDesc(
            user, startDate, endDate);
        
        for (Budget budget : budgets) {
            double spent = allExpenses.stream()
                .filter(e -> e.getCategory().equals(budget.getCategory()))
                .mapToDouble(Expense::getAmount)
                .sum();
            
            Map<String, Object> budgetInfo = new HashMap<>();
            budgetInfo.put("category", budget.getCategory());
            budgetInfo.put("budgetAmount", budget.getBudgetAmount());
            budgetInfo.put("spent", spent);
            budgetInfo.put("remaining", budget.getBudgetAmount() - spent);
            budgetInfo.put("progress", Math.min((spent / budget.getBudgetAmount()) * 100, 100));
            
            budgetsWithProgress.add(budgetInfo);
        }
        
        return budgetsWithProgress;
    }
    
    public List<Budget> getUserBudgets(User user, String monthYear) {
        return budgetRepository.findByUserAndMonthYear(user, monthYear);
    }
}

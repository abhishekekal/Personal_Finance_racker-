package com.Task.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Task.Entity.Expense;
import com.Task.Entity.User;
import com.Task.Repo.ExpenseRepository;
import com.Task.dto.ExpenseRequest;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ExpenseService {
    
    @Autowired
    private ExpenseRepository expenseRepository;
    
    public Expense addExpense(User user, ExpenseRequest request) {
        Expense expense = new Expense();
        expense.setAmount(request.getAmount());
        expense.setCategory(request.getCategory());
        expense.setDescription(request.getDescription());
        expense.setTransactionDate(request.getTransactionDate());
        expense.setUser(user);
        
        return expenseRepository.save(expense);
    }
    
    public List<Expense> getUserExpenses(User user) {
        return expenseRepository.findByUserOrderByTransactionDateDesc(user);
    }
    
    public List<Expense> getUserExpensesBetweenDates(User user, LocalDate startDate, LocalDate endDate) {
        return expenseRepository.findByUserAndTransactionDateBetweenOrderByTransactionDateDesc(user, startDate, endDate);
    }
    
    public void deleteExpense(Long expenseId, User user) {
        Expense expense = expenseRepository.findById(expenseId)
                .orElseThrow(() -> new RuntimeException("Expense not found"));
        
        if (!expense.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized");
        }
        
        expenseRepository.delete(expense);
    }
    
    public Map<String, Object> getCategoryWiseExpenses(User user, LocalDate startDate, LocalDate endDate) {
        List<Expense> expenses = expenseRepository.findByUserAndTransactionDateBetweenOrderByTransactionDateDesc(
            user, startDate, endDate);
        
        Map<String, Double> categoryExpenses = expenses.stream()
            .collect(Collectors.groupingBy(
                Expense::getCategory,
                Collectors.summingDouble(Expense::getAmount)
            ));
        
        double total = categoryExpenses.values().stream().mapToDouble(Double::doubleValue).sum();
        
        Map<String, Object> response = new HashMap<>();
        response.put("categories", categoryExpenses);
        response.put("total", total);
        
        return response;
    }
    
    public List<Expense> getExpensesByCategory(User user, String category) {
        return expenseRepository.findByUserAndCategoryOrderByTransactionDateDesc(user, category);
    }
}

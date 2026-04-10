package com.Task.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import com.Task.Entity.Budget;
import com.Task.Entity.User;
import com.Task.Repo.UserRepository;
import com.Task.dto.BudgetRequest;
import com.Task.service.BudgetService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/budgets")
@CrossOrigin(origins = "*")
public class BudgetController {
    
    @Autowired
    private BudgetService budgetService;
    
    @Autowired
    private UserRepository userRepository;
    
    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
    
    @PostMapping("/set")
    public ResponseEntity<?> setBudget(@Valid @RequestBody BudgetRequest request) {
        Budget budget = budgetService.setBudget(getCurrentUser(), request);
        return ResponseEntity.ok(budget);
    }
    
    @GetMapping
    public ResponseEntity<?> getBudgets(@RequestParam String monthYear) {
        List<Map<String, Object>> budgets = budgetService.getBudgetsWithProgress(getCurrentUser(), monthYear);
        return ResponseEntity.ok(budgets);
    }
}

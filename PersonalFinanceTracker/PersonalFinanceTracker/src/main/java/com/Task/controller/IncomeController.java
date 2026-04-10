package com.Task.controller;


import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import com.Task.Entity.Income;
import com.Task.Entity.User;
import com.Task.Repo.UserRepository;
import com.Task.dto.IncomeRequest;
import com.Task.service.IncomeService;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/incomes")
@CrossOrigin(origins = "*")
public class IncomeController {
    
    @Autowired
    private IncomeService incomeService;
    
    @Autowired
    private UserRepository userRepository;
    
    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
    
    @PostMapping("/add")
    public ResponseEntity<?> addIncome(@Valid @RequestBody IncomeRequest request) {
        Income income = incomeService.addIncome(getCurrentUser(), request);
        return ResponseEntity.ok(income);
    }
    
    @GetMapping("/all")
    public ResponseEntity<?> getAllIncomes() {
        List<Income> incomes = incomeService.getUserIncomes(getCurrentUser());
        return ResponseEntity.ok(incomes);
    }
    
    @GetMapping("/date-range")
    public ResponseEntity<?> getIncomesByDateRange(
            @RequestParam String startDate,
            @RequestParam String endDate) {
        LocalDate start = LocalDate.parse(startDate);
        LocalDate end = LocalDate.parse(endDate);
        List<Income> incomes = incomeService.getUserIncomesBetweenDates(getCurrentUser(), start, end);
        return ResponseEntity.ok(incomes);
    }
    
    @GetMapping("/source/{source}")
    public ResponseEntity<?> getIncomesBySource(@PathVariable String source) {
        List<Income> incomes = incomeService.getIncomesBySource(getCurrentUser(), source);
        return ResponseEntity.ok(incomes);
    }
    
    @GetMapping("/summary")
    public ResponseEntity<?> getIncomeSummary(
            @RequestParam String startDate,
            @RequestParam String endDate) {
        LocalDate start = LocalDate.parse(startDate);
        LocalDate end = LocalDate.parse(endDate);
        Map<String, Object> summary = incomeService.getIncomeSummary(getCurrentUser(), start, end);
        return ResponseEntity.ok(summary);
    }
    
    @DeleteMapping("/{incomeId}")
    public ResponseEntity<?> deleteIncome(@PathVariable Long incomeId) {
        incomeService.deleteIncome(incomeId, getCurrentUser());
        Map<String, String> response = new HashMap<>();
        response.put("message", "Income deleted successfully");
        return ResponseEntity.ok(response);
    }
}

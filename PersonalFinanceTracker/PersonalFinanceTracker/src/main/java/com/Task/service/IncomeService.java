package com.Task.service;


import com.Task.Entity.Income;
import com.Task.Entity.User;
import com.Task.Repo.IncomeRepository;
import com.Task.dto.IncomeRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class IncomeService {
    
    @Autowired
    private IncomeRepository incomeRepository;
    
    public Income addIncome(User user, IncomeRequest request) {
        Income income = new Income();
        income.setAmount(request.getAmount());
        income.setSource(request.getSource());
        income.setDescription(request.getDescription());
        income.setIncomeDate(request.getIncomeDate());
        income.setFrequency(request.getFrequency());
        income.setRecurring(request.getRecurring() != null ? request.getRecurring() : false);
        income.setUser(user);
        
        return incomeRepository.save(income);
    }
    
    public List<Income> getUserIncomes(User user) {
        return incomeRepository.findByUserOrderByIncomeDateDesc(user);
    }
    
    public List<Income> getUserIncomesBetweenDates(User user, LocalDate startDate, LocalDate endDate) {
        return incomeRepository.findByUserAndIncomeDateBetweenOrderByIncomeDateDesc(user, startDate, endDate);
    }
    
    public List<Income> getIncomesBySource(User user, String source) {
        return incomeRepository.findByUserAndSource(user, source);
    }
    
    public void deleteIncome(Long incomeId, User user) {
        Income income = incomeRepository.findById(incomeId)
                .orElseThrow(() -> new RuntimeException("Income not found"));
        
        if (!income.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized");
        }
        
        incomeRepository.delete(income);
    }
    
    public Map<String, Object> getIncomeSummary(User user, LocalDate startDate, LocalDate endDate) {
        List<Income> incomes = incomeRepository.findByUserAndIncomeDateBetweenOrderByIncomeDateDesc(
            user, startDate, endDate);
        
        Map<String, Double> sourceWiseIncome = incomes.stream()
            .collect(Collectors.groupingBy(
                Income::getSource,
                Collectors.summingDouble(Income::getAmount)
            ));
        
        double total = sourceWiseIncome.values().stream().mapToDouble(Double::doubleValue).sum();
        
        Map<String, Object> response = new HashMap<>();
        response.put("sources", sourceWiseIncome);
        response.put("total", total);
        response.put("count", incomes.size());
        
        return response;
    }
}

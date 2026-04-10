package com.Task.dto;


import lombok.Data;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Data
public class BudgetRequest {
    @NotNull
    private String category;
    
    @NotNull
    @Positive
    private Double budgetAmount;
    
    @NotNull
    private String monthYear;
}

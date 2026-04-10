package com.Task.dto;


import lombok.Data;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;

@Data
public class ExpenseRequest {
    @NotNull
    @Positive
    private Double amount;
    
    @NotNull
    private String category;
    
    private String description;
    
    @NotNull
    private LocalDate transactionDate;
}

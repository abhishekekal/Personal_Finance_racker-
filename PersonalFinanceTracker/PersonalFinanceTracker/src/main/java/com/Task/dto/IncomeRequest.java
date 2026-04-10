package com.Task.dto;


import lombok.Data;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;

@Data
public class IncomeRequest {
    @NotNull
    @Positive
    private Double amount;
    
    @NotNull
    private String source;
    
    private String description;
    
    @NotNull
    private LocalDate incomeDate;
    
    private String frequency; // MONTHLY, WEEKLY, ONE_TIME
    
    private Boolean recurring;
}

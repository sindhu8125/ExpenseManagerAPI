package com.example.demo.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ExpenseRequest {
    @NotBlank
    private String title;
    @Positive
    private float amount;
    private LocalDate date;
    private String description;
    @NotNull
    private Long categoryId;
}


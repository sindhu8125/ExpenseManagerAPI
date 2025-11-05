package com.example.demo.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ExpenseResponse {


        private Long id;
        private String title;
        private float amount;
        private LocalDate date;
        private String description;
        private String categoryName;


}

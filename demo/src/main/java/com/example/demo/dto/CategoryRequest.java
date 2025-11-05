package com.example.demo.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CategoryRequest {

    @NotBlank(message = "Category name cannot be empty")
    private String name;

    @NotNull(message = "User ID is required")
    private Long userId;
}

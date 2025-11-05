package com.example.demo.controller;


import com.example.demo.model.Category;
import com.example.demo.service.CategoryService;
import com.example.demo.service.ExpenseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
public class CategoryController {
    private CategoryService categoryService;

    public CategoryController(CategoryService categoryService){
        this.categoryService = categoryService;
    }

    @PostMapping
    public Category addCategory(@RequestParam String name, @RequestParam Long userId){
        return categoryService.addCategory(name, userId);
    }

    @GetMapping
    public List<Category> getCategories(@RequestParam Long userId){
        return categoryService.getCategories(userId);
    }
}

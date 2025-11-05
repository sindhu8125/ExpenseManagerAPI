package com.example.demo.controller;


import com.example.demo.model.Expense;
import com.example.demo.service.ExpenseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {
    private ExpenseService expenseService;


    public ExpenseController(ExpenseService expenseService){
        this.expenseService = expenseService;
    }

    @GetMapping
    public List<Expense> getExpenses(){
        return expenseService.getAllExpense();
    }

    @PostMapping
    public Expense addEx(@RequestBody Expense expense){

        System.out.println("Saving expense: " + expense);
        return expenseService.addExpense(expense);
    }

    @DeleteMapping("/{id}")
    public void deleteEx(@PathVariable Long id){
         expenseService.deleteExpense(id);
    }

    @PutMapping("/{id}")
    public Expense updateEx(@PathVariable  Long id,@RequestBody Expense expense){
        return expenseService.updateExpense(id,expense);
    }
}

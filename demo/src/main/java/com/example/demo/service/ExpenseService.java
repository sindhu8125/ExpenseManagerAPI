package com.example.demo.service;

import com.example.demo.Repositories.ExpenseRepository;
import com.example.demo.Repositories.UserRepository;
import com.example.demo.model.Expense;
import com.example.demo.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {

    @Autowired
    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;

    public ExpenseService(ExpenseRepository expenseRepository,UserRepository userRepository) {
        this.expenseRepository = expenseRepository;
        this.userRepository=userRepository;
    }

    // get all,add,update,delete
    public List<Expense> getAllExpense(){
        return expenseRepository.findAll();
    }

    public Expense addExpense(Expense expense) {
        // Resolve user from DB
        if (expense.getUser() != null && expense.getUser().getId() != null) {
            User user = userRepository.findById(expense.getUser().getId())
                    .orElseThrow(() -> new RuntimeException("User not found"));
            expense.setUser(user);
        } else {
            throw new RuntimeException("Expense must have a valid user id");
        }

        return expenseRepository.save(expense);
    }

    public void deleteExpense(Long id){
         expenseRepository.deleteById(id);
    }

    public Expense updateExpense(Long id,Expense updated){
        Expense existing = expenseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found"));
        existing.setTitle(updated.getTitle());
        existing.setAmount(updated.getAmount());
        existing.setDate(updated.getDate());
        existing.setDescription(updated.getDescription());
        existing.setCategory(updated.getCategory());
        return expenseRepository.save(existing);
    }


}

package com.example.demo.service;

import com.example.demo.Repositories.CategoryRepository;
import com.example.demo.Repositories.UserRepository;
import com.example.demo.exceptionhandling.ResourceNotFoundException;
import com.example.demo.model.Category;
import com.example.demo.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public Category addCategory(String name, Long userId){
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Category c = new Category();
        c.setName(name);
        c.setUser(user);
        return categoryRepository.save(c);
    }

    public List<Category> getCategories(Long userId){
        return categoryRepository.findAll()
                .stream()
                .filter(c -> c.getUser().getId().equals(userId))
                .toList();
    }
}


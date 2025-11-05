package com.example.demo.service;

import com.example.demo.Repositories.UserRepository;
import com.example.demo.model.Expense;
import com.example.demo.model.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private UserRepository userRepository;




    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;

    }

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public User add(User user){

        return userRepository.save(user);
    }



}

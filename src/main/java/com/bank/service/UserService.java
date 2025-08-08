package com.bank.service;

import com.bank.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    private List<User> users = new ArrayList<>();

    public void saveUser(User user) {
        users.add(user); // Mock save
        System.out.println("User Registered: " + user.getName());
    }

    public List<User> getAllUsers() {
        return users;
    }
}
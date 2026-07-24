package com.codegnan.ecommerce.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codegnan.ecommerce.entity.User;
import com.codegnan.ecommerce.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    // Register a new user
    public User register(User user) {
        return repository.save(user);
    }

    // Login
    public User login(String email, String password) {

        User user = repository.findByEmail(email);

        if (user != null && user.getPassword().equals(password)) {
            return user;
        }

        return null;
    }
}
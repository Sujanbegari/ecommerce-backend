package com.codegnan.ecommerce.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.codegnan.ecommerce.dto.LoginRequest;
import com.codegnan.ecommerce.entity.User;
import com.codegnan.ecommerce.service.UserService;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return service.register(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        User user = service.login(request.getEmail(), request.getPassword());

        if (user != null) {
            return "Login Successful";
        }

        return "Invalid Email or Password";
    }
}
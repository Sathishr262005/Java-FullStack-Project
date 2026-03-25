package com.example.mobile_store_backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.mobile_store_backend.model.AdminLogin;
import com.example.mobile_store_backend.repository.AdminLoginRepository;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@CrossOrigin
@RestController
@RequestMapping("/api/login")
public class LoginController {

    @Autowired
    private AdminLoginRepository repo;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    // REGISTER ADMIN (password will be encrypted)
    @PostMapping("/register")
    public AdminLogin register(@RequestBody AdminLogin admin) {

        admin.setPassword(encoder.encode(admin.getPassword()));

        return repo.save(admin);
    }

    // LOGIN ADMIN
    @PostMapping
    public boolean login(@RequestBody AdminLogin admin) {

        AdminLogin dbUser = repo.findByUsername(admin.getUsername());

        if (dbUser != null && encoder.matches(admin.getPassword(), dbUser.getPassword())) {
            return true;
        }

        return false;
    }
}
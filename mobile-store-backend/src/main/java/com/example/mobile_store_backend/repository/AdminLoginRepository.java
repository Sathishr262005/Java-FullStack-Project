package com.example.mobile_store_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.mobile_store_backend.model.AdminLogin;

@Repository
public interface AdminLoginRepository extends JpaRepository<AdminLogin, Integer> {

    AdminLogin findByUsername(String username);

}
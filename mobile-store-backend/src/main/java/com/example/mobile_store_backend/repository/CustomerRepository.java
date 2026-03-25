package com.example.mobile_store_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.mobile_store_backend.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {

}
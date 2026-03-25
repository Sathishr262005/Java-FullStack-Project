package com.example.mobile_store_backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.mobile_store_backend.model.Customer;
import com.example.mobile_store_backend.repository.CustomerRepository;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository repo;

    // Add customer
    public Customer saveCustomer(Customer customer) {
        return repo.save(customer);
    }

    // Get all customers
    public List<Customer> getAllCustomers() {
        return repo.findAll();
    }

    // Get customer by id
    public Customer getCustomerById(int id) {
        return repo.findById(id).orElse(null);
    }

    // Delete customer
    public void deleteCustomer(int id) {
        repo.deleteById(id);
    }
}
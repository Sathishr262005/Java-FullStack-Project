package com.example.mobile_store_backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.mobile_store_backend.model.Sales;
import com.example.mobile_store_backend.service.SalesService;

@CrossOrigin
@RestController
@RequestMapping("/api/sales")
public class SalesController {

    @Autowired
    private SalesService service;

    // Save sale (billing)
    @PostMapping
    public Sales saveSale(@RequestBody Sales sale) {
        return service.saveSale(sale);
    }

    // Get all sales
    @GetMapping
    public List<Sales> getAllSales() {
        return service.getAllSales();
    }
}
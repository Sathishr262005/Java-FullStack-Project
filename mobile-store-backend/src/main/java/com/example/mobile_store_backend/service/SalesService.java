
package com.example.mobile_store_backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.mobile_store_backend.model.Mobile;
import com.example.mobile_store_backend.model.Sales;
import com.example.mobile_store_backend.repository.MobileRepository;
import com.example.mobile_store_backend.repository.SalesRepository;

import java.util.Date;
import java.util.List;

@Service
public class SalesService {

    @Autowired
    private SalesRepository salesRepo;

    @Autowired
    private MobileRepository mobileRepo;

    // Save Sale (Main Logic)
    public Sales saveSale(Sales sale) {

        Mobile mobile = mobileRepo.findById(sale.getMobile().getId()).orElse(null);

        if (mobile != null) {

            // Reduce stock
            mobile.setQuantity(mobile.getQuantity() - sale.getQuantity());
            mobileRepo.save(mobile);

            // Calculate total price
            int total = mobile.getSellingPrice() * sale.getQuantity();
            sale.setTotalPrice(total);

            // Calculate profit
            int profit = (mobile.getSellingPrice() - mobile.getPurchasePrice()) * sale.getQuantity();
            sale.setProfit(profit);

            // Set date
            sale.setSaleDate(new Date());

            return salesRepo.save(sale);
        }

        return null;
    }

    // Get all sales
    public List<Sales> getAllSales() {
        return salesRepo.findAll();
    }
}
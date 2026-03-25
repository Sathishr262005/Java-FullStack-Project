package com.example.mobile_store_backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.mobile_store_backend.model.Mobile;
import com.example.mobile_store_backend.repository.MobileRepository;

@Service
public class MobileService {

    @Autowired
    private MobileRepository repo;

    // Get all mobiles
    public List<Mobile> getAllMobiles() {
        return repo.findAll();
    }

    // Save new mobile
    public Mobile saveMobile(Mobile mobile) {
        return repo.save(mobile);
    }

    // Get mobile by ID
    public Mobile getMobileById(int id) {
        return repo.findById(id).orElse(null);
    }

    // Update mobile
    public Mobile updateMobile(int id, Mobile mobile) {
        mobile.setId(id);
        return repo.save(mobile);
    }

    // Delete mobile
    public void deleteMobile(int id) {
        repo.deleteById(id);
    }
}
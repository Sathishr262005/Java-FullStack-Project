package com.example.mobile_store_backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.mobile_store_backend.model.Mobile;
import com.example.mobile_store_backend.service.MobileService;

@CrossOrigin
@RestController
@RequestMapping("/api/mobiles")
public class MobileController {

    @Autowired
    private MobileService service;

    // Get all mobiles
    @GetMapping
    public List<Mobile> getAllMobiles() {
        return service.getAllMobiles();
    }

    // Add mobile
    @PostMapping
    public Mobile addMobile(@RequestBody Mobile mobile) {
        return service.saveMobile(mobile);
    }

    // Get mobile by id
    @GetMapping("/{id}")
    public Mobile getMobile(@PathVariable int id) {
        return service.getMobileById(id);
    }

    // Update mobile
    @PutMapping("/{id}")
    public Mobile updateMobile(@PathVariable int id, @RequestBody Mobile mobile) {
        mobile.setId(id);
        return service.saveMobile(mobile);
    }

    // Delete mobile
    @DeleteMapping("/{id}")
    public void deleteMobile(@PathVariable int id) {
        service.deleteMobile(id);
    }
}
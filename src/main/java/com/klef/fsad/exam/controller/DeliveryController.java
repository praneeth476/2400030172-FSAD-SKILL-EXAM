package com.klef.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.model.Delivery;
import com.klef.fsad.exam.service.DeliveryService;

@RestController
@RequestMapping("/delivery")
public class DeliveryController {

    @Autowired
    private DeliveryService service;

    // POST Request to Add
    @PostMapping("/add")
    public String add(@RequestBody Delivery delivery) {
        return service.addDelivery(delivery);
    }

    // DELETE Request to Remove
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable("id") int id) {
        return service.deleteDelivery(id);
    }
}
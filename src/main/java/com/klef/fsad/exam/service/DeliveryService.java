package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Delivery;
import com.klef.fsad.exam.repository.DeliveryRepository;

@Service
public class DeliveryService {

    @Autowired
    private DeliveryRepository repository;

    // Operation 1: Add Delivery
    public String addDelivery(Delivery delivery) {
        repository.save(delivery);
        return "Delivery Record Added Successfully!";
    }

    // Operation 2: Delete Delivery
    public String deleteDelivery(int id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return "Delivery Record Deleted Successfully!";
        } else {
            return "Delivery ID Not Found!";
        }
    }
}
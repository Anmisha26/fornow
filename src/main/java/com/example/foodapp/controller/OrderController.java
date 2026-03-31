package com.example.foodapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.foodapp.model.Order;
import com.example.foodapp.service.OrderService;

@RestController
@RequestMapping("/orders")
@CrossOrigin
public class OrderController {

    @Autowired
    private OrderService service;

    @PostMapping("/{userId}")
    public Order place(@PathVariable Long userId) {
        return service.placeOrder(userId);
    }

    @PostMapping("/cancel/{id}")
    public String cancel(@PathVariable Long id) {
        return service.cancel(id);
    }
}
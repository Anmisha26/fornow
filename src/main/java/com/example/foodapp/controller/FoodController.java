package com.example.foodapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.foodapp.model.Food;
import com.example.foodapp.service.FoodService;

@RestController
@RequestMapping("/foods")
@CrossOrigin
public class FoodController {

    @Autowired
    private FoodService service;

    @GetMapping
    public List<Food> getAll() {
        return service.getAll();
    }

    @PostMapping
    public Food add(@RequestBody Food f) {
        return service.add(f);
    }
}
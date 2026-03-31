package com.example.foodapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.foodapp.model.Food;
import com.example.foodapp.repository.FoodRepository;

@Service
public class FoodService {

    @Autowired
    private FoodRepository repo;

    public List<Food> getAll() {
        return repo.findAll();
    }

    public Food add(Food f) {
        return repo.save(f);
    }
}
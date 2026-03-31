package com.example.foodapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.foodapp.model.Food;

public interface FoodRepository extends JpaRepository<Food, Long> {}
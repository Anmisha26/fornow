package com.example.foodapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.foodapp.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {}
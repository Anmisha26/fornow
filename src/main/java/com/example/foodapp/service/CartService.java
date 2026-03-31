package com.example.foodapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.foodapp.model.Cart;
import com.example.foodapp.repository.CartRepository;

@Service
public class CartService {

    @Autowired
    private CartRepository repo;

    public Cart add(Cart c) {
        return repo.save(c);
    }

    public List<Cart> getCart(Long userId) {
        return repo.findByUserId(userId);
    }
}
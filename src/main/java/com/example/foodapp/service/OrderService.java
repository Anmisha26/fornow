package com.example.foodapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.foodapp.model.Cart;
import com.example.foodapp.model.Food;
import com.example.foodapp.model.Order;
import com.example.foodapp.repository.CartRepository;
import com.example.foodapp.repository.FoodRepository;
import com.example.foodapp.repository.OrderRepository;

@Service
public class OrderService {

    @Autowired private OrderRepository orderRepo;
    @Autowired private CartRepository cartRepo;
    @Autowired private FoodRepository foodRepo;
    @Autowired private EmailService emailService;

    public Order placeOrder(Long userId) {

        List<Cart> cartItems = cartRepo.findByUserId(userId);
        double total = 0;

        for (Cart c : cartItems) {
            Food f = foodRepo.findById(c.getFoodId()).get();

            f.setQuantity(f.getQuantity() - c.getQuantity());
            foodRepo.save(f);

            total += f.getPrice() * c.getQuantity();
        }

        Order order = new Order();
        order.setUserId(userId);
        order.setTotal(total);
        order.setStatus("CONFIRMED");

        orderRepo.save(order);

        emailService.send("your-email@gmail.com", "Order Confirmed");

        return order;
    }

    public String cancel(Long id) {
        Order o = orderRepo.findById(id).get();
        o.setStatus("CANCELLED");
        orderRepo.save(o);

        emailService.send("your-email@gmail.com", "Order Cancelled");

        return "Cancelled";
    }
}
package com.example.zomato.service;

import com.example.zomato.entity.Order;
import com.example.zomato.repository.OrderRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) { this.orderRepository = orderRepository; }

    public Order placeOrder(Order order) {
        order.setOrderedAt(LocalDateTime.now());
        order.setStatus("PLACED");
        double total = order.getItems().stream().mapToDouble(i -> i.getPrice() * i.getQuantity()).sum();
        order.setTotal(total);
        return orderRepository.save(order);
    }
}

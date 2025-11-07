package com.example.zomato.controller;

import com.example.zomato.entity.Order;
import com.example.zomato.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) { this.orderService = orderService; }

    @PostMapping
    public ResponseEntity<Order> place(@RequestBody Order order) { return ResponseEntity.ok(orderService.placeOrder(order)); }
}

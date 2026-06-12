package com.hexaware.orderservice.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hexaware.orderservice.dto.OrderRequest;
import com.hexaware.orderservice.entity.OrderEntity;
import com.hexaware.orderservice.repository.OrderSummaryView;
import com.hexaware.orderservice.service.OrderService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://localhost:4200")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @GetMapping
    public List<OrderEntity> getAllOrders() {
        return service.getAllOrders();
    }

    @PostMapping
    public OrderEntity createOrder(@Valid @RequestBody OrderRequest request) {
        return service.createOrder(request);
    }

    @GetMapping("/summary")
    public List<OrderSummaryView> getOrderSummary() {
        return service.getOrderSummaries();
    }

    @GetMapping("/health")
    public String health() {
        return "order-service is running";
    }
}
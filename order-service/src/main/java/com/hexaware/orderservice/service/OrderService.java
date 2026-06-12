package com.hexaware.orderservice.service;

import com.hexaware.orderservice.dto.OrderRequest;
import com.hexaware.orderservice.entity.OrderEntity;
import com.hexaware.orderservice.repository.OrderRepository;
import com.hexaware.orderservice.repository.OrderSummaryView;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public List<OrderEntity> getAllOrders() {
        return repository.findAll();
    }

    public OrderEntity createOrder(OrderRequest request) {
        OrderEntity order = new OrderEntity();
        order.setCustomerId(request.customerId());
        order.setProductName(request.productName());
        order.setQuantity(request.quantity());
        order.setPrice(request.price());
        order.setOrderDate(LocalDateTime.now());
        return repository.save(order);
    }

    public List<OrderSummaryView> getOrderSummaries() {
        return repository.findOrderSummaries();
    }
}
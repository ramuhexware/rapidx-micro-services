package com.hexaware.customerservice.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hexaware.customerservice.dto.CustomerRequest;
import com.hexaware.customerservice.entity.Customer;
import com.hexaware.customerservice.repository.ActiveCustomerView;
import com.hexaware.customerservice.service.CustomerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin(origins = "http://localhost:4200")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @GetMapping
    public List<Customer> getAllCustomers() {
        return service.getAllCustomers();
    }

    @PostMapping
    public Customer createCustomer(@Valid @RequestBody CustomerRequest request) {
        return service.createCustomer(request);
    }

    @GetMapping("/active")
    public List<ActiveCustomerView> getActiveCustomers() {
        return service.getActiveCustomers();
    }

    @GetMapping("/health")
    public String health() {
        return "customer-service is running";
    }
}

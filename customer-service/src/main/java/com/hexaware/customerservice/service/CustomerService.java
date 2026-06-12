package com.hexaware.customerservice.service;

import com.hexaware.customerservice.dto.CustomerRequest;
import com.hexaware.customerservice.entity.Customer;
import com.hexaware.customerservice.repository.ActiveCustomerView;
import com.hexaware.customerservice.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }

    public Customer createCustomer(CustomerRequest request) {
        Customer customer = new Customer();
        customer.setFullName(request.fullName());
        customer.setEmail(request.email());
        customer.setStatus(request.status());
        customer.setCreatedAt(LocalDateTime.now());
        return repository.save(customer);
    }

    public List<ActiveCustomerView> getActiveCustomers() {
        return repository.findActiveCustomers();
    }
}

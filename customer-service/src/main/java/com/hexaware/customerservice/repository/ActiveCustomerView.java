package com.hexaware.customerservice.repository;

public interface ActiveCustomerView {
    Long getCustomerId();
    String getFullName();
    String getEmail();
    String getStatus();
}
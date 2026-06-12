package com.hexaware.orderservice.repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface OrderSummaryView {
    Long getOrderId();
    Long getCustomerId();
    String getProductName();
    Integer getQuantity();
    BigDecimal getPrice();
    BigDecimal getTotalAmount();
    LocalDateTime getOrderDate();
}

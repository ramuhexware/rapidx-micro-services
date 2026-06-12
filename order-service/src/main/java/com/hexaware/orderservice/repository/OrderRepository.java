package com.hexaware.orderservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.hexaware.orderservice.entity.OrderEntity;

@Repository
public interface OrderRepository extends JpaRepository<OrderEntity, Long> {

    @Query(value = """
        select
            order_id as orderId,
            customer_id as customerId,
            product_name as productName,
            quantity as quantity,
            price as price,
            total_amount as totalAmount,
            order_date as orderDate
        from vw_order_summary
        """, nativeQuery = true)
    List<OrderSummaryView> findOrderSummaries();
}

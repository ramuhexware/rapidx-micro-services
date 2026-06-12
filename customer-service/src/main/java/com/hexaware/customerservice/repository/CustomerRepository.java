package com.hexaware.customerservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.hexaware.customerservice.entity.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    @Query(value = """
        select
            customer_id as customerId,
            full_name as fullName,
            email as email,
            status as status
        from vw_active_customers
        """, nativeQuery = true)
    List<ActiveCustomerView> findActiveCustomers();
}
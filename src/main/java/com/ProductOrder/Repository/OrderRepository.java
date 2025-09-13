package com.ProductOrder.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ProductOrder.Model_Entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}


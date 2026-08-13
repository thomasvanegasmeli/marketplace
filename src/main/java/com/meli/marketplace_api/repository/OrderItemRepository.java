package com.meli.marketplace_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.meli.marketplace_api.model.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}

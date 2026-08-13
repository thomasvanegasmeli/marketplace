package com.meli.marketplace_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.meli.marketplace_api.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}

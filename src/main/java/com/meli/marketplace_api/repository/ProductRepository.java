package com.meli.marketplace_api.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.meli.marketplace_api.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCaseAndIdNot(String name, Long id);
}
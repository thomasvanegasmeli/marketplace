package com.meli.marketplace_api.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.meli.marketplace_api.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    Optional<Customer> findByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id);
}
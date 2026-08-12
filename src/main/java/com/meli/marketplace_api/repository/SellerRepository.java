package com.meli.marketplace_api.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.meli.marketplace_api.model.Seller;

public interface SellerRepository extends JpaRepository<Seller, Long> {

    Optional<Seller> findByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id);
}
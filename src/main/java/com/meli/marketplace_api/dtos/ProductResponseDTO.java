package com.meli.marketplace_api.dtos;

import java.math.BigDecimal;

public record ProductResponseDTO(
        Long id,
        String name,
        BigDecimal price,
        int stock,
        Long sellerId,
        String sellerName,
        Long categoryId,
        String categoryName) {
}
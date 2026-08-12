package com.meli.marketplace_api.dtos;

import java.util.List;

public record SellerResponseDTO(
        Long id,
        String name,
        String email,
        String phoneNumber,
        List<Long> productIds) {
}
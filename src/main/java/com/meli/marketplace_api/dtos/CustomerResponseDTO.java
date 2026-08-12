package com.meli.marketplace_api.dtos;

import java.util.List;

public record CustomerResponseDTO(
        Long id,
        String name,
        String email,
        String phoneNumber,
        List<String> shippingAddresses) {
}
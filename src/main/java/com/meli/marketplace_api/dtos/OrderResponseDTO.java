package com.meli.marketplace_api.dtos;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record OrderResponseDTO(
        Long id,
        Long customerId,
        String customerName,
        String shippingAddress,
        LocalDateTime createdAt,
        List<OrderItemResponseDTO> items,
        BigDecimal total) {
}

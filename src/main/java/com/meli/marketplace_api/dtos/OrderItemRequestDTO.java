package com.meli.marketplace_api.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record OrderItemRequestDTO(
        @NotNull(message = "El productId es obligatorio") Long productId,
        @Min(value = 1, message = "La cantidad debe ser mayor a cero") int quantity) {
}

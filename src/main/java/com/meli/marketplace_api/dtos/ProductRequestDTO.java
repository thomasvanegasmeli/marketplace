package com.meli.marketplace_api.dtos;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProductRequestDTO(
        @NotBlank(message = "El nombre del producto es obligatorio") String name,
        @NotNull(message = "El precio del producto es obligatorio")
        @DecimalMin(value = "0.01", message = "El precio debe ser mayor a 0") BigDecimal price,
        @Min(value = 0, message = "El stock no puede ser negativo") int stock,
        @NotNull(message = "El sellerId es obligatorio") Long sellerId,
        @NotNull(message = "El categoryId es obligatorio") Long categoryId) {
}
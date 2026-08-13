package com.meli.marketplace_api.dtos;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record OrderRequestDTO(
        @NotNull(message = "El customerId es obligatorio") Long customerId,
        @NotBlank(message = "La direccion de envio es obligatoria") String shippingAddress,
        @NotEmpty(message = "La orden debe incluir al menos un item")
        List<@Valid OrderItemRequestDTO> items) {
}

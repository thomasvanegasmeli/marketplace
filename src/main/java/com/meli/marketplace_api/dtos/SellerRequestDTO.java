package com.meli.marketplace_api.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record SellerRequestDTO(
        @NotBlank(message = "El nombre del vendedor es obligatorio") String name,
        @NotBlank(message = "El email del vendedor es obligatorio")
        @Email(message = "El email del vendedor no es valido") String email,
        @NotBlank(message = "El telefono del vendedor es obligatorio") String phoneNumber) {
}
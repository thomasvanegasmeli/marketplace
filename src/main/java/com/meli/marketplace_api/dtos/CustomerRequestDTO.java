package com.meli.marketplace_api.dtos;

import java.util.List;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

public record CustomerRequestDTO(
        @NotBlank(message = "El nombre del cliente es obligatorio") String name,
        @NotBlank(message = "El email del cliente es obligatorio")
        @Email(message = "El email del cliente no es valido") String email,
        @NotBlank(message = "El telefono del cliente es obligatorio") String phoneNumber,
        @NotEmpty(message = "Debe incluir al menos una direccion de envio") List<String> shippingAddresses) {
}
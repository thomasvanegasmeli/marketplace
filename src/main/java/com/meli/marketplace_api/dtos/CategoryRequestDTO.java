package com.meli.marketplace_api.dtos;

import jakarta.validation.constraints.NotBlank;

public record CategoryRequestDTO(
        @NotBlank(message = "El nombre de la categoria es obligatorio") String name,
        String description) {
}
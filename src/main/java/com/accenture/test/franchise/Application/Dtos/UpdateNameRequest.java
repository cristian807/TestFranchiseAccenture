package com.accenture.test.franchise.Application.Dtos;

import jakarta.validation.constraints.NotBlank;

public record UpdateNameRequest(
        @NotBlank(message = "El nombre es obligatorio")
        String name
) {
}

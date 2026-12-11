package com.accenture.test.franchise.Application.Dtos;

import jakarta.validation.constraints.NotBlank;

public record CreateFranchiseRequest(
        @NotBlank(message = "El nombre de la franquicia es obligatorio") 
        String name
) {
}

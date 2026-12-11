package com.accenture.test.franchise.Application.Dtos;

import jakarta.validation.constraints.NotBlank;

public record CreateBranchRequest(
        @NotBlank(message = "El nombre de la sucursal es obligatorio") 
        String name
) {
}

package com.accenture.test.franchise.Application.Dtos;

import com.accenture.test.franchise.Domain.Entities.Franchise;

public record FranchiseResponse(
        Long id,
        String name
) {

    public static FranchiseResponse from(Franchise franchise) {
        return new FranchiseResponse(
            franchise.id(), 
            franchise.name()
        );
    }
}

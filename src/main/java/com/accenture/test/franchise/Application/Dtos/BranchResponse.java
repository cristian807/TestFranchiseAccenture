package com.accenture.test.franchise.Application.Dtos;

import com.accenture.test.franchise.Domain.Entities.Branch;

public record BranchResponse(Long id, Long franchiseId, String name) {

    public static BranchResponse from(Branch branch) {
        return new BranchResponse(
            branch.id(), 
            branch.franchiseId(), 
            branch.name()
        );
    }
}

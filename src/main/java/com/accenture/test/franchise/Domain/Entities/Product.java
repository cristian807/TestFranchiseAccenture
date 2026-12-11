package com.accenture.test.franchise.Domain.Entities;

public record Product(
    Long id, 
    Long branchId, 
    String name, 
    Integer stock
) {
}

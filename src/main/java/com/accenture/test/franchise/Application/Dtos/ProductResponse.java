package com.accenture.test.franchise.Application.Dtos;

import com.accenture.test.franchise.Domain.Entities.Product;

public record ProductResponse(Long id, Long branchId, String name, Integer stock) {

    public static ProductResponse from(Product product) {
        return new ProductResponse(
            product.id(), 
            product.branchId(), 
            product.name(), 
            product.stock()
        );
    }
}

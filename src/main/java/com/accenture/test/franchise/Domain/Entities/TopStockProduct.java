package com.accenture.test.franchise.Domain.Entities;

public record TopStockProduct(
    Long branchId, 
    String branchName, 
    Long productId, 
    String productName, 
    Integer stock
) {
}

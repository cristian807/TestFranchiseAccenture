package com.accenture.test.franchise.Application.Dtos;

import com.accenture.test.franchise.Domain.Entities.TopStockProduct;
import java.util.List;

public record TopStockProductResponse(
        Long branchId,
        String branchName,
        List<ProductSummary> products
) {

    public record ProductSummary(
            Long productId,
            String productName,
            Integer stock
    ) {
    }

    public static TopStockProductResponse from(TopStockProduct topStockProduct) {
        return new TopStockProductResponse(
                topStockProduct.branchId(),
                topStockProduct.branchName(),
                List.of(new ProductSummary(
                        topStockProduct.productId(),
                        topStockProduct.productName(),
                        topStockProduct.stock())));
    }
}

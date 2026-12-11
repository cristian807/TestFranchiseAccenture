package com.accenture.test.franchise.Presentation.Controllers;

import com.accenture.test.franchise.Application.Dtos.CreateProductRequest;
import com.accenture.test.franchise.Application.Dtos.ProductResponse;
import com.accenture.test.franchise.Application.Dtos.UpdateNameRequest;
import com.accenture.test.franchise.Application.Dtos.UpdateStockRequest;
import com.accenture.test.franchise.Application.Services.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/pruducts")
public class ProductController {

    private final ProductService productService;

    @PostMapping("/franchises/{franchiseId}/branches/{branchId}")
    public Mono<ResponseEntity<ProductResponse>> addProduct(
            @PathVariable Long franchiseId,
            @PathVariable Long branchId,
            @Valid @RequestBody CreateProductRequest request
    ) {
        return productService.addProduct(
                branchId,
                request.name(),
                request.stock())
                .map(ProductResponse::from)
                .map(response -> ResponseEntity.status(HttpStatus.CREATED).body(response));
    }

    @DeleteMapping("/franchises/{franchiseId}/branches/{branchId}/product/{productId}")
    public Mono<ResponseEntity<Void>> deleteProduct(
            @PathVariable Long franchiseId,
            @PathVariable Long branchId,
            @PathVariable Long productId
    ) {
        return productService.deleteProduct(branchId, productId)
                .thenReturn(ResponseEntity.noContent().<Void>build());
    }

    @PatchMapping("/{productId}/stock")
    public Mono<ResponseEntity<ProductResponse>> updateStock(
            @PathVariable Long productId,
            @Valid @RequestBody UpdateStockRequest request
    ) {
        return productService.updateStock(productId, request.stock())
                .map(ProductResponse::from)
                .map(ResponseEntity::ok);
    }

    @PatchMapping("/{productId}/name")
    public Mono<ResponseEntity<ProductResponse>> updateProductName(
            @PathVariable Long productId,
            @Valid @RequestBody UpdateNameRequest request
    ) {
        return productService.updateProductName(productId, request.name())
                .map(ProductResponse::from)
                .map(ResponseEntity::ok);
    }
}

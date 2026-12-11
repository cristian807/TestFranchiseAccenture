package com.accenture.test.franchise.Presentation.Controllers;

import com.accenture.test.franchise.Application.Dtos.CreateFranchiseRequest;
import com.accenture.test.franchise.Application.Dtos.FranchiseResponse;
import com.accenture.test.franchise.Application.Dtos.TopStockProductResponse;
import com.accenture.test.franchise.Application.Dtos.UpdateNameRequest;
import com.accenture.test.franchise.Application.Services.FranchiseService;
import com.accenture.test.franchise.Application.Services.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/franchises")
@RequiredArgsConstructor
public class FranchiseController {

    private final FranchiseService franchiseService;
    private final ProductService productService;

    @PostMapping
    public Mono<ResponseEntity<FranchiseResponse>> createFranchise(
            @Valid @RequestBody CreateFranchiseRequest request
    ) {
        return franchiseService.createFranchise(request.name())
                .map(FranchiseResponse::from)
                .map(response -> ResponseEntity.status(HttpStatus.CREATED).body(response));
    }

    @PatchMapping("/{franchiseId}")
    public Mono<ResponseEntity<FranchiseResponse>> updateFranchiseName(
            @PathVariable Long franchiseId,
            @Valid @RequestBody UpdateNameRequest request
    ) {
        return franchiseService.updateFranchiseName(franchiseId, request.name())
                .map(FranchiseResponse::from)
                .map(ResponseEntity::ok);
    }

    @GetMapping("/{franchiseId}/top-stock-products")
    public Flux<TopStockProductResponse> getTopStockProducts(
            @PathVariable Long franchiseId
    ) {
        return productService.getTopStockProductsByFranchise(franchiseId)
                .map(TopStockProductResponse::from);
    }
}

package com.accenture.test.franchise.Application.Services;

import com.accenture.test.franchise.Domain.Entities.Product;
import com.accenture.test.franchise.Domain.Entities.TopStockProduct;
import com.accenture.test.franchise.Domain.Exceptions.BusinessRuleViolationException;
import com.accenture.test.franchise.Domain.Exceptions.ResourceNotFoundException;
import com.accenture.test.franchise.Domain.Repositories.BranchRepository;
import com.accenture.test.franchise.Domain.Repositories.FranchiseRepository;
import com.accenture.test.franchise.Domain.Repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final BranchRepository branchRepository;
    private final FranchiseRepository franchiseRepository;

    public Mono<Product> addProduct(Long branchId, String name, Integer stock) {
        return branchRepository.existsById(branchId)
                .flatMap(exists -> exists
                        ? productRepository.save(new Product(null, branchId, name, stock))
                        : Mono.error(new ResourceNotFoundException("Sucursal no encontrada con id: " + branchId)));
    }

    public Mono<Void> deleteProduct(Long branchId, Long productId) {
        return findProductInBranch(branchId, productId)
                .flatMap(product -> productRepository.deleteById(product.id()));
    }

    public Mono<Product> updateStock(Long productId, Integer stock) {
        return productRepository.findById(productId)
                .switchIfEmpty(Mono.error(
                        new ResourceNotFoundException("Producto no encontrado con id: " + productId)
                ))
                .flatMap(product -> productRepository.save(
                        new Product(product.id(), product.branchId(), product.name(), stock)
                ));
    }

    public Mono<Product> updateProductName(Long productId, String name) {
        return productRepository.findById(productId)
                .switchIfEmpty(Mono.error(
                        new ResourceNotFoundException("Producto no encontrado con id: " + productId)
                ))
                .flatMap(product -> productRepository.save(
                        new Product(product.id(), product.branchId(), name, product.stock())
                ));
    }

    public Flux<TopStockProduct> getTopStockProductsByFranchise(Long franchiseId) {
        return franchiseRepository.existsById(franchiseId)
                .flatMapMany(exists -> exists
                        ? productRepository.findTopStockProductsByFranchiseId(franchiseId)
                        : Flux.error(
                                new ResourceNotFoundException("Franquicia no encontrada con id: " + franchiseId)
                        )
                );
    }

    private Mono<Product> findProductInBranch(Long branchId, Long productId) {
        return productRepository.findById(productId)
                .switchIfEmpty(Mono.error(
                        new ResourceNotFoundException("Producto no encontrado con id: " + productId)
                ))
                .flatMap(product -> product.branchId().equals(branchId)
                        ? Mono.just(product)
                        : Mono.error(new BusinessRuleViolationException(
                                "El producto " + productId + " no pertenece a la sucursal " + branchId)));
    }
}

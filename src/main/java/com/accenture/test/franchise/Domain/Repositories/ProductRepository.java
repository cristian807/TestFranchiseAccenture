package com.accenture.test.franchise.Domain.Repositories;

import com.accenture.test.franchise.Domain.Entities.Product;
import com.accenture.test.franchise.Domain.Entities.TopStockProduct;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductRepository {

    Mono<Product> save(Product product);

    Mono<Product> findById(Long id);

    Mono<Void> deleteById(Long id);

    Mono<Boolean> existsById(Long id);

    Flux<TopStockProduct> findTopStockProductsByFranchiseId(Long franchiseId);
}

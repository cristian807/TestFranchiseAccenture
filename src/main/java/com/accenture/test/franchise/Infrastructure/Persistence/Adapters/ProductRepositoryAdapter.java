package com.accenture.test.franchise.Infrastructure.Persistence.Adapters;

import com.accenture.test.franchise.Domain.Entities.Product;
import com.accenture.test.franchise.Domain.Entities.TopStockProduct;
import com.accenture.test.franchise.Domain.Repositories.ProductRepository;
import com.accenture.test.franchise.Infrastructure.Persistence.Entity.ProductEntity;
import com.accenture.test.franchise.Infrastructure.Persistence.Repositories.ProductR2dbcRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
@RequiredArgsConstructor
public class ProductRepositoryAdapter implements ProductRepository {

    private static final String PRODUCTS_WITH_MAX_STOCK = """
            SELECT DISTINCT ON (p.branch_id)
                   p.product_id AS product_id,
                   p.branch_id AS branch_id,
                   p.name AS product_name,
                   p.stock AS stock,
                   b.name AS branch_name
            FROM products p
            JOIN branches b ON b.branch_id = p.branch_id
            WHERE b.franchise_id = :franchiseId
            ORDER BY p.branch_id, p.stock DESC, p.product_id ASC
            """;

    private final ProductR2dbcRepository productR2dbcRepository;
    private final DatabaseClient databaseClient;

    @Override
    public Mono<Product> save(Product product) {
        return productR2dbcRepository.save(toEntity(product))
                .map(this::toDomain);
    }

    @Override
    public Mono<Product> findById(Long id) {
        return productR2dbcRepository.findById(id)
                .map(this::toDomain);
    }

    @Override
    public Mono<Void> deleteById(Long id) {
        return productR2dbcRepository.deleteById(id);
    }

    @Override
    public Mono<Boolean> existsById(Long id) {
        return productR2dbcRepository.existsById(id);
    }

    @Override
    public Flux<TopStockProduct> findTopStockProductsByFranchiseId(Long franchiseId) {
        return databaseClient.sql(PRODUCTS_WITH_MAX_STOCK)
                .bind("franchiseId", franchiseId)
                .map((row, metadata) -> new TopStockProduct(
                        row.get("branch_id", Long.class),
                        row.get("branch_name", String.class),
                        row.get("product_id", Long.class),
                        row.get("product_name", String.class),
                        row.get("stock", Integer.class)))
                .all();
    }

    private ProductEntity toEntity(Product product) {
        return new ProductEntity(
                product.id(),
                product.branchId(),
                product.name(),
                product.stock()
        );
    }

    private Product toDomain(ProductEntity entity) {
        return new Product(
                entity.getId(),
                entity.getBranchId(),
                entity.getName(),
                entity.getStock()
        );
    }
}

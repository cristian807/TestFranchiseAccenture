package com.accenture.test.franchise.Infrastructure.Persistence.Repositories;

import com.accenture.test.franchise.Infrastructure.Persistence.Entity.ProductEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface ProductR2dbcRepository extends ReactiveCrudRepository<ProductEntity, Long> {


    Flux<ProductEntity> findByBranchId(Long branchId);
}

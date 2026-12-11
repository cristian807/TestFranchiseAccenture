package com.accenture.test.franchise.Infrastructure.Persistence.Repositories;

import com.accenture.test.franchise.Infrastructure.Persistence.Entity.BranchEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface BranchR2dbcRepository extends ReactiveCrudRepository<BranchEntity, Long> {

    Flux<BranchEntity> findByFranchiseId(Long franchiseId);
}

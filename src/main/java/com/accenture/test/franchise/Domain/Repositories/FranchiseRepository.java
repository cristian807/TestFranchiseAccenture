package com.accenture.test.franchise.Domain.Repositories;

import com.accenture.test.franchise.Domain.Entities.Franchise;
import reactor.core.publisher.Mono;

public interface FranchiseRepository {

    Mono<Franchise> save(Franchise franchise);

    Mono<Franchise> findById(Long id);

    Mono<Boolean> existsById(Long id);
}

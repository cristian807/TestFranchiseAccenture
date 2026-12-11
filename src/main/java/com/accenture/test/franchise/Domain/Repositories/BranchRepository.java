package com.accenture.test.franchise.Domain.Repositories;

import com.accenture.test.franchise.Domain.Entities.Branch;
import reactor.core.publisher.Mono;

public interface BranchRepository {

    Mono<Branch> save(Branch branch);

    Mono<Branch> findById(Long id);

    Mono<Boolean> existsById(Long id);
}

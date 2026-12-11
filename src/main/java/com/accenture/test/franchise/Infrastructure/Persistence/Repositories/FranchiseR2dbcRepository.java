package com.accenture.test.franchise.Infrastructure.Persistence.Repositories;

import com.accenture.test.franchise.Infrastructure.Persistence.Entity.FranchiseEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface FranchiseR2dbcRepository extends ReactiveCrudRepository<FranchiseEntity, Long> {
}

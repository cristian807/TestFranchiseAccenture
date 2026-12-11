package com.accenture.test.franchise.Infrastructure.Persistence.Adapters;

import com.accenture.test.franchise.Domain.Entities.Branch;
import com.accenture.test.franchise.Domain.Repositories.BranchRepository;
import com.accenture.test.franchise.Infrastructure.Persistence.Entity.BranchEntity;
import com.accenture.test.franchise.Infrastructure.Persistence.Repositories.BranchR2dbcRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
@RequiredArgsConstructor
public class BranchRepositoryAdapter implements BranchRepository {

    private final BranchR2dbcRepository branchR2dbcRepository;

    @Override
    public Mono<Branch> save(Branch branch) {
        return branchR2dbcRepository.save(toEntity(branch))
            .map(this::toDomain);
    }

    @Override
    public Mono<Branch> findById(Long id) {
        return branchR2dbcRepository.findById(id)
            .map(this::toDomain);
    }

    @Override
    public Mono<Boolean> existsById(Long id) {

        return branchR2dbcRepository.existsById(id);
    }

    private BranchEntity toEntity(Branch branch) {
        return new BranchEntity(
                branch.id(),
                branch.franchiseId(),
                branch.name()
        );
    }

    private Branch toDomain(BranchEntity entity) {
        return new Branch(
                entity.getId(), 
                entity.getFranchiseId(),
                entity.getName()
        );
    }
}

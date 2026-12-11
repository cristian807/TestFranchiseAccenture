package com.accenture.test.franchise.Infrastructure.Persistence.Adapters;

import com.accenture.test.franchise.Domain.Entities.Franchise;
import com.accenture.test.franchise.Domain.Repositories.FranchiseRepository;
import com.accenture.test.franchise.Infrastructure.Persistence.Entity.FranchiseEntity;
import com.accenture.test.franchise.Infrastructure.Persistence.Repositories.FranchiseR2dbcRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
@RequiredArgsConstructor
public class FranchiseRepositoryAdapter implements FranchiseRepository {

    private final FranchiseR2dbcRepository franchiseR2dbcRepository;

    @Override
    public Mono<Franchise> save(Franchise franchise) {
        return franchiseR2dbcRepository.save(toEntity(franchise))
            .map(this::toDomain);
    }

    @Override
    public Mono<Franchise> findById(Long id) {
        return franchiseR2dbcRepository.findById(id)
            .map(this::toDomain);
    }

    @Override
    public Mono<Boolean> existsById(Long id) {

        return franchiseR2dbcRepository.existsById(id);
    }

    private FranchiseEntity toEntity(Franchise franchise) {
        return new FranchiseEntity(
                franchise.id(),
                franchise.name()
        );
    }

    private Franchise toDomain(FranchiseEntity entity) {
        return new Franchise(
                entity.getId(),
                entity.getName()
        );
    }
}

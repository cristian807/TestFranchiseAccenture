package com.accenture.test.franchise.Application.Services;

import com.accenture.test.franchise.Domain.Entities.Franchise;
import com.accenture.test.franchise.Domain.Exceptions.ResourceNotFoundException;
import com.accenture.test.franchise.Domain.Repositories.FranchiseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class FranchiseService {

    private final FranchiseRepository franchiseRepository;

    public Mono<Franchise> createFranchise(String name) {
        return franchiseRepository.save(new Franchise(null, name));
    }

    public Mono<Franchise> updateFranchiseName(Long franchiseId, String name) {
        return franchiseRepository.findById(franchiseId)
                .switchIfEmpty(
                        Mono.error(new ResourceNotFoundException("Franquicia no encontrada con id: " + franchiseId))
                )
                .flatMap(franchise -> franchiseRepository.save(new Franchise(franchise.id(), name)));
    }
}

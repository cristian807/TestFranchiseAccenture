package com.accenture.test.franchise.Application.Services;

import com.accenture.test.franchise.Domain.Entities.Branch;
import com.accenture.test.franchise.Domain.Exceptions.BusinessException;
import com.accenture.test.franchise.Domain.Exceptions.ResourceNotFoundException;
import com.accenture.test.franchise.Domain.Repositories.BranchRepository;
import com.accenture.test.franchise.Domain.Repositories.FranchiseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class BranchService {

    private final BranchRepository branchRepository;
    private final FranchiseRepository franchiseRepository;

    public Mono<Branch> addBranch(Long franchiseId, String name) {
        return franchiseRepository.existsById(franchiseId)
                .flatMap(exists -> exists
                        ? branchRepository.save(new Branch(null, franchiseId, name))
                        : Mono.error(new ResourceNotFoundException("Franquicia no encontrada con id: " + franchiseId)));
    }

    public Mono<Branch> updateBranchName(Long branchId, Long franchiseId, String name) {
        return branchRepository.findById(branchId)
        .switchIfEmpty(Mono.error(
            new ResourceNotFoundException(
                    "Sucursal no encontrada con id: " + branchId
            )
        ))
        .flatMap(branch ->
            franchiseRepository.findById(franchiseId)
                .switchIfEmpty(Mono.error(
                    new ResourceNotFoundException(
                            "Franquicia no encontrada con id: " + branch.franchiseId()
                    )
                ))
                .flatMap(franchise ->
                    {
                        if(!branch.franchiseId().equals(franchise.id())){
                            return Mono.error(
                                    new BusinessException(
                                            "La sucursal no pertenece a la franquicia indicada"
                                    )
                            );
                        }
                        return branchRepository.save(
                                new Branch(branch.id(), branch.franchiseId(), name)
                        );
                    }
                )

        );
    }
}

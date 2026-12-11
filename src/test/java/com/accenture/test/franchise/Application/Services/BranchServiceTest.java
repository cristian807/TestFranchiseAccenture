package com.accenture.test.franchise.Application.Services;

import com.accenture.test.franchise.Domain.Entities.Branch;
import com.accenture.test.franchise.Domain.Entities.Franchise;
import com.accenture.test.franchise.Domain.Exceptions.ResourceNotFoundException;
import com.accenture.test.franchise.Domain.Repositories.BranchRepository;
import com.accenture.test.franchise.Domain.Repositories.FranchiseRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
class BranchServiceTest {

    @Mock
    private BranchRepository branchRepository;

    @Mock
    private FranchiseRepository franchiseRepository;

    @InjectMocks
    private BranchService branchService;

    @Test
    void addBranchDebeGuardarSucursalCuandoLaFranquiciaExiste() {
        Branch saved = new Branch(
                1L,
                10L,
                "Sucursal Itagui"
        );
        when(franchiseRepository.existsById(10L))
                .thenReturn(Mono.just(true));
        when(branchRepository.save(any(Branch.class)))
                .thenReturn(Mono.just(saved));

        StepVerifier.create(branchService.addBranch(
                10L,
                        "Sucursal Itagui"
                ))
                .expectNext(saved)
                .verifyComplete();
    }

    @Test
    void addBranchDebeLanzarResourceNotFoundExceptionCuandoLaFranquiciaNoExiste() {
        when(franchiseRepository.existsById(13L))
                .thenReturn(Mono.just(false));

        StepVerifier.create(branchService.addBranch(
                13L,
                        "Sucursal Pereira"
                ))
                .expectError(ResourceNotFoundException.class)
                .verify();
    }

    @Test
    void updateBranchNameDebeActualizarNombreCuandoLaSucursalExiste() {
        Branch existing = new Branch(
                1L,
                10L,
                "Sucursal Vieja"
        );

        Franchise franchise= new Franchise(
                10L,
                "Bancolombia"
        );

        Branch updated = new Branch(
                1L,
                10L,
                "Sucursal Nueva"
        );


        when(branchRepository.findById(1L))
                .thenReturn(Mono.just(existing));

        when(franchiseRepository.findById(10L))
                .thenReturn(Mono.just(franchise));

        when(branchRepository.save(updated))
                .thenReturn(Mono.just(updated));

        StepVerifier.create(branchService.updateBranchName(
                1L,
                10L,
                "Sucursal Nueva"
                ))
                .expectNext(updated)
                .verifyComplete();
    }

    @Test
    void updateBranchNameDebeLanzarResourceNotFoundExceptionCuandoLaSucursalNoExiste() {
        when(branchRepository.findById(404L))
                .thenReturn(Mono.empty());

        StepVerifier.create(branchService.updateBranchName(
                404L,10L, "Sucursal Nueva"))
                .expectError(ResourceNotFoundException.class)
                .verify();
    }
}

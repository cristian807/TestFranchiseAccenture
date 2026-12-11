package com.accenture.test.franchise.Application.Services;

import com.accenture.test.franchise.Domain.Entities.Franchise;
import com.accenture.test.franchise.Domain.Exceptions.ResourceNotFoundException;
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
class FranchiseServiceTest {

    @Mock
    private FranchiseRepository franchiseRepository;

    @InjectMocks
    private FranchiseService franchiseService;

    @Test
    void createFranchiseDebeGuardarLaFranquicia() {
        Franchise saved = new Franchise(1L, "Franquicia Uno");
        when(franchiseRepository.save(any(Franchise.class)))
                .thenReturn(Mono.just(saved));

        StepVerifier.create(franchiseService.createFranchise("Franquicia Uno"))
                .expectNext(saved)
                .verifyComplete();
    }

    @Test
    void updateFranchiseNameDebeActualizarNombreCuandoLaFranquiciaExiste() {
        Franchise existing = new Franchise(
                1L,
                "Nombre Viejo"
        );
        Franchise updated = new Franchise(1L, "Nombre Nuevo");
        when(franchiseRepository.findById(1L))
                .thenReturn(Mono.just(existing));
        when(franchiseRepository.save(updated))
                .thenReturn(Mono.just(updated));

        StepVerifier.create(franchiseService.updateFranchiseName(1L, "Nombre Nuevo"))
                .expectNext(updated)
                .verifyComplete();
    }

    @Test
    void updateFranchiseNameDebeLanzarResourceNotFoundExceptionCuandoLaFranquiciaNoExiste() {
        when(franchiseRepository.findById(44L))
                .thenReturn(Mono.empty());

        StepVerifier.create(franchiseService.updateFranchiseName(44L, "Nombre Nuevo"))
                .expectError(ResourceNotFoundException.class)
                .verify();
    }
}

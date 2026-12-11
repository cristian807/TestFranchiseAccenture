package com.accenture.test.franchise.Application.Services;

import com.accenture.test.franchise.Domain.Entities.Product;
import com.accenture.test.franchise.Domain.Entities.TopStockProduct;
import com.accenture.test.franchise.Domain.Exceptions.BusinessRuleViolationException;
import com.accenture.test.franchise.Domain.Exceptions.ResourceNotFoundException;
import com.accenture.test.franchise.Domain.Repositories.BranchRepository;
import com.accenture.test.franchise.Domain.Repositories.FranchiseRepository;
import com.accenture.test.franchise.Domain.Repositories.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private BranchRepository branchRepository;

    @Mock
    private FranchiseRepository franchiseRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void addProductDebeGuardarProductoCuandoLaSucursalExiste() {
        Product saved = new Product(1L, 10L, "Cajero Nuevo", 20);
        when(branchRepository.existsById(10L))
                .thenReturn(Mono.just(true));
        when(productRepository.save(any(Product.class)))
                .thenReturn(Mono.just(saved));

        StepVerifier.create(productService.addProduct(10L, "Cajero Nuevo", 20))
                .expectNext(saved)
                .verifyComplete();
    }

    @Test
    void addProductDebeLanzarResourceNotFoundExceptionCuandoLaSucursalNoExiste() {
        when(branchRepository.existsById(99L))
                .thenReturn(Mono.just(false));

        StepVerifier.create(productService.addProduct(99L, "Cajero Nuevo", 20))
                .expectError(ResourceNotFoundException.class)
                .verify();
    }

    @Test
    void deleteProductDebeEliminarProductoCuandoPerteneceALaSucursal() {
        Product product = new Product(
                1L,
                10L,
                "Cajero Nuevo",
                20
        );
        when(productRepository.findById(1L))
                .thenReturn(Mono.just(product));
        when(productRepository.deleteById(1L))
                .thenReturn(Mono.empty());

        StepVerifier.create(productService.deleteProduct(10L, 1L))
                .verifyComplete();

        verify(productRepository).deleteById(1L);
    }

    @Test
    void deleteProductDebeLanzarBusinessRuleViolationExceptionCuandoNoPerteneceALaSucursal() {
        Product product = new Product(
                1L,
                10L,
                "Cajero Nuevo",
                20
        );
        when(productRepository.findById(1L)).thenReturn(Mono.just(product));

        StepVerifier.create(productService.deleteProduct(999L, 1L))
                .expectError(BusinessRuleViolationException.class)
                .verify();
    }

    @Test
    void getTopStockProductsByFranchiseDebeRetornarElProductoConMasStockPorSucursal() {
        Long franchiseId = 1L;
        
        TopStockProduct topStockProduct = new TopStockProduct(
                1L,
                "Cajero automatico - Quibdo",
                1L,
                "Cajero Nuevo",
                20
        );
        when(franchiseRepository.existsById(franchiseId))
                .thenReturn(Mono.just(true));
        when(productRepository.findTopStockProductsByFranchiseId(franchiseId))
                .thenReturn(Flux.just(topStockProduct));

        StepVerifier.create(productService.getTopStockProductsByFranchise(franchiseId))
                .expectNext(topStockProduct)
                .verifyComplete();
    }

    @Test
    void getTopStockProductsByFranchiseDebeLanzarResourceNotFoundExceptionCuandoLaFranquiciaNoExiste() {
        Long franchiseId = 404L;
        when(franchiseRepository.existsById(franchiseId))
                .thenReturn(Mono.just(false));

        StepVerifier.create(productService.getTopStockProductsByFranchise(franchiseId))
                .expectError(ResourceNotFoundException.class)
                .verify();
    }
}

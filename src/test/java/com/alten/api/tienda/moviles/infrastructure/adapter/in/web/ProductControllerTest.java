package com.alten.api.tienda.moviles.infrastructure.adapter.in.web;

import com.alten.api.tienda.moviles.application.port.in.GetProductByIdUseCase;
import com.alten.api.tienda.moviles.application.port.in.GetProductsUseCase;
import com.alten.api.tienda.moviles.domain.model.Product;
import com.alten.api.tienda.moviles.generated.model.ProductEntity;
import com.alten.api.tienda.moviles.infrastructure.adapter.in.web.exception.ProductNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductControllerTest {

    @Mock
    private GetProductsUseCase getProductsUseCase;

    @Mock
    private GetProductByIdUseCase getProductByIdUseCase;

    @Mock
    private ProductApiMapper productApiMapper;

    @InjectMocks
    private ProductController productController;

    @Test
    void getProductsShouldDelegateParametersAndMapEveryProduct() {
        Product firstProduct = createProduct("iphone-16", "iPhone 16");
        Product secondProduct = createProduct("pixel-9", "Pixel 9");
        ProductEntity firstResponse = new ProductEntity();
        ProductEntity secondResponse = new ProductEntity();

        when(getProductsUseCase.getProducts("phone", 20, 10))
                .thenReturn(List.of(firstProduct, secondProduct));
        when(productApiMapper.toProductEntity(firstProduct))
                .thenReturn(firstResponse);
        when(productApiMapper.toProductEntity(secondProduct))
                .thenReturn(secondResponse);

        ResponseEntity<List<ProductEntity>> response =
                productController.getProducts("phone", 20, 10);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(List.of(firstResponse, secondResponse), response.getBody());
        verify(getProductsUseCase).getProducts("phone", 20, 10);
        verify(productApiMapper).toProductEntity(firstProduct);
        verify(productApiMapper).toProductEntity(secondProduct);
        verifyNoMoreInteractions(getProductsUseCase, productApiMapper);
        verifyNoInteractions(getProductByIdUseCase);
    }

    @Test
    void getProductsShouldReturnEmptyListWhenUseCaseReturnsNoProducts() {
        when(getProductsUseCase.getProducts(null, null, null))
                .thenReturn(List.of());

        ResponseEntity<List<ProductEntity>> response =
                productController.getProducts(null, null, null);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(List.of(), response.getBody());
        verify(getProductsUseCase).getProducts(null, null, null);
        verifyNoMoreInteractions(getProductsUseCase);
        verifyNoInteractions(productApiMapper, getProductByIdUseCase);
    }

    @Test
    void getProductByIdShouldReturnMappedProductWhenItExists() {
        Product product = createProduct("iphone-16", "iPhone 16");
        ProductEntity responseBody = new ProductEntity();

        when(getProductByIdUseCase.getProductById(product.getId()))
                .thenReturn(Optional.of(product));
        when(productApiMapper.toProductEntity(product))
                .thenReturn(responseBody);

        ResponseEntity<ProductEntity> response =
                productController.getProductById(product.getId());

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(responseBody, response.getBody());
        verify(getProductByIdUseCase).getProductById(product.getId());
        verify(productApiMapper).toProductEntity(product);
        verifyNoMoreInteractions(getProductByIdUseCase, productApiMapper);
        verifyNoInteractions(getProductsUseCase);
    }

    @Test
    void getProductByIdShouldThrowProductNotFoundExceptionWhenItDoesNotExist() {
        String productId = "unknown";
        when(getProductByIdUseCase.getProductById(productId))
                .thenReturn(Optional.empty());

        ProductNotFoundException exception = assertThrows(
                ProductNotFoundException.class,
                () -> productController.getProductById(productId)
        );

        assertEquals("Product not found: " + productId, exception.getMessage());
        verify(getProductByIdUseCase).getProductById(productId);
        verifyNoMoreInteractions(getProductByIdUseCase);
        verifyNoInteractions(productApiMapper, getProductsUseCase);
    }

    private Product createProduct(String id, String name) {
        return new Product(
                id,
                name,
                "Apple",
                "Test product",
                BigDecimal.valueOf(999),
                BigDecimal.valueOf(4.5),
                null,
                List.of(),
                List.of(),
                List.of(),
                null
        );
    }
}

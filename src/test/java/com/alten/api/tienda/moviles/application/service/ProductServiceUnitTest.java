
package com.alten.api.tienda.moviles.application.service;

import com.alten.api.tienda.moviles.application.port.out.ProductRepositoryPort;
import com.alten.api.tienda.moviles.domain.model.Product;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("ProductService")
class ProductServiceUnitTest {

    private static final String APPLE_BRAND = "Apple";

    @Mock
    private ProductRepositoryPort productRepositoryPort;

    @InjectMocks
    private ProductService productService;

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

    @Nested
    @DisplayName("getProducts")
    class GetProductsTests {

        @Test
        void shouldReturnProductsProvidedByRepository() {
            List<Product> expected = List.of(
                    createProduct("iphone-16", "iPhone 16"),
                    createProduct("iphone-16-pro", "iPhone 16 Pro")
            );

            when(productRepositoryPort.findProducts(APPLE_BRAND, 10, 0))
                    .thenReturn(expected);

            List<Product> result =
                    productService.getProducts(APPLE_BRAND, 10, 0);

            assertEquals(expected, result);
            verify(productRepositoryPort).findProducts(APPLE_BRAND, 10, 0);
            verifyNoMoreInteractions(productRepositoryPort);
        }

        @Test
        void shouldForwardNullSearchAndPaginationParameters() {
            when(productRepositoryPort.findProducts(null, null, null))
                    .thenReturn(List.of());

            List<Product> result =
                    productService.getProducts(null, null, null);

            assertTrue(result.isEmpty(), "The service should return the repository result");
            verify(productRepositoryPort).findProducts(null, null, null);
            verifyNoMoreInteractions(productRepositoryPort);
        }

        @Test
        void shouldNotCallProductByIdWhenListingProducts() {
            when(productRepositoryPort.findProducts(any(), any(), any()))
                    .thenReturn(List.of());

            productService.getProducts(APPLE_BRAND, 10, 0);

            verify(productRepositoryPort).findProducts(APPLE_BRAND, 10, 0);
            verifyNoMoreInteractions(productRepositoryPort);
        }
    }

    @Nested
    @DisplayName("getProductById")
    class GetProductByIdTests {

        @Test
        void shouldReturnProductWhenIdExistsInRepository() {
            Product expected = createProduct("iphone-16", "iPhone 16");

            when(productRepositoryPort.findProductById(expected.getId()))
                    .thenReturn(Optional.of(expected));

            Optional<Product> result =
                    productService.getProductById(expected.getId());

            assertTrue(result.isPresent());
            assertSame(expected, result.get());
            verify(productRepositoryPort).findProductById(expected.getId());
            verifyNoMoreInteractions(productRepositoryPort);
        }

        @Test
        void shouldReturnEmptyOptionalWhenProductDoesNotExist() {
            when(productRepositoryPort.findProductById("unknown"))
                    .thenReturn(Optional.empty());

            Optional<Product> result =
                    productService.getProductById("unknown");

            assertTrue(result.isEmpty());
            verify(productRepositoryPort).findProductById("unknown");
            verifyNoMoreInteractions(productRepositoryPort);
        }

        @Test
        void shouldPropagateRepositoryResultWithoutChangingProductData() {
            Product expected = createProduct("iphone-16", "iPhone 16");
            when(productRepositoryPort.findProductById(expected.getId()))
                    .thenReturn(Optional.of(expected));

            Product result = productService.getProductById(expected.getId()).orElseThrow();

            assertAll(
                    () -> assertEquals(expected.getId(), result.getId()),
                    () -> assertEquals(expected.getName(), result.getName()),
                    () -> assertEquals(expected.getBrand(), result.getBrand()),
                    () -> assertEquals(expected.getBasePrice(), result.getBasePrice())
            );
            verify(productRepositoryPort).findProductById(expected.getId());
            verifyNoMoreInteractions(productRepositoryPort);
        }
    }
}

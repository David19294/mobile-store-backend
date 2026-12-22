package com.alten.api.tienda.moviles.application.service;

import com.alten.api.tienda.moviles.application.exception.CheckoutValidationException;
import com.alten.api.tienda.moviles.application.port.out.CheckoutRepositoryPort;
import com.alten.api.tienda.moviles.application.port.out.ProductRepositoryPort;
import com.alten.api.tienda.moviles.domain.model.Checkout;
import com.alten.api.tienda.moviles.domain.model.Product;
import com.alten.api.tienda.moviles.domain.model.ProductColor;
import com.alten.api.tienda.moviles.domain.model.ProductStorage;
import com.alten.api.tienda.moviles.generated.model.CheckoutRequest;
import com.alten.api.tienda.moviles.generated.model.CheckoutRequestItemsInner;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

class CheckoutServiceTest {

    private final CheckoutRepositoryPort checkoutRepositoryPort = mock(CheckoutRepositoryPort.class);
    private final ProductRepositoryPort productRepositoryPort = mock(ProductRepositoryPort.class);
    private CheckoutService checkoutService;

    @BeforeEach
    void setUp() {
        checkoutService = new CheckoutService(
                checkoutRepositoryPort,
                productRepositoryPort);
    }

    @Test
    void createCheckoutShouldPersistValidatedItemsAndReturnValidUUID() {
        CheckoutRequest request = checkoutRequest(
                "apple-iphone-13",
                "Negro",
                "128 GB");
        Product product = productWithOptions();

        when(productRepositoryPort.findProductsByIds(List.of("apple-iphone-13")))
                .thenReturn(List.of(product));
        when(checkoutRepositoryPort.save(any(Checkout.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        String checkoutId = checkoutService.createCheckout(request);

        assertNotNull(checkoutId);
        UUID.fromString(checkoutId);
        verify(productRepositoryPort).findProductsByIds(List.of("apple-iphone-13"));
        verify(checkoutRepositoryPort).save(any(Checkout.class));
        verifyNoMoreInteractions(productRepositoryPort, checkoutRepositoryPort);
    }

    @Test
    void createCheckoutShouldRejectUnknownProduct() {
        CheckoutRequest request = checkoutRequest(
                "unknown-product",
                "Negro",
                "128 GB");

        when(productRepositoryPort.findProductsByIds(List.of("unknown-product")))
                .thenReturn(List.of());

        CheckoutValidationException exception = assertThrows(
                CheckoutValidationException.class,
                () -> checkoutService.createCheckout(request));

        assertEquals("Product not found: unknown-product", exception.getMessage());
        verify(productRepositoryPort).findProductsByIds(List.of("unknown-product"));
        verifyNoMoreInteractions(productRepositoryPort);
    }

    @Test
    void createCheckoutShouldRejectUnavailableColor() {
        CheckoutRequest request = checkoutRequest(
                "apple-iphone-13",
                "Verde",
                "128 GB");

        when(productRepositoryPort.findProductsByIds(List.of("apple-iphone-13")))
                .thenReturn(List.of(productWithOptions()));

        CheckoutValidationException exception = assertThrows(
                CheckoutValidationException.class,
                () -> checkoutService.createCheckout(request));

        assertEquals(
                "Color not available for product apple-iphone-13: Verde",
                exception.getMessage());
        verify(productRepositoryPort).findProductsByIds(List.of("apple-iphone-13"));
        verifyNoMoreInteractions(productRepositoryPort);
    }

    @Test
    void createCheckoutShouldRejectUnavailableStorage() {
        CheckoutRequest request = checkoutRequest(
                "apple-iphone-13",
                "Negro",
                "1 TB");

        when(productRepositoryPort.findProductsByIds(List.of("apple-iphone-13")))
                .thenReturn(List.of(productWithOptions()));

        CheckoutValidationException exception = assertThrows(
                CheckoutValidationException.class,
                () -> checkoutService.createCheckout(request));

        assertEquals(
                "Storage not available for product apple-iphone-13: 1 TB",
                exception.getMessage());
        verify(productRepositoryPort).findProductsByIds(List.of("apple-iphone-13"));
        verifyNoMoreInteractions(productRepositoryPort);
    }

    @Test
    void createCheckoutShouldRejectEmptyRequest() {
        CheckoutValidationException exception = assertThrows(
                CheckoutValidationException.class,
                () -> checkoutService.createCheckout(new CheckoutRequest()));

        assertEquals("Checkout must contain at least one item", exception.getMessage());
        verifyNoMoreInteractions(productRepositoryPort, checkoutRepositoryPort);
    }

    private CheckoutRequest checkoutRequest(
            String productId,
            String colorName,
            String storageCapacity) {
        return new CheckoutRequest()
                .addItemsItem(new CheckoutRequestItemsInner(
                        productId,
                        colorName,
                        storageCapacity));
    }

    private Product productWithOptions() {
        return new Product(
                "apple-iphone-13",
                "iPhone 13",
                "Apple",
                "Test product",
                BigDecimal.valueOf(529),
                BigDecimal.valueOf(4),
                null,
                List.of(new ProductColor("Negro", "#000000", "image-url")),
                List.of(new ProductStorage("128 GB", BigDecimal.valueOf(529))),
                List.of(),
                "image-url"
        );
    }
}

package com.alten.api.tienda.moviles.infrastructure.adapter.out.persistence;

import com.alten.api.tienda.moviles.application.port.out.CheckoutRepositoryPort;
import com.alten.api.tienda.moviles.domain.model.Checkout;
import com.alten.api.tienda.moviles.domain.model.CheckoutItem;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class CheckoutRepositoryAdapterIntegrationTest {

    @Autowired
    private CheckoutRepositoryPort checkoutRepositoryPort;

    @Autowired
    private SpringDataCheckoutRepository repository;

    @Test
    void shouldPersistAndRetrieveCheckoutFromMongoDB() {
        // Arrange
        String checkoutId = UUID.randomUUID().toString();

        Checkout checkout = new Checkout(
                checkoutId,
                List.of(new CheckoutItem(
                        "product-123",
                        "Black",
                        "256GB"
                )),
                LocalDateTime.of(2026, 11, 23, 12, 0, 0)
        );

        try {
            // Act
            checkoutRepositoryPort.save(checkout);

            CheckoutDocument savedDocument = repository.findById(checkoutId)
                    .orElseThrow();

            // Assert
            assertEquals(checkoutId, savedDocument.getCheckoutId());
            assertEquals(1, savedDocument.getItems().size());
            assertEquals("product-123", savedDocument.getItems().get(0).getId());
            assertEquals("Black", savedDocument.getItems().get(0).getColorName());
            assertEquals("256GB", savedDocument.getItems().get(0).getStorageCapacity());
            assertEquals(checkout.getCreatedAt(), savedDocument.getCreatedAt());

        } finally {
            // Cleanup
            repository.deleteById(checkoutId);
        }
    }
}
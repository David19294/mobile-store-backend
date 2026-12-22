package com.alten.api.tienda.moviles.infrastructure.adapter.in.web;

import com.alten.api.tienda.moviles.application.port.in.CreateCheckoutUseCase;
import com.alten.api.tienda.moviles.generated.model.CheckoutRequest;
import com.alten.api.tienda.moviles.generated.model.CheckoutResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CheckoutControllerTest {

    @Mock
    private CreateCheckoutUseCase createCheckoutUseCase;

    @InjectMocks
    private CheckoutController checkoutController;

    @Test
    void createCheckoutShouldReturnCreatedResponse() {
        // Arrange
        CheckoutRequest request = new CheckoutRequest();
        String expectedCheckoutId = "94804750-aa02-42d5-a4c5-28948d307f82";

        when(createCheckoutUseCase.createCheckout(request))
                .thenReturn(expectedCheckoutId);

        // Act
        ResponseEntity<CheckoutResponse> response =
                checkoutController.createCheckout(request);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(expectedCheckoutId, response.getBody().getCheckoutId());

        verify(createCheckoutUseCase).createCheckout(request);
    }
}

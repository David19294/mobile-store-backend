package com.alten.api.tienda.moviles.infrastructure.adapter.in.web;

import com.alten.api.tienda.moviles.application.port.in.CreateCheckoutUseCase;
import com.alten.api.tienda.moviles.generated.api.CheckoutApi;
import com.alten.api.tienda.moviles.generated.model.CheckoutRequest;
import com.alten.api.tienda.moviles.generated.model.CheckoutResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CheckoutController implements CheckoutApi {

    private final CreateCheckoutUseCase createCheckoutUseCase;

    public CheckoutController(CreateCheckoutUseCase createCheckoutUseCase) {
        this.createCheckoutUseCase = createCheckoutUseCase;
    }

    @Override
    public ResponseEntity<CheckoutResponse> createCheckout(CheckoutRequest checkoutRequest) {
        String checkoutId = this.createCheckoutUseCase.createCheckout(checkoutRequest);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new CheckoutResponse(checkoutId));
    }
}

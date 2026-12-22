package com.alten.api.tienda.moviles.application.port.in;

import com.alten.api.tienda.moviles.generated.model.CheckoutRequest;

public interface CreateCheckoutUseCase {

    String createCheckout(CheckoutRequest checkoutRequest);
}
